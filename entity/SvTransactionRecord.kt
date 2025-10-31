package com.ingenico.pospayment.sv.db.entity

import androidx.annotation.IntDef
import androidx.room.*
import com.ingenico.dialect.common.impl.HostBundle
import com.ingenico.dialect.common.intf.MutableTypedContainer
import com.ingenico.dialect.sv.core.SvOperationId
import com.ingenico.dialect.sv.core.SvParam
import com.ingenico.pospayment.common.transaction.BaseTransactionRecord

@Entity(
    tableName = SvTransactionRecord.Database.TABLE_NAME,
    indices = [Index(SvTransactionRecord.Database.FIELD_TID_STATE_ID)],
    foreignKeys = [
        ForeignKey(
            entity = SvTidState::class,
            parentColumns = [SvTidState.Database.FIELD_ID],
            childColumns = [SvTransactionRecord.Database.FIELD_TID_STATE_ID],
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.RESTRICT
        )
    ]
)
internal class SvTransactionRecord(
    @ColumnInfo(name = Database.FIELD_OPERATION)
    var operation: SvOperationId
) : BaseTransactionRecord<SvParam> {

    constructor(other: SvTransactionRecord) : this(other.operation) {
        id = other.id
        originalRecordId = other.originalRecordId
        status = other.status
        tidStateId = other.tidStateId
        tid = other.tid
        authCode = other.authCode
        responseRrn = other.responseRrn
        requestRrn = other.requestRrn
        requestBundle.putAll(other.requestBundle)
        responseBundle.putAll(other.responseBundle)
        encryptedRequestData.putAll(other.encryptedRequestData)
        encryptedResponseData.putAll(other.encryptedResponseData)
    }

    @ColumnInfo(name = Database.FIELD_ID)
    @PrimaryKey(autoGenerate = true)
    override var id: Long = 0L

    @ColumnInfo(name = Database.FIELD_ORIGINAL_RECORD_ID)
    var originalRecordId: Long = 0L

    @ColumnInfo(name = Database.FIELD_STATUS)
    @TransactionRecordStatusDef
    var status = TR_STAT_INITIALIZED

    @ColumnInfo(name = Database.FIELD_TID_STATE_ID)
    override var tidStateId: Long = 0L

    @field:ColumnInfo(name = Database.FIELD_TID)
    override var tid: String? = null
        get() {
            field = requestBundle[SvParam.CARD_ACCEPTOR_TERMINAL_ID, String::class.java]
            return field
        }
        set(value) {
            field = value
            value?.also { requestBundle[SvParam.CARD_ACCEPTOR_TERMINAL_ID] = it }
        }

    @field:ColumnInfo(name = Database.FIELD_STAN)
    var stan: Int? = null
        get() {
            field = requestBundle[SvParam.STAN, Int::class.java]
            return field
        }
        set(value) {
            value?.also { requestBundle[SvParam.STAN] = it }
        }

    @field:ColumnInfo(name = Database.FIELD_AUTH_CODE)
    var authCode: String? = null
        get() {
            field = responseBundle[SvParam.APPROVAL_CODE, String::class.java]
            return field
        }
        set(value) {
            value?.also { responseBundle[SvParam.APPROVAL_CODE] = it }
        }

    @field:ColumnInfo(name = Database.FIELD_RESPONSE_RRN)
    var responseRrn: String? = null
        get() {
            field = responseBundle[SvParam.RETRIEVAL_REFERENCE_NUMBER, String::class.java]
            return field
        }
        set(value) {
            value?.also {
                responseBundle[SvParam.RETRIEVAL_REFERENCE_NUMBER] = it
            }
        }

    @field:ColumnInfo(name = Database.FIELD_REQUEST_RRN)
    var requestRrn: String? = null
        get() {
            field = requestBundle[SvParam.RETRIEVAL_REFERENCE_NUMBER, String::class.java]
            return field
        }
        set(value) {
            value?.also {
                requestBundle[SvParam.RETRIEVAL_REFERENCE_NUMBER] = it
            }
        }

    @ColumnInfo(name = Database.FIELD_REQUEST_BUNDLE)
    override var requestBundle: MutableTypedContainer<SvParam> = HostBundle()

    @ColumnInfo(name = Database.FIELD_RESPONSE_BUNDLE)
    override var responseBundle: MutableTypedContainer<SvParam> = HostBundle()

    @ColumnInfo(name = Database.FIELD_REQUEST_ENCRYPTED)
    override var encryptedRequestData: MutableMap<SvParam, ByteArray> = mutableMapOf()

    @ColumnInfo(name = Database.FIELD_RESPONSE_ENCRYPTED)
    override var encryptedResponseData: MutableMap<SvParam, ByteArray> = mutableMapOf()

    private fun buildNonNullDump(): StringBuilder {
        val notNullsSb = StringBuilder(
            "objRef=[${super.toString()}]\n" +
            "operation=[${operation.name}]\n"
        )

        fun <T> T?.appendWithName(name: String) {
            if (this != null)
                notNullsSb.append("$name=[$this]\n")
        }

        id.appendWithName("id")
        originalRecordId.appendWithName("originalRecordId")
        status.appendWithName("status")
        tid.appendWithName("tid")
        authCode.appendWithName("authCode")
        responseRrn.appendWithName("responseRrn")
        requestRrn.appendWithName("requestRrn")

        return notNullsSb
    }

    override fun toString(): String {
        return buildNonNullDump().toString()
    }

    object Database {
        const val TABLE_NAME = "transactions"

        const val FIELD_ID = "id"
        const val FIELD_ORIGINAL_RECORD_ID = "originalRecordId"
        const val FIELD_OPERATION = "operation"
        const val FIELD_STATUS = "status"
        const val FIELD_TID = "tid"
        const val FIELD_STAN = "stan"
        const val FIELD_AUTH_CODE = "authCode"
        const val FIELD_RESPONSE_RRN = "responseRrn"
        const val FIELD_REQUEST_RRN = "requestRrn"

        const val FIELD_REQUEST_BUNDLE = "request"
        const val FIELD_RESPONSE_BUNDLE = "response"

        const val FIELD_REQUEST_ENCRYPTED = "request_encrypted"
        const val FIELD_RESPONSE_ENCRYPTED = "response_encrypted"

        const val FIELD_TID_STATE_ID = "tidStateId"
    }

    @Retention(AnnotationRetention.SOURCE)
    @IntDef(
        TR_STAT_INITIALIZED,
        TR_STAT_ONLINE_SENT,
        TR_STAT_ONLINE_RECEIVED,
        TR_STAT_COMPLETE
    )
    annotation class TransactionRecordStatusDef

    companion object {
        const val TR_STAT_INITIALIZED = 0
        const val TR_STAT_ONLINE_SENT = 1
        const val TR_STAT_ONLINE_RECEIVED = 2
        const val TR_STAT_COMPLETE = 3
    }
}