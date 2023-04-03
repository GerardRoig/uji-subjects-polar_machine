package es.uji.subjects.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import es.uji.subjects.R
import es.uji.subjects.database.Subject

class AllRecyclerAdapter(private val subjectList: List<Subject>, private val context: Context) : RecyclerView.Adapter<AllRecyclerViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AllRecyclerViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        return AllRecyclerViewHolder(
            layoutInflater.inflate(R.layout.item_list, parent, false),
            context
        )
    }

    override fun onBindViewHolder(holder: AllRecyclerViewHolder, position: Int) {
        val item = subjectList[position]
        holder.render(item)
    }

    override fun getItemCount(): Int = subjectList.size
}