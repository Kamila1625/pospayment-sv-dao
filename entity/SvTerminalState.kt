package com.ingenico.pospayment.sv.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = SvTerminalState.Database.TABLE_NAME)
internal class SvTerminalState() {

    constructor(other: SvTerminalState) : this() {
        id = other.id
        stan = other.stan
    }

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = Database.FIELD_ID)
    var id: Long = 0L

    @ColumnInfo(name = Database.FIELD_STAN)
    var stan: Int = 0

    @ColumnInfo(name = Database.FIELD_INV_NUMBER)
    var invoiceNumber: Int = 0

    override fun toString(): String {
        return buildNonNullDump().toString()
    }

    private fun buildNonNullDump(): StringBuilder {
        val notNullsSb = StringBuilder("objRef=[${super.toString()}]")

        fun <T> T?.appendWithName(name: String) {
            if (this != null)
                notNullsSb.append("\n$name=[$this]")
        }

        id.appendWithName("id")

        stan.appendWithName("stan")

        invoiceNumber.appendWithName("invoiceNumber")

        return notNullsSb
    }

    object Database {
        const val TABLE_NAME = "terminal_state"
        const val FIELD_ID = "id"
        const val FIELD_STAN = "stan"
        const val FIELD_INV_NUMBER = "inv_number"
    }

}
