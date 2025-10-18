package com.lm.test.application

import android.content.Context
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Room
import androidx.room.RoomDatabase
import com.lm.test.dao.location.ILocation
import com.lm.test.dao.location.LocationDao
import com.lm.test.dataModels.LocationModel

@Entity
@Database(entities = [
    LocationModel::class
], version = 1)
abstract class AppDatabase: RoomDatabase() {

    abstract fun locationInterface(): ILocation
    abstract fun locationDao(): LocationDao
    companion object{
        @Volatile
        private var INSTANCE: AppDatabase? = null
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "LtDatabase"
                ).fallbackToDestructiveMigration()
                    .enableMultiInstanceInvalidation()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}