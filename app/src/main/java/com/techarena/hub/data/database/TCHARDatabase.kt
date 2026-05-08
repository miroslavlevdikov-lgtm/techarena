package com.techarena.hub.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.techarena.hub.data.dao.CartItemDao
import com.techarena.hub.data.dao.OrderDao
import com.techarena.hub.data.database.converter.Converters
import com.techarena.hub.data.entity.TCHARCartItemEntity
import com.techarena.hub.data.entity.TCHAROrderEntity

@Database(
    entities = [TCHARCartItemEntity::class, TCHAROrderEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class TCHARDatabase : RoomDatabase() {

    abstract fun cartItemDao(): CartItemDao

    abstract fun orderDao(): OrderDao
}