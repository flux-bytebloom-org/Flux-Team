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
import edu.logiroute.ui.component.PackagePriorityBadge
import edu.logiroute.ui.component.WarehouseSummaryCard
import edu.logiroute.ui.theme.ByteBloomJetBlack
import edu.logiroute.ui.theme.ByteBloomTextPrimary
import org.byte_bloom.flux.domain.model.Package
import org.byte_bloom.flux.domain.model.Priority
import org.byte_bloom.flux.domain.model.RegionalZone
import org.byte_bloom.flux.domain.model.Vehicle
import org.byte_bloom.flux.domain.model.Warehouse

@Preview
@Composable
fun PackagePriorityBadgeStatesPreview() {
    val originHub = Warehouse(
        id = "WH-001",
        name = "Central Distribution Hub",
        regionalZone = RegionalZone.CENTRAL,
        latitude = 31.5,
        longitude = 34.46
    )
    val destinationHub = Warehouse(
        id = "WH-002",
        name = "Northern Logistics Hub",
        regionalZone = RegionalZone.NORTH,
        latitude = 32.0,
        longitude = 35.0
    )

    val urgentPackage = Package(
        id = "PKG-1001",
        weight = 420.0,
        originHub = originHub,
        destinationHub = destinationHub,
        priority = Priority.URGENT
    )
    val standardPackage = Package(
        id = "PKG-1002",
        weight = 185.5,
        originHub = originHub,
        destinationHub = destinationHub,
        priority = Priority.STANDARD
    )
    val lowPackage = Package(
        id = "PKG-1003",
        weight = null,
        originHub = originHub,
        destinationHub = destinationHub,
        priority = Priority.LOW
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ByteBloomJetBlack)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Package Priority Badges",
            color = ByteBloomTextPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )

        PackagePriorityBadge(
            packageItem = urgentPackage,
            modifier = Modifier.fillMaxWidth()
        )
        PackagePriorityBadge(
            packageItem = standardPackage,
            modifier = Modifier.fillMaxWidth()
        )
        PackagePriorityBadge(
            packageItem = lowPackage,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview
@Composable
fun WarehouseSummaryCardActivePreview() {
    val destHub = Warehouse(
        id = "WH-202",
        name = "Southern Freight Hub",
        regionalZone = RegionalZone.SOUTH,
        latitude = 31.2,
        longitude = 34.3
    )

    val activeWarehouse = Warehouse(
        id = "WH-201",
        name = "Central Logistics Hub",
        regionalZone = RegionalZone.CENTRAL,
        latitude = 31.5,
        longitude = 34.46
    ).apply {
        addPackage(
            Package(
                id = "PKG-301",
                weight = 650.0,
                originHub = this,
                destinationHub = destHub,
                priority = Priority.URGENT
            )
        )
        addPackage(
            Package(
                id = "PKG-302",
                weight = 240.0,
                originHub = this,
                destinationHub = destHub,
                priority = Priority.STANDARD
            )
        )
        addVehicle(
            Vehicle(
                id = "VH-501",
                currentHub = this,
                maxCapacityKg = 2500.0,
                costPerKm = 2.75
            )
        )
        addVehicle(
            Vehicle(
                id = "VH-502",
                currentHub = this,
                maxCapacityKg = 1800.0,
                costPerKm = 2.15
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ByteBloomJetBlack)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Active Warehouse Summary",
            color = ByteBloomTextPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )

        WarehouseSummaryCard(
            warehouse = activeWarehouse,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview
@Composable
fun WarehouseSummaryCardEmptyQueuePreview() {
    val emptyQueueWarehouse = Warehouse(
        id = "WH-301",
        name = "Western Regional Hub",
        regionalZone = RegionalZone.WEST,
        latitude = 29.64,
        longitude = -99.44
    ).apply {
        addVehicle(
            Vehicle(
                id = "VH-601",
                currentHub = this,
                maxCapacityKg = 3000.0,
                costPerKm = 3.10
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ByteBloomJetBlack)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Empty Cargo Queue State",
            color = ByteBloomTextPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )

        WarehouseSummaryCard(
            warehouse = emptyQueueWarehouse,
            modifier = Modifier.fillMaxWidth()
        )
    }
}