package com.lm.test

import android.Manifest
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresPermission
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.google.android.gms.location.LocationServices
import com.lm.test.application.AppDatabase
import com.lm.test.dataModels.LocationModel
import com.lm.test.services.appLocationServices
import com.lm.test.ui.theme.LMTESTTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    @SuppressLint("MissingPermission")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            LMTESTTheme {
                MainContent()
            }
        }
    }
}

@RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
@Composable
fun MainContent(){
   /* val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    val locationClient = remember {
        LocationServices.getFusedLocationProviderClient(ctx)
    }

    val locationService = appLocationServices(locationClient)
    locationService.getPermission(context = ctx)*/

    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    val locationClient = remember { LocationServices.getFusedLocationProviderClient(ctx) }
    val locationService = remember { appLocationServices(locationClient) }

    var hasPermission by remember { mutableStateOf(false) }

    // 1️⃣ Declarar launcher estable
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions(),
        onResult = { permissions ->
            hasPermission = permissions.values.all { it }
        }
    )

    // 2️⃣ Lanzar solicitud de permisos sólo una vez
    LaunchedEffect(Unit) {
        permissionLauncher.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
            )
        )
    }

   /* if(locationService.locationPerms.fineLocation && locationService.locationPerms.coarseLocation){
        locationService.getCurrentLocation(
            usePreciseLocation = true
        ){
            locationService.locationData = it
            println("Location data: ${locationService.locationData}")
            val locationModel = LocationModel(id = 1, latitude = it.latitude, longitude = it.longitude)
        }
    } else {
        val locationPermissionLauncher = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestMultiplePermissions(),
            onResult = { permissions ->
                val granted = permissions.values.all { it }
                if (granted) {
                    locationService.getCurrentLocation(
                        usePreciseLocation = true
                    ){
                        locationService.locationData = it
                        println("Location data: ${locationService.locationData}")
                    }
                } else {
                }
            }
        )
        SideEffect {
            locationPermissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_COARSE_LOCATION,
                    Manifest.permission.ACCESS_FINE_LOCATION
                )
            )
        }


    }*/


    // 3️⃣ Cuando se conceden permisos, obtener ubicación
    LaunchedEffect(hasPermission) {
        if (hasPermission) {
            locationService.getCurrentLocation(true) { loc ->
                println("📍 Location data: ${loc.latitude}, ${loc.longitude}")

                scope.launch(Dispatchers.IO) {
                    val db = AppDatabase.getDatabase(ctx)
                    db.locationDao().insertLocation(
                        LocationModel(
                            id = 1,
                            latitude = loc.latitude,
                            longitude = loc.longitude
                        )
                    )
                }
            }
        }
    }

    // 4️⃣ UI
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Hola Android!")
            if (hasPermission && locationService.locationData != null) {
                Text("Lat: ${locationService.locationData?.latitude}")
                Text("Lon: ${locationService.locationData?.longitude}")
            } else {
                Text("Esperando permisos o ubicación…")
            }
        }
    }

 /*   Scaffold()
    { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Greeting(
                name = "Android",
                modifier = Modifier.padding(innerPadding)
            )
        }

    }*/
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hola $name!",
        modifier = modifier
    )
}

@SuppressLint("MissingPermission")
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    LMTESTTheme {
        MainContent()
    }
}