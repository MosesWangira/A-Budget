package ke.altruism.a_budget.ui

import abudget.composeapp.generated.resources.Res
import abudget.composeapp.generated.resources.balance_ic
import abudget.composeapp.generated.resources.cash_ic
import abudget.composeapp.generated.resources.contributed_ic
import abudget.composeapp.generated.resources.emergency_ic
import abudget.composeapp.generated.resources.income
import abudget.composeapp.generated.resources.invest_profile_ic
import abudget.composeapp.generated.resources.target_ic
import abudget.composeapp.generated.resources.wallet_ic
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Money
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview


@Composable
fun Home(
    username: String
) {
    Column(
        horizontalAlignment = Alignment.Start
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            SmallRoundIcon(
                icon = painterResource(Res.drawable.cash_ic),
                contentDescription = "person",
                onClick = {}
            )

            Column(
                modifier = Modifier.padding(horizontal = 10.dp)
            ) {
                Text("Hi $username", style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Light )
                Text("Monthly Budget", style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium)
            }

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "Transactions",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Light,
                modifier = Modifier
                    .background(
                        color = Color(0xFFF2F2F2),
                        shape = RoundedCornerShape(30)
                    )
                    .padding(horizontal = 12.dp, vertical = 6.dp),
            )
        }

        TipHeader()

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(horizontal = 10.dp, vertical = 10.dp)
                .height(IntrinsicSize.Min)
        ) {

            Column(
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    "Planned Expenses",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Light
                )

                Text(
                    text = buildAnnotatedString {
                        append("KES 70,000")
                        withStyle(
                            style = SpanStyle(
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Normal
                            )
                        ) {
                            append(".00")
                        }
                    },
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Ksh 12,000 left to budget",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Light,
                    modifier = Modifier
                        .background(
                            color = Color(0xFFF2F2F2),
                            shape = RoundedCornerShape(50)
                        )
                        .padding(horizontal = 10.dp, vertical = 3.dp)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .weight(0.5f)
                    .padding(horizontal = 8.dp),
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        progress = { 0.8f },
                        modifier = Modifier.size(82.dp),
                        strokeWidth = 8.dp,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Text(
                        text = "80%",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }



        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)
                .horizontalScroll(rememberScrollState())
        ) {
            VerticalRoundedIcon(
                icon = Icons.Filled.Add,
                contentDescription = "Add",
                onClick = { /* action */ }
            )

            VerticalTextCard(
                title = "House",
                subtitle = "KES 15,400",
                info = "88%"
            )

            VerticalTextCard(
                title = "Food",
                subtitle = "KES 12,400",
                info = "10%"
            )

            VerticalTextCard(
                title = "Entertainment",
                subtitle = "KES 7,400",
                info = "2%"
            )
        }


        Text("My Finance Summary", style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Light, modifier = Modifier.padding(horizontal = 10.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth().padding(vertical = 5.dp, horizontal = 10.dp),
        ) {
            VerticalIncomeCard(
                title = "Income",
                amount = "KES 40,000",
                modifier = Modifier.weight(1f),
                summaryImage = painterResource(Res.drawable.wallet_ic),
                backgroundColor = Color(0xFFC8E6C9)
            )

            VerticalIncomeCard(
                title = "Emergency ",
                amount = "KES 40,000",
                modifier = Modifier.weight(1f),
                summaryImage = painterResource(Res.drawable.emergency_ic),
                backgroundColor = Color(0xFFF5C6CB)
            )

            VerticalIncomeCard(
                title = "Investment",
                amount = "KES 10,000",
                modifier = Modifier.weight(1f),
                summaryImage = painterResource(Res.drawable.invest_profile_ic),
                backgroundColor = Color(0xFFBBDEFB)
            )
        }

        Text("My Goals Summary", style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Light, modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp))
        GoalsSummary()

        Text("Recent Transactions", style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Light, modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp) )

        Transactions(
            title = "Spotify",
            amount = "KES 1,500",
            icon = Icons.Filled.Money,
            date = "10:00 am March 11th 2023"
        )

        Transactions(
            title = "Mini Shopping",
            amount = "KES 700",
            icon = Icons.Filled.Money,
            date = "10:00 am March 11th 2023"
        )

        Transactions(
            title = "Entertainment",
            amount = "KES 3,000",
            icon = Icons.Filled.Money,
            date = "10:00 am March 11th 2023"
        )
    }
}

@Composable
fun VerticalRoundedIcon(
    icon: ImageVector,
    contentDescription: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    width: Dp = 50.dp,
    height: Dp = 110.dp,
    cornerRadius: Dp = 16.dp
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
            .size(width = width, height = height)
            .clip(RoundedCornerShape(cornerRadius)),
        colors = IconButtonDefaults.iconButtonColors(
            containerColor = Color(0xFFF2F2F2),
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
        )
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription
        )
    }
}

@Composable
fun VerticalTextCard(
    title: String,
    subtitle: String,
    info: String
) {
    Surface(
        modifier = Modifier
            .padding(start = 5.dp)
            .width(110.dp)
            .height(110.dp)
            .wrapContentHeight(),
        shape = RoundedCornerShape(16.dp),
        tonalElevation = 6.dp,
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp).height(100.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(title, style = MaterialTheme.typography.bodyMedium)
            Text(
                text = buildAnnotatedString {
                    append(subtitle)
                    withStyle(
                        style = SpanStyle(
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Light
                        )
                    ) {
                        append(".00")
                    }
                },
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Normal
            )
            Text(
                text = info,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Light,
                modifier = Modifier
                    .background(
                        color = Color(0xFFF2F2F2),
                        shape = RoundedCornerShape(50)
                    )
                    .padding(horizontal = 10.dp, vertical = 3.dp),
            )
        }
    }
}

@Composable
fun VerticalIncomeCard(
    title: String,
    amount: String,
    modifier: Modifier = Modifier,
    summaryImage: Painter = painterResource(Res.drawable.income),
    backgroundColor: Color = Color(0xFFE8F5E9),
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(2.dp),
        shape = RoundedCornerShape(20),
        tonalElevation = 6.dp,
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .background(backgroundColor)
                .padding(12.dp)
                .wrapContentSize(),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                IconButton(
                    onClick = {},
                    modifier = Modifier
                        .padding(horizontal = 10.dp, vertical = 10.dp)
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFF2F2F2)),
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = Color.Transparent,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                ) {
                    Icon(
                        painter = summaryImage,
                        contentDescription = null
                    )
                }

                Icon(
                    imageVector = Icons.Default.MoreHoriz,
                    contentDescription = ""
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Medium
            )

            Text(
                text = buildAnnotatedString {
                    append(amount)
                    withStyle(
                        SpanStyle(
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Normal
                        )
                    ) {
                        append(".00")
                    }
                },
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Light
            )
        }
    }
}


@Composable
fun Transactions(
    title: String,
    amount: String = "KES 150",
    icon: ImageVector,
    date: String = "10:00 am March 11th 2023",
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        SmallRoundIcon(
            icon = painterResource(Res.drawable.cash_ic),
            contentDescription = "remove",
            onClick = {}
        )

        Column(
            modifier = Modifier.padding(horizontal = 10.dp)
        ) {
            Text(title, style = MaterialTheme.typography.bodyMedium)
            Text(date, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Light)
        }

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = buildAnnotatedString {
                append(amount)
                withStyle(
                    style = SpanStyle(
                        fontSize = 8.sp,
                        fontWeight = FontWeight.Light
                    )
                ) {
                    append(".00")
                }
            },
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Normal
        )
    }
}

@Composable
fun SmallRoundIcon(
    icon: Painter,
    contentDescription: String?,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = Color(0xFFF2F2F2),
        tonalElevation = 0.dp,
        modifier = Modifier.size(40.dp)
    ) {
        Icon(
            painter = icon,
            contentDescription = contentDescription,
            modifier = Modifier
                .padding(10.dp)
                .size(14.dp),
            tint = MaterialTheme.colorScheme.onSecondaryContainer
        )
    }
}

@Composable
fun TipHeader() {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(horizontal = 10.dp, vertical = 10.dp),
        shape = RoundedCornerShape(50),
        tonalElevation = 6.dp,
        color = MaterialTheme.colorScheme.surface
    ) {
        Row(
            modifier = Modifier.padding(4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Default.Lightbulb,
                contentDescription = "Tip",
                tint = Color(0xFFFFC107),
                modifier = Modifier.size(20.dp)
            )

            Spacer(modifier = Modifier.width(4.dp))

            Text(
                text=": Save 3-6 months for emergencies",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Light
            )
        }
    }
}

@Composable
fun GoalsSummary() {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(horizontal = 10.dp, vertical = 5.dp),
        shape = RoundedCornerShape(15),
        tonalElevation = 6.dp,
        color = MaterialTheme.colorScheme.surface
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
                .height(IntrinsicSize.Min),
        ) {
            Column(
                modifier = Modifier
                    .padding(8.dp)
                    .weight(2f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.Center,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ){
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            painter = painterResource(Res.drawable.target_ic),
                            contentDescription = "",
                            modifier = Modifier
                                .padding(start = 3.dp, end = 5.dp)
                                .size(14.dp),
                            tint = MaterialTheme.colorScheme.onSecondaryContainer
                        )

                        Text(
                            text = "Target Amount:",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Light
                        )
                    }

                    Text(
                        text = "KES 80,000",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Light
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ){
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            painter = painterResource(Res.drawable.contributed_ic),
                            contentDescription = "",
                            modifier = Modifier
                                .padding(start = 3.dp, end = 5.dp)
                                .size(14.dp),
                            tint = MaterialTheme.colorScheme.onSecondaryContainer
                        )

                        Text(
                            text = "Contributed Amount:",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Light
                        )
                    }

                    Text(
                        text = "KES 10,000",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Light
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ){
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            painter = painterResource(Res.drawable.balance_ic),
                            contentDescription = "",
                            modifier = Modifier
                                .padding(start = 3.dp, end = 5.dp)
                                .size(14.dp),
                            tint = MaterialTheme.colorScheme.onSecondaryContainer
                        )

                        Text(
                            text = "Remaining Amount:",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Light
                        )
                    }

                    Text(
                        text = "KES 70,000",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Light
                    )
                }
            }

            Column(
                modifier = Modifier.weight(1f)
                    .padding(horizontal = 8.dp).fillMaxHeight(),
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        progress = { 0.7f },
                        modifier = Modifier.size(48.dp),
                        strokeWidth = 4.dp,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Text(
                        text = "70%",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Light
                    )
                }
            }
        }
    }
}


@Composable
@Preview
fun HomePreview() {
    Home("Altruism")
}