package com.ingenico.pospayment.sv.db.dao

import androidx.room.*
import com.ingenico.pospayment.sv.db.entity.SvTerminalState

@Dao
internal interface SvTerminalStateDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(value: SvTerminalState): Long

    @Update(onConflict = OnConflictStrategy.ABORT)
    suspend fun update(value: SvTerminalState): Int

    @Delete
    suspend fun delete(value: SvTerminalState): Int

    @Query("SELECT * FROM ${SvTerminalState.Database.TABLE_NAME}")
    suspend fun getAll(): List<SvTerminalState>

}

