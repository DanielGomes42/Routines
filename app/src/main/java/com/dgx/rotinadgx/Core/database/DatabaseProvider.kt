package com.dgx.rotinadgx.Core.database


import android.content.Context
import androidx.room3.Room
import com.dgx.rotinadgx.Data.local.database.AppDatabase

object DatabaseProvider {

    @Volatile
    private var INSTANCE: AppDatabase? = null

    fun getDatabase(context: Context): AppDatabase {

        return INSTANCE ?: synchronized(this) {

            val instance = Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "rotina_dgx_database"
            ).build()

            INSTANCE = instance

            instance
        }
    }
}