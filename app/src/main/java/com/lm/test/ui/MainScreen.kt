package com.lm.test.presentation.ui

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.lm.test.presentation.viewmodel.LocationViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun MainScreen(viewModel: LocationViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsState()
    var hasPermission by remember { mutableStateOf(false) }

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { perms ->
        hasPermission = perms[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
                perms[Manifest.permission.ACCESS_COARSE_LOCATION] == true
    }

    LaunchedEffect(Unit) {
        // ask permissions on startup; can be made manual
        launcher.launch(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION))
    }

    DisposableEffect(hasPermission) {
        if (hasPermission) viewModel.startCollection() else viewModel.stopCollection()
        onDispose { viewModel.stopCollection() }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Ubicación en tiempo real (≈2s)")
        Spacer(Modifier.height(12.dp))
        state.current?.let {
            Text("Lat: ${it.latitude}")
            Text("Lon: ${it.longitude}")
            Text("ts: ${it.timestamp}")
        } ?: Text("Sin ubicación todavía")
        Spacer(Modifier.height(20.dp))
        Button(onClick = { launcher.launch(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION)) }) {
            Text("Solicitar permisos")
        }
    }
}
