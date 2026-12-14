package edu.logiroute.ui.preview

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.logiroute.ui.component.RouteDetailCard
import edu.logiroute.ui.component.VehicleCapacityIndicator
import edu.logiroute.ui.component.VehicleDetailCard
import edu.logiroute.ui.theme.ByteBloomCharcoalBlue
import edu.logiroute.ui.theme.ByteBloomJetBlack
import edu.logiroute.ui.theme.ByteBloomTextPrimary
import org.byte_bloom.flux.domain.model.RegionalZone
import org.byte_bloom.flux.domain.model.Route
import org.byte_bloom.flux.domain.model.Vehicle
import org.byte_bloom.flux.domain.model.Warehouse

@Preview
@Composable
fun VehicleDetailCardStatesPreview() {
    val sampleHub = Warehouse(
        id = "WH-101",
        name = "Northern Logistics Hub",
        regionalZone = RegionalZone.NORTH,
        latitude = 32.0,
        longitude = 35.0
    )

    val sampleVehicle = Vehicle(
        id = "VH-9021",
        currentHub = sampleHub,
        maxCapacityKg = 10000.0,
        costPerKm = 2.45
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ByteBloomJetBlack)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Vehicle Load States",
            color = ByteBloomTextPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )

        // Safe Load (25%)
        VehicleDetailCard(
            vehicle = sampleVehicle,
            currentLoadKg = 2500.0
        )

        // Heavy Load (82%)
        VehicleDetailCard(
            vehicle = sampleVehicle,
            currentLoadKg = 8200.0
        )

        // Overloaded Alert (105%)
        VehicleDetailCard(
            vehicle = sampleVehicle,
            currentLoadKg = 10500.0
        )
    }
}

@Preview
@Composable
fun RouteDetailCardStatesPreview() {
    val localOrigin = Warehouse(
        id = "WH-001",
        name = "City Hub",
        regionalZone = RegionalZone.CENTRAL,
        latitude = 31.5,
        longitude = 34.4
    )
    val localDestination = Warehouse(
        id = "WH-002",
        name = "Port Depot",
        regionalZone = RegionalZone.SOUTH,
        latitude = 31.3,
        longitude = 34.3
    )

    val longOrigin = Warehouse(
        id = "WH-N01",
        name = "Northern Metropolitan Distribution Center",
        regionalZone = RegionalZone.NORTH,
        latitude = 32.8,
        longitude = 35.1
    )
    val longDestination = Warehouse(
        id = "WH-S09",
        name = "Southern Cross-Country Freight Terminal",
        regionalZone = RegionalZone.SOUTH,
        latitude = 29.5,
        longitude = 34.9
    )

    val shortTransitRoute = Route(
        id = "RT-101",
        originHub = localOrigin,
        destinationHub = localDestination,
        distanceKm = 42.0,
        typicalDelayMin = 25.0
    )

    val longDelayedRoute = Route(
        id = "RT-209",
        originHub = longOrigin,
        destinationHub = longDestination,
        distanceKm = 680.0,
        typicalDelayMin = 145.0
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ByteBloomJetBlack)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Route Transit States",
            color = ByteBloomTextPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )

        RouteDetailCard(
            route = shortTransitRoute,
            onClick = {}
        )

        RouteDetailCard(
            route = longDelayedRoute,
            onClick = {}
        )
    }
}

@Preview
@Composable
fun VehicleCapacityIndicatorThresholdsPreview() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(ByteBloomCharcoalBlue)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        VehicleCapacityIndicator(currentLoadKg = 4500.0, maxCapacityKg = 10000.0)
        VehicleCapacityIndicator(currentLoadKg = 8200.0, maxCapacityKg = 10000.0)
        VehicleCapacityIndicator(currentLoadKg = 10500.0, maxCapacityKg = 10000.0)
    }
}