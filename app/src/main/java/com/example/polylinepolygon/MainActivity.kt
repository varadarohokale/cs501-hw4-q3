package com.example.polylinepolygon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Polygon
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PolylinePolygonScreen()
        }
    }
}

@Composable
fun PolylinePolygonScreen() {
    val trailPoints = listOf(
        LatLng(42.3601, -71.0589),
        LatLng(42.3610, -71.0570),
        LatLng(42.3620, -71.0555),
        LatLng(42.3630, -71.0540)
    )

    val areaPoints = listOf(
        LatLng(42.3640, -71.0610),
        LatLng(42.3640, -71.0570),
        LatLng(42.3670, -71.0570),
        LatLng(42.3670, -71.0610)
    )

    var polylineColor by remember { mutableStateOf(Color.Blue) }
    var polygonColor by remember { mutableStateOf(Color.Green.copy(alpha = 0.4f)) }
    var polylineWidth by remember { mutableStateOf(10f) }
    var polygonWidth by remember { mutableStateOf(5f) }
    var infoText by remember { mutableStateOf("Tap the trail or area") }

    val cameraPositionState = rememberCameraPositionState()

    LaunchedEffect(Unit) {
        cameraPositionState.move(
            CameraUpdateFactory.newLatLngZoom(trailPoints[0], 14f)
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = infoText,
            modifier = Modifier.padding(12.dp)
        )

        Button(
            onClick = {
                polylineColor =
                    if (polylineColor == Color.Blue) Color.Red else Color.Blue
            },
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
        ) {
            Text("Change Polyline Color")
        }

        Button(
            onClick = {
                polygonColor =
                    if (polygonColor == Color.Green.copy(alpha = 0.4f)) {
                        Color.Yellow.copy(alpha = 0.4f)
                    } else {
                        Color.Green.copy(alpha = 0.4f)
                    }
            },
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
        ) {
            Text("Change Polygon Color")
        }

        Button(
            onClick = {
                polylineWidth =
                    if (polylineWidth == 10f) 20f else 10f

                polygonWidth =
                    if (polygonWidth == 5f) 10f else 5f
            },
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
        ) {
            Text("Change Width")
        }

        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState
        ) {
            Polyline(
                points = trailPoints,
                color = polylineColor,
                width = polylineWidth,
                clickable = true,
                onClick = {
                    infoText = "Govt Center to North Station trail overlay selected"
                }
            )

            Polygon(
                points = areaPoints,
                fillColor = polygonColor,
                strokeColor = Color.Black,
                strokeWidth = polygonWidth,
                clickable = true,
                onClick = {
                    infoText = "Little Italy overlay selected"
                }
            )
        }
    }
}