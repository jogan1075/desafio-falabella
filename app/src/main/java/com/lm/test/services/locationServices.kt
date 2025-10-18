package com.lm.test.services

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import androidx.annotation.RequiresPermission
import androidx.core.content.ContextCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import com.google.android.gms.tasks.OnSuccessListener


data class locationPermissions(
    var coarseLocation: Boolean,
    var fineLocation: Boolean
)

class appLocationServices(var locationClient: FusedLocationProviderClient){

    var locationPerms = locationPermissions(false, false)
    var locationData: Location? = null

    fun getPermission(context: Context){
        val hasCoarseLocationPermission = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        val hasFineLocationPermission = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        this.locationPerms.coarseLocation = hasCoarseLocationPermission
        this.locationPerms.fineLocation = hasFineLocationPermission

    }

    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    fun getCurrentLocation(
        usePreciseLocation: Boolean,
        onSuccessListener: (Location) -> (Unit) = {},
    ){
        val priority = if (usePreciseLocation) {
            Priority.PRIORITY_HIGH_ACCURACY
        } else {
            Priority.PRIORITY_BALANCED_POWER_ACCURACY
        }
        val result = this.locationClient.getCurrentLocation(
            priority,
            CancellationTokenSource().token,
        ).addOnSuccessListener {
            onSuccessListener(it)
        }
    }



}