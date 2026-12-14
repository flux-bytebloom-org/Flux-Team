package edu.logiroute.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.logiroute.ui.theme.*
import org.byte_bloom.flux.domain.model.Package
import org.byte_bloom.flux.domain.model.Priority
import org.byte_bloom.flux.domain.model.RegionalZone
import org.byte_bloom.flux.domain.model.Vehicle
import org.byte_bloom.flux.domain.model.Warehouse
import kotlin.math.roundToInt

private enum class OverviewTab {
    CARGO_QUEUE,
    STATIONED_FLEET
}

@Composable
fun WarehouseOperationalOverview(
    warehouse: Warehouse,
    modifier: Modifier = Modifier
) {
    val cargoQueue = remember(warehouse) { warehouse.getCargoQueue() }
    val stationedVehicles = remember(warehouse) { warehouse.getStationedVehicles() }
    val cargoWeight = cargoQueue.sumOf { (it.weight ?: 0.0).coerceAtLeast(0.0) }
    val fleetCapacity = stationedVehicles.sumOf { it.maxCapacityKg.coerceAtLeast(0.0) }
    val overloadKg = cargoWeight - fleetCapacity

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ByteBloomJetBlack)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (overloadKg > 0.0) {
            OverloadBanner(excessKg = overloadKg, modifier = Modifier.fillMaxWidth())
        }

        WarehouseSummaryCard(warehouse = warehouse, modifier = Modifier.fillMaxWidth())

        BoxWithConstraints(modifier = Modifier.fillMaxWidth().weight(1f)) {
            if (maxWidth >= 840.dp) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    WarehouseCargoQueueList(
                        cargoQueue = cargoQueue,
                        modifier = Modifier.weight(0.4f).fillMaxSize()
                    )
                    ActiveFleetGrid(
                        vehicles = stationedVehicles,
                        modifier = Modifier.weight(0.6f).fillMaxSize()
                    )
                }
            } else {
                CompactOverviewBody(
                    cargoQueue = cargoQueue,
                    stationedVehicles = stationedVehicles,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@Composable
private fun CompactOverviewBody(
    cargoQueue: List<Package>,
    stationedVehicles: List<Vehicle>,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableStateOf(OverviewTab.CARGO_QUEUE) }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OverviewTab.entries.forEach { tab ->
                val isSelected = selectedTab == tab
                val label = if (tab == OverviewTab.CARGO_QUEUE) "Cargo Queue" else "Stationed Fleet"
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isSelected) ByteBloomCharcoalBlue else ByteBloomInkBlack)
                        .clickable { selectedTab = tab }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        color = if (isSelected) ByteBloomTextPrimary else ByteBloomTextSecondary,
                        fontSize = 13.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }
        }

        when (selectedTab) {
            OverviewTab.CARGO_QUEUE -> WarehouseCargoQueueList(
                cargoQueue = cargoQueue,
                modifier = Modifier.fillMaxSize()
            )
            OverviewTab.STATIONED_FLEET -> ActiveFleetGrid(
                vehicles = stationedVehicles,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
private fun OverloadBanner(
    excessKg: Double,
    modifier: Modifier = Modifier
) {
    val formattedKg = ((excessKg * 100.0).roundToInt() / 100.0).toString()

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(ByteBloomErrorRed)
            .padding(horizontal = 14.dp, vertical = 12.dp)
    ) {
        Text(
            text = "⚠️ Warehouse Overloaded: Cargo queue weight exceeds stationed fleet capacity by $formattedKg kg.",
            color = ByteBloomInkBlack,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview
@Composable
fun WarehouseOperationalOverviewPreview() {
    val hub001 = Warehouse("WH-001", "Hub-001", RegionalZone.CENTRAL, 37.91, -88.46)
    val hub002 = Warehouse("WH-002", "Hub-002", RegionalZone.WEST, 29.64, -99.44)
    val warehouse = Warehouse("WH-003", "Hub-003", RegionalZone.NORTH, 34.88, -86.58).apply {
        addPackage(Package("PKG-001", 850.0, this, hub001, Priority.URGENT))
        addPackage(Package("PKG-002", 620.0, this, hub002, Priority.STANDARD))
        addPackage(Package("PKG-003", 300.0, this, hub001, Priority.LOW))
        addVehicle(Vehicle("VH-001", this, 1000.0, 2.5))
        addVehicle(Vehicle("VH-002", this, 500.0, 3.0))
    }
    WarehouseOperationalOverview(warehouse = warehouse)
}