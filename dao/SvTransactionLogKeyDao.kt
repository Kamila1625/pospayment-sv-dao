package com.ingenico.pospayment.sv.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ingenico.pospayment.sv.db.entity.SvTransactionLogKey

@Dao
internal interface SvTransactionLogKeyDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(value: SvTransactionLogKey): Long

    @Query("SELECT * FROM ${SvTransactionLogKey.Database.TABLE_NAME}")
    suspend fun getAll(): List<SvTransactionLogKey>

    @Query(
        value = """ SELECT * FROM ${SvTransactionLogKey.Database.TABLE_NAME}
                      WHERE ${SvTransactionLogKey.Database.FIELD_TID_STATE_ID} == :tidStateId"""
    )
    suspend fun getByTidStateId(tidStateId: Long): SvTransactionLogKey?

}
