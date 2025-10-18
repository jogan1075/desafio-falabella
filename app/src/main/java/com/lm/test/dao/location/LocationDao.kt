package com.lm.test.dao.location

import androidx.room.Dao
import com.lm.test.application.AppDatabase
import com.lm.test.dataModels.LocationModel

@Dao
abstract class LocationDao(db: AppDatabase) {

    private val locationInterface: ILocation = db.locationInterface()

    fun insertLocation(location: LocationModel) {
        return locationInterface.insertLocation(location)
    }

    fun getLocation(id: String): LocationModel {
        return locationInterface.getLocation(id)
    }

}