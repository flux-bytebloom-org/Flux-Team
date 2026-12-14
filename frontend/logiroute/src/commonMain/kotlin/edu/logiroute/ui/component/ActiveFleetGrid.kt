package edu.logiroute.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.logiroute.ui.theme.*
import org.byte_bloom.flux.domain.model.RegionalZone
import org.byte_bloom.flux.domain.model.Vehicle
import org.byte_bloom.flux.domain.model.Warehouse

@Composable
fun ActiveFleetGrid(
    vehicles: List<Vehicle>,
    vehicleLoads: Map<String, Double> = emptyMap(),
    modifier: Modifier = Modifier
) {
    if (vehicles.isEmpty()) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(ByteBloomJetBlack),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "No Vehicles in Fleet",
                color = ByteBloomTextDisabled,
                fontSize = 15.sp
            )
        }
        return
    }
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 280.dp),
        modifier = modifier
            .fillMaxSize()
            .background(ByteBloomJetBlack),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(
            items = vehicles,
            key = { it.id },
            contentType = { "vehicle_item" }
        ) { vehicle ->
            val currentLoad = vehicleLoads[vehicle.id] ?: 0.0
            val exceedsThreshold = currentLoad > vehicle.maxCapacityKg * 0.85
            val warningBorderColor = if (currentLoad > vehicle.maxCapacityKg) {
                ByteBloomErrorRed
            } else {
                ByteBloomWarningAmber
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .then(
                        if (exceedsThreshold) {
                            Modifier.border(
                                width = 2.dp,
                                color = warningBorderColor,
                                shape = RoundedCornerShape(12.dp)
                            )
                        } else {
                            Modifier
                        }
                    )
            ) {
                VehicleDetailCard(
                    vehicle = vehicle,
                    currentLoadKg = currentLoad,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Preview
@Composable
fun ActiveFleetGridPreview() {
    val hub001 = Warehouse(
        id = "WH-001",
        name = "Hub-001",
        regionalZone = RegionalZone.CENTRAL,
        latitude = 37.91,
        longitude = -88.46
    )
    val hub002 = Warehouse(
        id = "WH-002",
        name = "Hub-002",
        regionalZone = RegionalZone.WEST,
        latitude = 29.64,
        longitude = -99.44
    )
    val hub003 = Warehouse(
        id = "WH-003",
        name = "Hub-003",
        regionalZone = RegionalZone.NORTH,
        latitude = 34.88,
        longitude = -86.58
    )
    val fleetVehicles = listOf(
        Vehicle(
            id = "VH-001",
            currentHub = hub001,
            maxCapacityKg = 1000.0,
            costPerKm = 2.5
        ),
        Vehicle(
            id = "VH-002",
            currentHub = hub002,
            maxCapacityKg = 1500.0,
            costPerKm = 3.0
        ),
        Vehicle(
            id = "VH-003",
            currentHub = hub003,
            maxCapacityKg = 800.0,
            costPerKm = 2.0
        )
    )
    val fleetLoads = mapOf(
        "VH-001" to 500.0,
        "VH-002" to 1350.0,
        "VH-003" to 900.0
    )
    ActiveFleetGrid(
        vehicles = fleetVehicles,
        vehicleLoads = fleetLoads
    )
}