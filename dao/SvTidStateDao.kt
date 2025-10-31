package com.ingenico.pospayment.sv.db.dao

import androidx.room.*
import com.ingenico.pospayment.sv.db.entity.SvTidState
import io.reactivex.Single

@Dao
internal interface SvTidStateDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(value: SvTidState): Long

    @Update(onConflict = OnConflictStrategy.ABORT)
    suspend fun update(value: SvTidState): Int

    @Delete
    suspend fun delete(value: SvTidState): Int

    @Query("SELECT * FROM ${SvTidState.Database.TABLE_NAME}")
    fun getAll(): Single<List<SvTidState>>

    @Query(
        value = """ SELECT * FROM ${SvTidState.Database.TABLE_NAME}
                      WHERE ${SvTidState.Database.FIELD_ID} == :arg0"""
    )
    fun getById(arg0: Long): Single<SvTidState>

    @Query(
        "SELECT * from ${SvTidState.Database.TABLE_NAME}" +
        " WHERE ${SvTidState.Database.FIELD_BATCH_STATE} IN (:states)"
    )
    fun getStateInStates(states: IntArray): Single<List<SvTidState>>

    @Query(
        "SELECT * from ${SvTidState.Database.TABLE_NAME}" +
        " WHERE ${SvTidState.Database.FIELD_BATCH_STATE} NOT IN (:states)"
    )
    fun getNotStateInStates(states: IntArray): Single<List<SvTidState>>
}