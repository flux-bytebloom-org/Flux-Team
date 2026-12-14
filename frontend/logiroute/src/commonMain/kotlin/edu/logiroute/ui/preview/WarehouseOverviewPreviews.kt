package edu.logiroute.ui.preview

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import edu.logiroute.ui.component.WarehouseOperationalOverview
import org.byte_bloom.flux.domain.model.Package
import org.byte_bloom.flux.domain.model.Priority
import org.byte_bloom.flux.domain.model.RegionalZone
import org.byte_bloom.flux.domain.model.Vehicle
import org.byte_bloom.flux.domain.model.Warehouse

private fun createHubs(): List<Warehouse> = listOf(
    Warehouse("WH-001", "Hub-001", RegionalZone.CENTRAL, 37.91, -88.46),
    Warehouse("WH-002", "Hub-002", RegionalZone.WEST, 29.64, -99.44),
    Warehouse("WH-003", "Hub-003", RegionalZone.NORTH, 34.88, -86.58),
    Warehouse("WH-004", "Hub-004", RegionalZone.SOUTH, 31.50, 34.46)
)

@Preview
@Composable
fun WarehouseHeavyDataPreview() {
    val hubs = createHubs()
    val priorities = Priority.entries
    val heavyWarehouse = Warehouse(
        id = "WH-001",
        name = "Hub-001",
        regionalZone = RegionalZone.CENTRAL,
        latitude = 37.91,
        longitude = -88.46
    ).apply {
        repeat(50) { index ->
            val pkgNumber = (index + 1).toString().padStart(3, '0')
            val destination = hubs[(index + 1) % hubs.size]
            val priority = priorities[index % priorities.size]
            val weight = 120.0 + (index % 7) * 45.0
            addPackage(
                Package(
                    id = "PKG-$pkgNumber",
                    weight = weight,
                    originHub = this,
                    destinationHub = destination,
                    priority = priority
                )
            )
        }

        repeat(12) { index ->
            val vhNumber = (index + 1).toString().padStart(3, '0')
            val capacity = 1200.0 + (index % 4) * 250.0
            val costPerKm = 2.0 + (index % 5) * 0.5
            addVehicle(
                Vehicle(
                    id = "VH-$vhNumber",
                    currentHub = this,
                    maxCapacityKg = capacity,
                    costPerKm = costPerKm
                )
            )
        }
    }

    WarehouseOperationalOverview(warehouse = heavyWarehouse)
}

@Preview
@Composable
fun WarehouseOverloadedStatePreview() {
    val hubs = createHubs()
    val overloadedWarehouse = Warehouse(
        id = "WH-002",
        name = "Hub-002",
        regionalZone = RegionalZone.WEST,
        latitude = 29.64,
        longitude = -99.44
    ).apply {
        addPackage(Package("PKG-001", 1400.0, this, hubs[0], Priority.URGENT))
        addPackage(Package("PKG-002", 950.0, this, hubs[2], Priority.URGENT))
        addPackage(Package("PKG-003", 700.0, this, hubs[3], Priority.STANDARD))
        addVehicle(Vehicle("VH-001", this, 1000.0, 2.5))
        addVehicle(Vehicle("VH-002", this, 800.0, 3.0))
    }

    WarehouseOperationalOverview(warehouse = overloadedWarehouse)
}

@Preview
@Composable
fun WarehouseZeroStatePreview() {
    val emptyWarehouse = Warehouse(
        id = "WH-003",
        name = "Hub-003",
        regionalZone = RegionalZone.NORTH,
        latitude = 34.88,
        longitude = -86.58
    )

    WarehouseOperationalOverview(warehouse = emptyWarehouse)
}
