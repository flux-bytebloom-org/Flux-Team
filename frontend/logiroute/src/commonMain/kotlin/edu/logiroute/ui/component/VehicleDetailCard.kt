package edu.logiroute.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.logiroute.ui.theme.*
import org.byte_bloom.flux.domain.model.RegionalZone
import org.byte_bloom.flux.domain.model.Vehicle
import org.byte_bloom.flux.domain.model.Warehouse

@Composable
fun VehicleDetailCard(
    vehicle: Vehicle,
    currentLoadKg: Double = 0.0,
    modifier: Modifier = Modifier

) {
    LogiRouteCard(
        modifier = modifier
    ) {
        SpaceBetweenRow{
            Text(
                text = vehicle.id,
                color = ByteBloomTextPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Box(
                modifier = Modifier
                    .border(
                        width = 1.dp,
                        color = ByteBloomCyberSprout,
                        shape = RoundedCornerShape(4.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = vehicle.currentHub.name,
                    color = ByteBloomCyberSprout,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
        SpaceBetweenRow{
            val costAnnotatedString = buildAnnotatedString {
                withStyle(
                    style = SpanStyle(
                        color = ByteBloomLightGreen,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                ) {
                    append("${vehicle.costPerKm}")
                }
                withStyle(
                    style = SpanStyle(
                        color = ByteBloomTextSecondary,
                        fontWeight = FontWeight.Normal,
                        fontSize = 14.sp
                    )
                ) {
                    append("/km")
                }
            }

            Text(text = costAnnotatedString)

            val capacityAnnotatedString = buildAnnotatedString {
                withStyle(
                    style = SpanStyle(
                        color = ByteBloomTextPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                ) {
                    append("${vehicle.maxCapacityKg.toInt()}")
                }
                withStyle(
                    style = SpanStyle(
                        color = ByteBloomTextSecondary,
                        fontWeight = FontWeight.Normal,
                        fontSize = 14.sp
                    )
                ) {
                    append(" kg ")
                }
            }

            Text(text = capacityAnnotatedString)
        }

        VehicleCapacityIndicator(
            currentLoadKg = currentLoadKg,
            maxCapacityKg = vehicle.maxCapacityKg
        )
    }

}


@Preview(showBackground = true)
@Composable
fun VehicleDetailCardPreview() {
    val sampleHub = Warehouse(
        id = "WH-101",
        name = "Hub-101",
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

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ByteBloomJetBlack)
            .padding(16.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            VehicleDetailCard(
                vehicle = sampleVehicle,
                currentLoadKg = 2500.0
            )

            VehicleDetailCard(
                vehicle = sampleVehicle,
                currentLoadKg = 8200.0
            )

            VehicleDetailCard(
                vehicle = sampleVehicle,
                currentLoadKg = 10500.0
            )
        }
    }
}