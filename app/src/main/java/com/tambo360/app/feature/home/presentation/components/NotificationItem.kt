package com.tambo360.app.feature.home.presentation.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tambo360.app.R

sealed class NotificationType(
    val label: String,
    val containerColor: Color,
    val borderColor: Color,
    val iconBackgroundColor: Color,
    val iconTint: Color,
    @DrawableRes val iconRes: Int
) {
    data object Informative : NotificationType(
        label = "Informativa",
        containerColor = Color(0xFFFFFFFF),
        borderColor = Color(0xFF527602).copy(alpha = 0.5f),
        iconBackgroundColor = Color(0xFF527602),
        iconTint = Color(0xFFFFFFFF),
        iconRes = R.drawable.ic_trendingup
    )

    data object Urgent : NotificationType(
        label = "Urgente",
        containerColor = Color(0xFFFFF0CC),
        borderColor = Color(0xFFDDA734),
        iconBackgroundColor = Color(0xFFDDA734),
        iconTint = Color(0xFF0F1216),
        iconRes = R.drawable.ic_clock
    )
}

@Composable
fun NotificationItem(
    type: NotificationType,
    time: String,
    title: String,
    description: String,
    isNew: Boolean,
    onMarkAsReadClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(type.borderColor)
            .padding(start = 4.dp, top = 1.dp, end = 1.dp, bottom = 1.dp)
    ) {
        Row(
            verticalAlignment = Alignment.Top,
            modifier = Modifier
                .fillMaxWidth()
                .clip(
                    RoundedCornerShape(
                        topStart = 13.dp,
                        bottomStart = 13.dp,
                        topEnd = 15.dp,
                        bottomEnd = 15.dp
                    )
                )
                .background(type.containerColor)
                .padding(14.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(type.iconBackgroundColor)
            ) {
                Icon(
                    painter = painterResource(type.iconRes),
                    contentDescription = type.label,
                    tint = type.iconTint,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = type.label,
                        fontSize = 14.sp,
                        lineHeight = 20.sp,
                        fontWeight = FontWeight.W600,
                        color = Color(0xFF0F1216)
                    )

                    Text(
                        text = " · $time",
                        fontSize = 14.sp,
                        lineHeight = 20.sp,
                        fontWeight = FontWeight.W400,
                        color = Color(0xFF565B63)
                    )

                    if (isNew) {
                        Spacer(modifier = Modifier.width(10.dp))

                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFDC2626))
                        )

                        Spacer(modifier = Modifier.width(4.dp))

                        Text(
                            text = "Nueva",
                            fontSize = 14.sp,
                            lineHeight = 20.sp,
                            fontWeight = FontWeight.W600,
                            color = Color(0xFF0F1216)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = title,
                    fontSize = 16.sp,
                    lineHeight = 24.sp,
                    fontWeight = FontWeight.W700,
                    color = Color(0xFF0F1216)
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = description,
                    fontSize = 16.sp,
                    lineHeight = 24.sp,
                    fontWeight = FontWeight.W400,
                    color = Color(0xFF565B63)
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            IconButton(
                onClick = onMarkAsReadClick,
                modifier = Modifier
                    .padding(top = 6.dp)
                    .size(28.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_check),
                    contentDescription = "Marcar como leída",
                    tint = Color(0xFF0F1216),
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}
