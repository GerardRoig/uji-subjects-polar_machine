package es.uji.subjects.adapter

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import es.uji.subjects.NetworkAccess
import es.uji.subjects.R
import es.uji.subjects.Update
import es.uji.subjects.database.MyGroup
import es.uji.subjects.database.Subject
import es.uji.subjects.database.SubjectDatabase
import kotlinx.coroutines.*

class RecyclerViewHolder(view: View, private val context: Context) : RecyclerView.ViewHolder(view) {

    val code = view.findViewById<TextView>(R.id.tvcode)
    val name = view.findViewById<TextView>(R.id.tvname)
    private var subjectDatabase: SubjectDatabase = SubjectDatabase.getDatabase(context)


    fun render(subject: Subject) {
        code.text = subject.code
        name.text = subject.name

        name.setOnClickListener {
            val network = NetworkAccess.getInstance(context)
            network.getGroups(subject.code)
            CoroutineScope(Dispatchers.Main).launch {
                val groups = withContext(Dispatchers.IO) {
                    subjectDatabase.subjectDao().getGroups(subject.code)
                }
                showDialog(context, code.text as String, groups)
            }
        }
        code.setOnClickListener {
            val network = NetworkAccess.getInstance(context)
            network.getGroups(subject.code)
            CoroutineScope(Dispatchers.Main).launch {
                val groups = withContext(Dispatchers.IO) {
                    subjectDatabase.subjectDao().getGroups(subject.code)
                }
                showDialog(context, code.text as String, groups)
            }
        }
    }

    fun showDialog(context: Context, codeSubject: String, groupList: List<MyGroup>) {

        val myGroups = mutableListOf<MyGroup>()
        for (i in 0 until groupList.size) {
            if (groupList[i].selected == true) myGroups.add(groupList[i])
        }

        val builder = AlertDialog.Builder(context)
        builder.setTitle(codeSubject)
        var text = ""
        for (i in 0 until myGroups.size) {
            text += "\n   " + myGroups[i].name + " (" + myGroups[i].room + ")\n"
        }
        builder.setMessage(text)

        builder.setPositiveButton("             OK") { dialog, which ->
            dialog.dismiss()
        }

        builder.setNegativeButton("UPDATE                   ") { dialog, which ->

            val intent = Intent(context, Update::class.java)

            intent.putExtra("title", code.text)
            intent.putExtra("subtitle", name.text)

            context.startActivity(intent)

            dialog.dismiss()
        }

        val dialog = builder.create()
        dialog.show()
    }

}