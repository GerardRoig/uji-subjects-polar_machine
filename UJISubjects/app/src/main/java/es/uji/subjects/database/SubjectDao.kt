package es.uji.subjects.database

import androidx.room.*

@Dao
interface SubjectDao{

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun addSubject(subject: Subject)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun addGroup(group: MyGroup)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun addMySubject(subject: MySubject)

    @Query("SELECT * FROM subject_table ORDER BY code")
    fun getAllSubjects(): List<Subject>

    @Query("SELECT * FROM subject_table INNER JOIN mysubject_table ON subject_table.code = mysubject_table.code")
    fun getMySubjects(): List<Subject>

    @Query("SELECT * FROM group_table WHERE group_table.code LIKE :prefix || '%'  ORDER BY code")
    fun getGroups(prefix: String): List<MyGroup>

    @Query("SELECT COUNT(*) FROM mysubject_table WHERE code = :subjectCode")
    fun subjectExists(subjectCode: String): Int

    @Query("SELECT EXISTS(SELECT 1 FROM subject_table LIMIT 1)")
    fun isTableNotEmpty(): Boolean

    @Query("SELECT EXISTS(SELECT 1 FROM mysubject_table LIMIT 1)")
    fun textCheck(): Boolean

    @Query("SELECT * FROM subject_table WHERE  subject_table.code LIKE :prefix || '%' OR subject_table.name LIKE :prefix || '%' ORDER BY code")
    fun getSubjectByPrefix(prefix: String): List<Subject>

    //Delete
    @Query("DELETE FROM mysubject_table WHERE code = :mySubject")
    fun deleteMySubject(mySubject: String)

}