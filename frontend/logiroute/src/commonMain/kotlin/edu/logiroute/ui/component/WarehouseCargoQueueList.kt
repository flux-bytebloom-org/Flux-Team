package edu.logiroute.ui.component

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.logiroute.ui.theme.*
import org.byte_bloom.flux.domain.model.Package
import org.byte_bloom.flux.domain.model.Priority
import org.byte_bloom.flux.domain.model.RegionalZone
import org.byte_bloom.flux.domain.model.Warehouse

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun WarehouseCargoQueueList(
    cargoQueue: List<Package>,
    modifier: Modifier = Modifier
) {
    val priorityOrder = listOf(
        Priority.URGENT,
        Priority.STANDARD,
        Priority.LOW
    )

    val groupedPackages = remember(cargoQueue) {
        cargoQueue.groupBy { it.priority }
    }

    if (cargoQueue.isEmpty()) {
        EmptyCargoQueue(modifier = modifier)
        return
    }

    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        priorityOrder.forEach { priority ->
            val packages = groupedPackages[priority].orEmpty()
            if (packages.isNotEmpty()) {
                stickyHeader(
                    key = "header_${priority.name}",
                    contentType = "priority_header"
                ) {
                    CargoPriorityHeader(
                        priority = priority,
                        count = packages.size
                    )
                }

                items(
                    items = packages,
                    key = { it.id },
                    contentType = { "package_item" }
                ) { packageItem ->
                    CargoQueueItem(packageItem = packageItem)
                }
            }
        }
    }
}

@Composable
private fun CargoPriorityHeader(
    priority: Priority,
    count: Int
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(ByteBloomInkBlack)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${priority.name} CARGO ($count)",
                color = ByteBloomTextPrimary,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(ByteBloomBorder)
        )
    }
}

@Composable
private fun CargoQueueItem(
    packageItem: Package
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(ByteBloomCharcoalBlue)
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        PackagePriorityBadge(
            packageItem = packageItem,
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = "Destination: ${packageItem.destinationHub.name}",
            color = ByteBloomTextSecondary,
            fontSize = 13.sp,
            modifier = Modifier.padding(horizontal = 4.dp)
        )
    }
}

@Composable
private fun EmptyCargoQueue(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(180.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "No Pending Cargo",
            color = ByteBloomTextDisabled,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Preview(showBackground = true)
@Composable
fun WarehouseCargoQueueListPreview() {
    val originWarehouse = Warehouse(
        id = "WH-001",
        name = "Central Hub",
        regionalZone = RegionalZone.CENTRAL,
        latitude = 31.5,
        longitude = 34.46
    )

    val northWarehouse = Warehouse(
        id = "WH-002",
        name = "North Hub",
        regionalZone = RegionalZone.NORTH,
        latitude = 32.0,
        longitude = 35.0
    )

    val southWarehouse = Warehouse(
        id = "WH-003",
        name = "South Hub",
        regionalZone = RegionalZone.SOUTH,
        latitude = 31.2,
        longitude = 34.3
    )

    val samplePackages = listOf(
        Package("PKG-001", 450.0, originWarehouse, northWarehouse, Priority.URGENT),
        Package("PKG-002", 320.0, originWarehouse, southWarehouse, Priority.STANDARD),
        Package("PKG-003", 180.0, originWarehouse, northWarehouse, Priority.LOW),
        Package("PKG-004", 520.0, originWarehouse, southWarehouse, Priority.URGENT),
        Package("PKG-005", null, originWarehouse, northWarehouse, Priority.STANDARD)
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(ByteBloomJetBlack)
            .padding(16.dp)
    ) {
        WarehouseCargoQueueList(cargoQueue = samplePackages)
    }
}