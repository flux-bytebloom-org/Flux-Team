package edu.logiroute.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.Modifier
import org.byte_bloom.flux.domain.model.Warehouse
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import edu.logiroute.ui.theme.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Text
import androidx.compose.ui.draw.clip
import org.byte_bloom.flux.domain.model.RegionalZone

@Composable
fun WarehouseIdentityBadge(
    warehouse: Warehouse,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth()
            .clip(shape = RoundedCornerShape(size = 8.dp))
            .clickable { onClick?.invoke() }
            .background(color = ByteBloomCharcoalBlue)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = warehouse.name,
                color = ByteBloomTextPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = warehouse.id,
                color = ByteBloomTextSecondary,
                fontSize = 16.sp,
                fontFamily = FontFamily.Monospace,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        warehouse.regionalZone?.let { zone ->
            val zoneUpper = zone.name.uppercase()

            val tagBgColor = when (zoneUpper) {
                "NORTH", "WEST" -> ByteBloomSapphireSky
                "CENTRAL", "SOUTH", "EAST" -> ByteBloomCyberSprout
                else -> ByteBloomSapphireSky
            }

            val tagTextColor = when (zoneUpper) {
                "NORTH", "WEST" -> ByteBloomTextPrimary
                "CENTRAL", "SOUTH", "EAST" -> ByteBloomInkBlack
                else -> ByteBloomTextPrimary
            }
            Box(
                modifier = Modifier
                    .background(
                        color = tagBgColor,
                        shape = RoundedCornerShape(4.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = zoneUpper,
                    color = tagTextColor,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }
        }
    }
}

@Preview
@Composable
fun WarehouseIdentityBadgePreview() {
    val warehouseNorth = Warehouse(
        id = "WH-010",
        name = "Hub-001",
        regionalZone = RegionalZone.NORTH,
        latitude = 37.91,
        longitude = -88.46
    )

    val warehouseSouth = Warehouse(
        id = "WH-023",
        name = "Hub-023",
        regionalZone = RegionalZone.SOUTH,
        latitude = 34.05,
        longitude = -118.24
    )

    val warehouseEmptyZone = Warehouse(
        id = "WH-028",
        name = "Hub-028",
        regionalZone = RegionalZone.CENTRAL,
        latitude = 40.71,
        longitude = -74.00
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = ByteBloomOnPrimary)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Facility Network Nodes",
                color = ByteBloomTextPrimary,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            WarehouseIdentityBadge(warehouse = warehouseNorth)
            WarehouseIdentityBadge(warehouse = warehouseSouth)
            WarehouseIdentityBadge(warehouse = warehouseEmptyZone)
        }
    }
}


