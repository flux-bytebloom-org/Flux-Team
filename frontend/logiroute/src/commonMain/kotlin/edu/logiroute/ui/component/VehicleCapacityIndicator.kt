package edu.logiroute.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material3.Text
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.logiroute.ui.theme.*
import kotlin.math.roundToInt

@Composable
fun VehicleCapacityIndicator(
    currentLoadKg: Double,
    maxCapacityKg: Double,
    modifier: Modifier = Modifier
) {
    val ratio = if (maxCapacityKg > 0) currentLoadKg / maxCapacityKg else 0.0
    val fillRatio = ratio.toFloat().coerceIn(0.0f, 1.0f)
    val percentageText = "${(ratio * 100).roundToInt()}%"

    val progressColor = when {
        ratio < 0.70 -> ByteBloomLightGreen
        ratio <= 0.90 -> ByteBloomWarningAmber
        else -> ByteBloomErrorRed
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        SpaceBetweenRow {
            Text(
                text = "Cargo Load Capacity",
                color = ByteBloomTextSecondary,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = percentageText,
                color = ByteBloomTextSecondary,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .drawBehind {
                    val cornerRadius = CornerRadius(size.height / 2, size.height / 2)

                    drawRoundRect(
                        color = ByteBloomJetBlack,
                        size = size,
                        cornerRadius = cornerRadius
                    )

                    if (fillRatio > 0f) {
                        drawRoundRect(
                            color = progressColor,
                            size = Size(
                                width = size.width * fillRatio,
                                height = size.height
                            ),
                            cornerRadius = cornerRadius
                        )
                    }
                }
        )
    }
}


@Preview(showBackground = true)
@Composable
fun VehicleCapacityIndicatorPreview() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(ByteBloomCharcoalBlue)
            .padding(16.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            VehicleCapacityIndicator(
                currentLoadKg = 4500.0,
                maxCapacityKg = 10000.0
            )

            VehicleCapacityIndicator(
                currentLoadKg = 8200.0,
                maxCapacityKg = 10000.0
            )

            VehicleCapacityIndicator(
                currentLoadKg = 10500.0,
                maxCapacityKg = 10000.0
            )
        }
    }
}