package es.uji.subjects

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import es.uji.subjects.adapter.RecyclerAdapter
import es.uji.subjects.database.SubjectDatabase
import kotlinx.coroutines.*


class MainActivity : AppCompatActivity() {

    private lateinit var subjectDatabase: SubjectDatabase
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)
        subjectDatabase = SubjectDatabase.getDatabase(this)
        val network = NetworkAccess.getInstance(this)
        network.getListOfSubjects()

        //Button
        val buttonGoToDestination = findViewById<Button>(R.id.buttonAdd)

        buttonGoToDestination.setOnClickListener {
            val intent = Intent(this, AllSubjects::class.java)

            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()

        CoroutineScope(Dispatchers.IO).launch(Dispatchers.IO){
            delay(300)
            val message = findViewById<TextView>(R.id.error)
            var bool = subjectDatabase.subjectDao().textCheck()
            runOnUiThread{
                if (bool){
                    message.text = ""
                }
                else message.text = "There are no subjects"
            }
        }

        initRecyclerView()
    }

    fun initRecyclerView()
    {
        CoroutineScope(Dispatchers.IO).launch(Dispatchers.IO){
            delay(300)
            var subjectList = subjectDatabase.subjectDao().getMySubjects()
            var recyclerView = findViewById<RecyclerView>(R.id.recycler)
            runOnUiThread {
                recyclerView.layoutManager = LinearLayoutManager(this@MainActivity)
                recyclerView.adapter = RecyclerAdapter(subjectList, this@MainActivity)
            }
        }
    }
}