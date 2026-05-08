package com.techarena.hub.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.techarena.hub.data.entity.TCHAROrderEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {

    @Query("SELECT * FROM orders")
    fun observeAll(): Flow<List<TCHAROrderEntity>>

    @Query("SELECT * FROM orders")
    suspend fun getAll(): List<TCHAROrderEntity>

    @Query("SELECT * FROM orders WHERE order_number = :orderNumber")
    fun observeByNumber(orderNumber: String): Flow<TCHAROrderEntity?>

    @Query("SELECT * FROM orders WHERE order_number = :orderNumber")
    suspend fun getByNumber(orderNumber: String): TCHAROrderEntity?

    @Insert
    suspend fun save(orderEntity: TCHAROrderEntity): Long

    @Query("DELETE FROM orders WHERE order_number = :orderNumber")
    suspend fun deleteByNumber(orderNumber: String)
}