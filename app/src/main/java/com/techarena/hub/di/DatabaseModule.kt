package com.techarena.hub.di

import androidx.room.Room
import com.techarena.hub.data.database.TCHARDatabase
import org.koin.dsl.module

private const val DB_NAME = "techgames_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = TCHARDatabase::class.java,
            name = DB_NAME
        ).build()
    }

    single { get<TCHARDatabase>().cartItemDao() }

    single { get<TCHARDatabase>().orderDao() }
}