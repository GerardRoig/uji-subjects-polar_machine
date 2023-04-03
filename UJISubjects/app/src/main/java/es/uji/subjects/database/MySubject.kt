package es.uji.subjects.database

import android.os.Parcel
import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mysubject_table")
data class MySubject (
    @PrimaryKey
    val code: String
) : Parcelable
{
    constructor(parcel: Parcel) : this(parcel.readString()!!) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(code)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<MySubject> {
        override fun createFromParcel(parcel: Parcel): MySubject {
            return MySubject(parcel)
        }

        override fun newArray(size: Int): Array<MySubject?> {
            return arrayOfNulls(size)
        }
    }

}