package com.ingenico.pospayment.sv.db.entity

import androidx.annotation.IntDef
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.ingenico.pospayment.sv.db.entity.SvTidState.State.BATCH_STATE_UNKNOWN

@Entity(tableName = SvTidState.Database.TABLE_NAME)
internal class SvTidState(
    @ColumnInfo(name = Database.FIELD_TID)
    val tid: String,
    @ColumnInfo(name = Database.FIELD_BATCH_NUMBER)
    val batchNumber: Int
) {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = Database.FIELD_ID)
    var id: Long = 0L

    @ColumnInfo(name = Database.FIELD_BATCH_STATE)
    @BatchStateDef
    var batchState: Int = BATCH_STATE_UNKNOWN

    private fun buildNonNullDump(): StringBuilder{
        val notNullsSb = StringBuilder(
            "objRef=[${super.toString()}]\n" +
            "tid=[$tid]\n"
        )

        fun <T> T?.appendWithName(name: String) {
            if (this != null)
                notNullsSb.append("$name=[$this]\n")
        }

        id.appendWithName("id")
        tid.appendWithName("tid")
        batchState.appendWithName("batchState")
        batchNumber.appendWithName("batchNumber")

        return notNullsSb
    }

    override fun toString(): String {
        return buildNonNullDump().toString()
    }

    object Database {
        const val TABLE_NAME = "tid_states"
        const val FIELD_ID = "id"
        const val FIELD_TID = "tid"
        const val FIELD_BATCH_STATE = "batchState"
        const val FIELD_BATCH_NUMBER = "batchNumber"
    }

    object State {
        const val BATCH_STATE_UNKNOWN = -1
        const val BATCH_STATE_OPEN = 0
        const val BATCH_STATE_CLOSING = 1
        const val BATCH_STATE_CLOSED = 2
    }

    @Retention(AnnotationRetention.SOURCE)
    @IntDef(
        State.BATCH_STATE_UNKNOWN,
        State.BATCH_STATE_OPEN,
        State.BATCH_STATE_CLOSING,
        State.BATCH_STATE_CLOSED
    )
    annotation class BatchStateDef
}