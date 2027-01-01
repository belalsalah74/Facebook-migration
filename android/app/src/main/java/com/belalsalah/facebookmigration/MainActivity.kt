package com.belalsalah.facebookmigration

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import org.json.JSONArray
import org.json.JSONObject
import java.nio.charset.StandardCharsets
import java.util.zip.ZipInputStream

class MainActivity : Activity() {
 private val prefs by lazy { getSharedPreferences("migration", MODE_PRIVATE) }
 private lateinit var status: TextView
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  val root = LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(30,36,30,24) }
  root.addView(TextView(this).apply { text="Facebook Migration Companion"; textSize=24f })
  root.addView(TextView(this).apply { text="Import a Facebook JSON ZIP. Archive data stays on this device."; textSize=15f })
  status=TextView(this).apply { textSize=16f; setPadding(0,24,0,24) }; root.addView(status)
  root.addView(button("Import Facebook ZIP") { startActivityForResult(Intent(Intent.ACTION_OPEN_DOCUMENT).setType("application/zip").addCategory(Intent.CATEGORY_OPENABLE), 10) })
  root.addView(button("Enable accessibility helper") { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) })
  root.addView(button("Open next item") { openNext() })
  root.addView(button("Export queue backup") { startActivityForResult(Intent(Intent.ACTION_CREATE_DOCUMENT).setType("application/json").putExtra(Intent.EXTRA_TITLE,"facebook-migration-queue.json"), 11) })
  setContentView(root); refresh()
 }
 private fun button(label:String, action:()->Unit)=Button(this).apply { text=label; setOnClickListener { action() } }
 override fun onActivityResult(requestCode:Int,resultCode:Int,data:Intent?) {
  super.onActivityResult(requestCode,resultCode,data)
  if(resultCode!=RESULT_OK || data?.data==null) return
  val uri=data.data!!
  if(requestCode==10) importZip(uri)
  if(requestCode==11) contentResolver.openOutputStream(uri)?.use { it.write(prefs.getString("queue","[]")!!.toByteArray(StandardCharsets.UTF_8)) }
 }
 private fun importZip(uri:Uri) {
  try {
   val items=JSONArray()
   contentResolver.openInputStream(uri)!!.use { input -> ZipInputStream(input).use { zip ->
    var entry=zip.nextEntry
    while(entry!=null) {
     val p=entry.name.lowercase()
     val category=when { "follow" in p -> "Following"; "page" in p -> "Pages"; "group" in p -> "Groups"; "saved" in p -> "Saved"; "reaction" in p || "like" in p -> "Reactions"; else -> null }
     if(!entry.isDirectory && p.endsWith(".json") && category!=null) {
      val bytes=zip.readBytes()
      if(bytes.size<8_000_000) {
       var raw=String(bytes,StandardCharsets.UTF_8)
       if(raw.startsWith('\uFEFF')) raw=raw.drop(1)
       parseJson(raw,category,entry.name,items)
      }
     }
     zip.closeEntry(); entry=zip.nextEntry
    }
   } }
   prefs.edit().putString("queue",items.toString()).putInt("cursor",0).apply()
   status.text="Imported "+items.length()+" candidate records. Review before acting."
  } catch(e:Exception) { Toast.makeText(this,"Import failed: "+e.message,Toast.LENGTH_LONG).show() }
 }
 private fun parseJson(raw:String,category:String,path:String,out:JSONArray) {
  fun value(obj:JSONObject,keys:Array<String>):String? {
   for(k in keys) {
    val v=obj.opt(k)
    if(v is String && v.isNotBlank() && v!="null") return v
    if(v is JSONObject) {
     val nested=v.optString("value")
     if(nested.isNotBlank() && nested!="null") return nested
    }
   }
   return null
  }
  fun walk(v:Any?) {
   when(v) {
    is JSONObject -> {
     val map=v.optJSONObject("string_map_data")
     val title=value(v,arrayOf("name","title","label","value")) ?: map?.let { value(it,arrayOf("Name","Title","Page","Group","Saved on")) }
     val url=value(v,arrayOf("href","url","link")) ?: map?.let { value(it,arrayOf("URL","Link","Uri")) }
     if(title!=null || !url.isNullOrBlank()) {
      val link=url?.takeIf { it.startsWith("http://") || it.startsWith("https://") } ?: ""
      out.put(JSONObject().put("category",category).put("title",title?:link).put("url",link).put("source",path).put("status","pending"))
     }
     val it=v.keys(); while(it.hasNext()) walk(v.opt(it.next()))
    }
    is JSONArray -> for(i in 0 until v.length()) walk(v.opt(i))
   }
  }
  try { walk(org.json.JSONTokener(raw).nextValue()) } catch(_:Exception) {}
 }
 private fun openNext() {
  val q=JSONArray(prefs.getString("queue","[]")); val i=prefs.getInt("cursor",0)
  if(i>=q.length()) { Toast.makeText(this,"Queue finished",Toast.LENGTH_SHORT).show(); return }
  val item=q.getJSONObject(i); val url=item.optString("url"); val title=item.optString("title").trim()
  try {
   val target=if(url.startsWith("https://") || url.startsWith("http://")) Uri.parse(url)
   else Uri.parse("https://www.facebook.com/search/top/").buildUpon().appendQueryParameter("q",title).build()
   startActivity(Intent(Intent.ACTION_VIEW,target))
   prefs.edit().putInt("cursor",i+1).apply()
  } catch(e:Exception) { Toast.makeText(this,"Could not open item: "+e.message,Toast.LENGTH_LONG).show() }
  refresh()
 }
 private fun refresh() {
  val q=JSONArray(prefs.getString("queue","[]"))
  status.text="Queue: "+q.length()+" items · Next: "+prefs.getInt("cursor",0)
 }
}
