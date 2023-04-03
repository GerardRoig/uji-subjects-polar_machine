package es.uji.subjects

import android.content.Context
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import es.uji.subjects.database.MyGroup
import es.uji.subjects.database.MySubject
import es.uji.subjects.database.Subject
import es.uji.subjects.database.SubjectDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.json.JSONObject

class NetworkAccess(private val context: Context) {
    private var subjectDatabase: SubjectDatabase = SubjectDatabase.getDatabase(context)

    fun getListOfSubjects()
    {
        val queue = Volley.newRequestQueue(context)

        val url1 = "https://ujiapps.uji.es/lod-autorest/api/datasets/asignaturas"
        val stringRequest1 = StringRequest(
            Request.Method.GET, url1,
            { response ->
                val jsonObject = JSONObject(response)
                val pageObject = jsonObject.getJSONObject("page")
                var count = pageObject.getInt("rowCount")
                val url2 = "https://ujiapps.uji.es/lod-autorest/api/datasets/asignaturas?start=0&limit=$count"
                val stringRequest2 = StringRequest(
                    Request.Method.GET, url2,
                    { response ->
                        CoroutineScope(Dispatchers.Main).launch(Dispatchers.IO) {
                            if(!subjectDatabase.subjectDao().isTableNotEmpty()){
                                val jsonObject = JSONObject(response)
                                val contentArray = jsonObject.getJSONArray("content");

                                for (i in 0 until contentArray.length())
                                {
                                    val subjectInfo = contentArray.get(i) as JSONObject

                                    val str1 = subjectInfo.optString("nombreEN")
                                    val str2 = subjectInfo.optString("nombreES")
                                    val str3 = subjectInfo.optString("nombreCAT")
                                    val result: String

                                    if (str1 == ""){
                                        result = str2
                                    }
                                    else if (str2 == ""){
                                        result = str3
                                    }else{
                                        result = str1
                                    }

                                    val subject = Subject(subjectInfo.optString("_id"),result)
                                    subjectDatabase.subjectDao().addSubject(subject)
                                }
                            }
                        }
                    },
                    {})
                queue.add(stringRequest2)
            },
            {})
        queue.add(stringRequest1)
    }

    fun getGroups(subject: String){
        val queue = Volley.newRequestQueue(context)
        val url = "https://ujiapps.uji.es/lod-autorest/api/datasets/asignaturas/$subject/aulas"
        val stringRequest = StringRequest(
            Request.Method.GET, url,
            { response ->
                val jsonObject = JSONObject(response)
                val contentArray = jsonObject.getJSONArray("content")

                CoroutineScope(Dispatchers.Main).launch(Dispatchers.IO) {
                    if(subjectDatabase.subjectDao().subjectExists(subject) == 0) {
                        for (i in 0 until contentArray.length()) {
                            val groupInfo = contentArray.get(i) as JSONObject
                            val grupo = MyGroup(
                                groupInfo.optString("asignatura"),
                                groupInfo.optString("subgrupo"),
                                groupInfo.optString("aula"),
                                true
                            )
                            subjectDatabase.subjectDao().addGroup(grupo)
                        }
                        subjectDatabase.subjectDao().addMySubject(MySubject(subject))
                    }
                }
            },
            {})
        queue.add(stringRequest)
    }

    companion object : SingletonHolder<NetworkAccess, Context>(::NetworkAccess)
}