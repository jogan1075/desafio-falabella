package com.lm.test.dataModels

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName


@Entity(tableName = "Location")
data class LocationModel(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @SerializedName("latitude") var latitude: Double,
    @SerializedName("longitude")var longitude: Double,
)
