package es.uji.subjects.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Subject::class, MyGroup::class, MySubject::class], version = 4)
abstract class SubjectDatabase: RoomDatabase() {

    abstract fun subjectDao(): SubjectDao

    //Singleton
    companion object{
        @Volatile
        private var INSTANCE: SubjectDatabase? = null

        fun getDatabase(context: Context): SubjectDatabase{
            val tempInstance = INSTANCE
            if(tempInstance != null) {
                return tempInstance
            }
            synchronized(this){

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SubjectDatabase::class.java,
                    "subject_database"
                ).build()
                INSTANCE = instance
                return instance
            }
        }
    }
}