package com.ingenico.pospayment.sv.db.entity

import androidx.room.*
import com.ingenico.util.hashcode.HashCodeUtil

@Entity(
    tableName = SvTransactionLogKey.Database.TABLE_NAME,
    indices = [Index(SvTransactionLogKey.Database.FIELD_TID_STATE_ID)],
    foreignKeys = [
        ForeignKey(
            entity = SvTidState::class,
            parentColumns = [SvTidState.Database.FIELD_ID],
            childColumns = [SvTransactionLogKey.Database.FIELD_TID_STATE_ID],
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.RESTRICT
        )
    ]
)
internal data class SvTransactionLogKey(
    @ColumnInfo(name = Database.FIELD_TID_STATE_ID)
    val tidStateId: Long,
    @ColumnInfo(name = Database.FIELD_TERMINAL_KEY_ALIAS)
    val terminalKeyAlias: String,
    @ColumnInfo(name = Database.FIELD_TRANSACTION_KEY, typeAffinity = ColumnInfo.BLOB)
    val logEncryptionKey: ByteArray,
    @ColumnInfo(name = Database.FIELD_TRANSACTION_IV, typeAffinity = ColumnInfo.BLOB)
    val iv: ByteArray
) {

    @ColumnInfo(name = Database.FIELD_ID)
    @PrimaryKey(autoGenerate = true)
    var id: Long = 0L

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as SvTransactionLogKey

        if (tidStateId != other.tidStateId) return false
        if (terminalKeyAlias != other.terminalKeyAlias) return false
        if (!logEncryptionKey.contentEquals(other.logEncryptionKey)) return false
        if (!iv.contentEquals(other.iv)) return false
        if (id != other.id) return false

        return true
    }

    override fun hashCode(): Int =
        HashCodeUtil()
            .append(id)
            .append(tidStateId)
            .append(terminalKeyAlias)
            .append(logEncryptionKey)
            .hashCode

    object Database {
        const val TABLE_NAME = "transaction_log_keys"
        const val FIELD_ID = "id"
        const val FIELD_TID_STATE_ID = "tid_state_id"
        const val FIELD_TERMINAL_KEY_ALIAS = "term_key_alias"
        const val FIELD_TRANSACTION_KEY = "transaction_key"
        const val FIELD_TRANSACTION_IV = "transaction_iv"
    }

}