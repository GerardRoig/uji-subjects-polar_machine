package es.uji.subjects

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import es.uji.subjects.database.MyGroup
import es.uji.subjects.database.SubjectDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class Update() : AppCompatActivity() {
    private var subjectDatabase: SubjectDatabase = SubjectDatabase.getDatabase(this)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_update)

        val title = intent.getStringExtra("title") ?: "Título por defecto"
        val subtitle = intent.getStringExtra("subtitle") ?: "Subtítulo por defecto"

        getMyGroup(title, subtitle)

        //Button
        val buttonGoToDestination = findViewById<Button>(R.id.buttonUpdate)

        buttonGoToDestination.setOnClickListener {
            val lvData: ListView = findViewById(R.id.lv_data)
            CoroutineScope(Dispatchers.IO).launch {
                val groups = withContext(Dispatchers.IO) {
                    subjectDatabase.subjectDao().getGroups(title)
                }
                var allFalse = true
                for (i in 0 until lvData.count) {
                    if(lvData.isItemChecked(i)){
                        groups[i].selected = true
                        allFalse = false
                    }else{
                        groups[i].selected = false
                    }

                    subjectDatabase.subjectDao().addGroup(groups[i])
                }
                if (allFalse) subjectDatabase.subjectDao().deleteMySubject(title)

            }
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
    fun getMyGroup(title: String, subtitle: String) {
        // Launch a coroutine
        CoroutineScope(Dispatchers.Main).launch {
            // Blocking call to read the subjects from the DB
            val groups = withContext(Dispatchers.IO) {
                subjectDatabase.subjectDao().getGroups(title)
            }
            setupView(title, subtitle, groups)
        }
    }

    private fun setupView(title: String, subtitle: String, groupList: List<MyGroup>) {
        supportActionBar?.title = title
        supportActionBar?.subtitle = subtitle

        val groups = arrayOfNulls<String>(groupList.size)
        for (i in 0 until groupList.size){
            groups[i] = groupList[i].name + " (" + groupList[i].room + ")"
        }

        val adapter = ArrayAdapter<String>(
            this,
            android.R.layout.simple_list_item_multiple_choice,
            groups
        )

        val lvData: ListView = findViewById(R.id.lv_data)
        lvData.adapter = adapter
        for (i in 0 until lvData.count) {
            if (groupList[i].selected) lvData.setItemChecked(i, true)
            else lvData.setItemChecked(i, false)
        }
    }
}