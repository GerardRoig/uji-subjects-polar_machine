package es.uji.subjects.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import es.uji.subjects.R
import es.uji.subjects.database.Subject

class RecyclerAdapter(private val subjectList: List<Subject> , private val context: Context) : RecyclerView.Adapter<RecyclerViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        return RecyclerViewHolder(layoutInflater.inflate(R.layout.item_list, parent, false), context)
    }

    override fun onBindViewHolder(holder: RecyclerViewHolder, position: Int) {
        val item = subjectList[position]
        holder.render(item)
    }

    override fun getItemCount(): Int = subjectList.size
}