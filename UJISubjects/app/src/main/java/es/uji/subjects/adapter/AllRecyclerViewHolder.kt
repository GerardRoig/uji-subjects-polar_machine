package es.uji.subjects.adapter

import android.content.Context
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import es.uji.subjects.NetworkAccess
import es.uji.subjects.R
import es.uji.subjects.database.Subject


class AllRecyclerViewHolder(view: View, private val context: Context) : RecyclerView.ViewHolder(view) {

    val code = view.findViewById<TextView>(R.id.tvcode)
    val name = view.findViewById<TextView>(R.id.tvname)

    fun render(subject: Subject) {
        code.text = subject.code
        name.text = subject.name

        name.setOnClickListener {
            val network = NetworkAccess.getInstance(context)
            network.getGroups(subject.code)
            Toast.makeText(context, "Subject " + subject.code + " added to database", Toast.LENGTH_SHORT).show()

        }
        code.setOnClickListener {
            val network = NetworkAccess.getInstance(context)
            network.getGroups(subject.code)
            Toast.makeText(context, "Subject " + subject.code + " added to database", Toast.LENGTH_SHORT).show()
        }
    }
}