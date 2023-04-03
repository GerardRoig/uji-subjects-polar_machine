package es.uji.subjects.database

import android.os.Build
import android.os.Parcel
import android.os.Parcelable
import androidx.annotation.RequiresApi
import androidx.room.Entity

@Entity(tableName = "group_table", primaryKeys = ["code", "name", "room"])
data class MyGroup(
    val code: String,
    val name: String,
    val room: String,
    var selected: Boolean
): Parcelable {

    @RequiresApi(Build.VERSION_CODES.Q)
    constructor(parcel: Parcel) : this(
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readString()!!,
        parcel.readBoolean()
    )

    @RequiresApi(Build.VERSION_CODES.Q)
    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(code)
        parcel.writeString(name)
        parcel.writeString(room)
        parcel.writeBoolean(selected)
    }

    override fun describeContents(): Int {
        return 0
    }

    @RequiresApi(Build.VERSION_CODES.Q)
    companion object CREATOR : Parcelable.Creator<MyGroup> {
        override fun createFromParcel(parcel: Parcel): MyGroup {
            return MyGroup(parcel)
        }

        override fun newArray(size: Int): Array<MyGroup?> {
            return arrayOfNulls(size)
        }
    }
}