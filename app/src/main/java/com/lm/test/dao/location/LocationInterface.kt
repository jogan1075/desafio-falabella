package com.lm.test.dao.location

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.lm.test.dataModels.LocationModel

@Dao

interface ILocation {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertLocation(vararg location: LocationModel)

    @Query("SELECT * FROM Location WHERE Location.id = :id")
    fun getLocation(id: String): LocationModel
}