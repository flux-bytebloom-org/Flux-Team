package edu.logiroute.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import org.byte_bloom.flux.domain.model.Package
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import org.byte_bloom.flux.domain.model.Priority.*
import edu.logiroute.ui.theme.*
import org.byte_bloom.flux.domain.model.RegionalZone
import org.byte_bloom.flux.domain.model.Warehouse

@Composable
fun PackagePriorityBadge(
    packageItem: Package,
    modifier: Modifier = Modifier
) {
    val backgroundColor = when (packageItem.priority) {
        URGENT -> ByteBloomErrorRed
        STANDARD -> ByteBloomLightGreen
        LOW -> ByteBloomCharcoalBlue
    }
    val textColor = when (packageItem.priority) {
        URGENT, STANDARD -> ByteBloomInkBlack
        LOW -> ByteBloomTextSecondary
    }
        Row(
            modifier = modifier.clip(RoundedCornerShape(6.dp))
                .background(backgroundColor).padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${packageItem.id}   ${packageItem.priority.name.uppercase()}",
                color = textColor,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.weight(1f))
            packageItem.weight?.let { weight ->
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "  ${weight} kg",
                    color = ByteBloomTextSecondary,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }

@Preview
@Composable
fun PackagePriorityBadgePreview() {
    val sampleWarehouse = Warehouse(
        id = "WH-001",
        name = "Hub-001",
        regionalZone = RegionalZone.CENTRAL,
        latitude = 37.91,
        longitude = -88.46
    )
    val urgentPackage = Package("PKG-000009", 460.06, sampleWarehouse, sampleWarehouse, URGENT)
    val standardPackage = Package("PKG-000011", 283.33, sampleWarehouse, sampleWarehouse, STANDARD)
    val lowPackage = Package("PKG-000012", null, sampleWarehouse, sampleWarehouse, LOW)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = ByteBloomOnPrimary)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Package Priority Badges",
                color = ByteBloomTextPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            PackagePriorityBadge(packageItem = urgentPackage)
            PackagePriorityBadge(packageItem = standardPackage)
            PackagePriorityBadge(packageItem = lowPackage)
        }
    }
}

