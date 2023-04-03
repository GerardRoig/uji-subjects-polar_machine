package es.uji.subjects

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.SearchView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import es.uji.subjects.adapter.AllRecyclerAdapter
import es.uji.subjects.database.Subject
import es.uji.subjects.database.SubjectDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AllSubjects : AppCompatActivity() {

    private lateinit var searching: SearchView
    private var subjectDatabase: SubjectDatabase = SubjectDatabase.getDatabase(this)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_all_subjects)


        searching = findViewById(R.id.search)

        searching.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                if (!query.isNullOrEmpty()) {
                    lookFor(query)
                    CoroutineScope(Dispatchers.Main).launch(Dispatchers.IO) {
                        val subjectLists = subjectDatabase.subjectDao().getSubjectByPrefix(query)
                        runOnUiThread {
                            initRecyclerView(subjectLists)
                        }
                    }
                }
                else {
                    CoroutineScope(Dispatchers.Main).launch(Dispatchers.IO) {
                        val subjectLists = subjectDatabase.subjectDao().getAllSubjects()
                        runOnUiThread {
                            initRecyclerView(subjectLists)
                        }
                    }
                }
                return true
            }
            override fun onQueryTextChange(newText: String?): Boolean {
                return true
            }
        })

        CoroutineScope(Dispatchers.Main).launch(Dispatchers.IO) {
            val subjectLists = subjectDatabase.subjectDao().getAllSubjects()
            runOnUiThread {
                initRecyclerView(subjectLists)
            }
        }
    }

    private fun initRecyclerView(subjectList: List<Subject>)
    {
        val recyclerView = findViewById<RecyclerView>(R.id.recycler)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = AllRecyclerAdapter(subjectList, this)
    }

    private fun lookFor(query: String) {
        Toast.makeText(this, "Buscando $query", Toast.LENGTH_SHORT).show()
    }
}