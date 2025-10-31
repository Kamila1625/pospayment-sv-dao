package com.ingenico.pospayment.sv.db.dao

import androidx.room.*
import com.ingenico.pospayment.sv.db.entity.SvTransactionRecord

@Suppress("TooManyFunctions")
@Dao
internal interface SvTransactionRecordDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(value: SvTransactionRecord): Long

    @Update(onConflict = OnConflictStrategy.ABORT)
    suspend fun update(value: SvTransactionRecord): Int

    @Delete
    suspend fun delete(value: SvTransactionRecord): Int

    @Query(
        value = "SELECT * FROM ${SvTransactionRecord.Database.TABLE_NAME}" +
                " WHERE ${SvTransactionRecord.Database.FIELD_ID} == :arg0"
    )
    suspend fun getById(arg0: Long): SvTransactionRecord

    @Query(
        "SELECT * FROM ${SvTransactionRecord.Database.TABLE_NAME}" +
        " WHERE ${SvTransactionRecord.Database.FIELD_ORIGINAL_RECORD_ID} == :arg0"
    )
    suspend fun getByOriginalRecordId(arg0: Long): List<SvTransactionRecord>

    @Query(
        "SELECT * FROM ${SvTransactionRecord.Database.TABLE_NAME}" +
        " WHERE ${SvTransactionRecord.Database.FIELD_STAN} == :arg0"
    )
    suspend fun getByStan(arg0: Int?): List<SvTransactionRecord>

    @Query(
        "SELECT * FROM ${SvTransactionRecord.Database.TABLE_NAME}" +
        " WHERE ${SvTransactionRecord.Database.FIELD_AUTH_CODE} == :arg0"
    )
    suspend fun getByAuthCode(arg0: String?): List<SvTransactionRecord>

    @Query(
        "SELECT * FROM ${SvTransactionRecord.Database.TABLE_NAME}" +
        " WHERE ${SvTransactionRecord.Database.FIELD_RESPONSE_RRN} == :arg0"
    )
    suspend fun getByResponseRrn(arg0: String?): List<SvTransactionRecord>

    @Query(
        "SELECT * FROM ${SvTransactionRecord.Database.TABLE_NAME}" +
        " WHERE ${SvTransactionRecord.Database.FIELD_REQUEST_RRN} == :arg0"
    )
    suspend fun getByRequestRrn(arg0: String?): List<SvTransactionRecord>

    @Query(
        "SELECT * FROM ${SvTransactionRecord.Database.TABLE_NAME}" +
        " WHERE ${SvTransactionRecord.Database.FIELD_STATUS} <> :arg0"
    )
    suspend fun getByStatusNot(arg0: Int): List<SvTransactionRecord>

    @Query(
        "SELECT * FROM ${SvTransactionRecord.Database.TABLE_NAME}" +
        " WHERE ${SvTransactionRecord.Database.FIELD_TID_STATE_ID} == :arg0"
    )
    suspend fun getByTidStateId(arg0: Long): List<SvTransactionRecord>
}