package edu.logiroute.ui.component

import androidx.compose.runtime.Composable
import org.byte_bloom.flux.domain.model.Route
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material3.Text
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.logiroute.ui.theme.*
import org.byte_bloom.flux.domain.model.RegionalZone
import org.byte_bloom.flux.domain.model.Warehouse

@Composable
fun RouteDetailCard(
    route: Route,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val delayColor = if (route.typicalDelayMin > 60) {
        ByteBloomWarningAmber
    } else {
        ByteBloomTextSecondary
    }
    LogiRouteCard(
        modifier = modifier,
        onClick = onClick
    ) {
        SpaceBetweenRow {
            Text(
                text = route.originHub.name,
                color = ByteBloomTextPrimary,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )
            Text(text = "➔", color = ByteBloomTextSecondary, fontSize = 16.sp)
            Text(
                text = route.destinationHub.name,
                color = ByteBloomTextPrimary,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )
        }

        SpaceBetweenRow {
            val distanceText = buildAnnotatedString {
                withStyle(
                    style =
                        SpanStyle(color = ByteBloomTextPrimary, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                )
                {
                    append("${route.distanceKm.toInt()}")
                }
                withStyle(
                    style =
                        SpanStyle(color = ByteBloomTextSecondary, fontWeight = FontWeight.Normal, fontSize = 13.sp)
                ) {
                    append(" km")
                }
            }
            Text(text = distanceText)

            val delayText = buildAnnotatedString {
                withStyle(
                    style =
                        SpanStyle(color = delayColor, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                ) {
                    append("${route.typicalDelayMin}")
                }
                withStyle(
                    style =
                        SpanStyle(color = delayColor, fontWeight = FontWeight.Normal, fontSize = 13.sp)
                ) {
                    append(" min delay")
                }
            }
            Text(text = delayText)
        }
    }
}

@Preview
@Composable
fun RouteDetailCardPreview() {
    val originHub = Warehouse(
        id = "WH-001",
        name = "Hub-001",
        regionalZone = RegionalZone.NORTH,
        latitude = 32.0,
        longitude = 35.0
    )
    val destinationHub = Warehouse(
        id = "WH-002",
        name = "Hub-002",
        regionalZone = RegionalZone.SOUTH,
        latitude = 31.0,
        longitude = 34.0
    )

    val normalRoute = Route(
        id = "RT-00001",
        originHub = originHub,
        destinationHub = destinationHub,
        distanceKm = 120.0,
        typicalDelayMin = 25.0
    )

    val delayedRoute = Route(
        id = "RT-00002",
        originHub = originHub,
        destinationHub = destinationHub,
        distanceKm = 340.0,
        typicalDelayMin = 75.0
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
            RouteDetailCard(route = normalRoute)
            RouteDetailCard(route = delayedRoute)
        }
    }
}