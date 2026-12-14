package edu.logiroute.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.Modifier
import org.byte_bloom.flux.domain.model.Warehouse
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.logiroute.ui.theme.*
import androidx.compose.material3.Text
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import org.byte_bloom.flux.domain.model.Package
import org.byte_bloom.flux.domain.model.Priority.*
import org.byte_bloom.flux.domain.model.RegionalZone
import org.byte_bloom.flux.domain.model.Vehicle

@Composable
fun WarehouseSummaryCard(
    warehouse: Warehouse,
    modifier: Modifier = Modifier
) {
    LogiRouteCard(
        modifier = modifier
    ) {
            WarehouseIdentityBadge(
                warehouse = warehouse,
                modifier = Modifier.fillMaxWidth()
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ){
                Text(
                    text = "Packages: ${warehouse.getCargoQueue().size}",
                    color = ByteBloomTextPrimary,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = "Vehicles: ${warehouse.getStationedVehicles().size}",
                    color = ByteBloomTextPrimary,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium
                )
            }
            if (warehouse.getCargoQueue().isNotEmpty()) {
                val topPackage = warehouse.getCargoQueue().first()

                PackagePriorityBadge(
                    packageItem = topPackage,
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = ByteBloomJetBlack.copy(alpha = 0.4f),
                            shape = RoundedCornerShape(6.dp)
                        )
                        .padding(vertical = 10.dp, horizontal = 12.dp)
                ) {
                    Text(
                        text = "No Pending Cargo",
                        color = ByteBloomTextDisabled,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal
                    )
                }
            }
        }
    }

@Preview
@Composable
fun WarehouseSummaryCardPreview() {
    val activeWarehouse = Warehouse(
        id = "WH-001",
        name = "Hub-001",
        regionalZone = RegionalZone.NORTH,
        latitude = 37.91,
        longitude = -88.46
    ).apply {
        addPackage(Package("PKG-000009", 460.06, this, this, URGENT))
        addPackage(Package("PKG-000011", 283.33, this, this, STANDARD))
        addVehicle(Vehicle("VH-101", this, 1500.0, 2.5))
    }

    val emptyWarehouse = Warehouse(
        id = "WH-028",
        name = "Hub-028",
        regionalZone = RegionalZone.SOUTH,
        latitude = 31.50,
        longitude = 34.46
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = ByteBloomOnPrimary)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Warehouse Summary Cards",
                color = ByteBloomTextPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            WarehouseSummaryCard(
                warehouse = activeWarehouse,
                modifier = Modifier.fillMaxWidth()
            )

            WarehouseSummaryCard(
                warehouse = emptyWarehouse,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
