package com.techarena.hub.ui.composable.screen.order

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Badge
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.techarena.hub.R
import com.techarena.hub.data.entity.TCHAROrderEntity
import com.techarena.hub.ui.composable.shared.DataBasedContainer
import com.techarena.hub.ui.composable.shared.DataEmptyContent
import com.techarena.hub.ui.state.TCHARDataUiState
import com.techarena.hub.ui.theme.GoldAccent
import com.techarena.hub.ui.viewmodel.TCHAROrderViewModel
import org.koin.androidx.compose.koinViewModel
import java.time.format.DateTimeFormatter

@Composable
fun OrdersScreen(
    modifier: Modifier = Modifier,
    viewModel: TCHAROrderViewModel = koinViewModel(),
) {
    val ordersState by viewModel.ordersState.collectAsState()

    OrdersContent(
        ordersState = ordersState,
        modifier = modifier,
    )
}

@Composable
private fun OrdersContent(
    ordersState: TCHARDataUiState<List<TCHAROrderEntity>>,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
    ) {
        DataBasedContainer(
            dataState = ordersState,
            dataPopulated = {
                val orders = (ordersState as TCHARDataUiState.Populated).data
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp).padding(top = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(orders, key = { it.orderNumber }) { order ->
                        OrderCard(order = order)
                    }
                    item { Spacer(modifier = Modifier.height(8.dp)) }
                }
            },
            dataEmpty = {
                DataEmptyContent(
                    primaryText = stringResource(R.string.orders_state_empty_primary_text),
                    modifier = Modifier.fillMaxSize(),
                )
            },
        )
    }
}

@Composable
private fun OrderCard(order: TCHAROrderEntity) {
    val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm")
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E)),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(text = "Order #TGS-${order.orderNumber}", style = MaterialTheme.typography.titleMedium, color = GoldAccent, fontWeight = FontWeight.Bold)
                Badge(containerColor = Color(0xFF1E3A1E), contentColor = Color(0xFF4CAF50)) {
                    Text(text = "Processing", modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.SemiBold)
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Customer: ${order.customerFirstName} ${order.customerLastName}", style = MaterialTheme.typography.bodyMedium, color = Color(0xFFB0B0B0))
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Date: ${order.timestamp.format(formatter)}", style = MaterialTheme.typography.bodySmall, color = Color(0xFF808080))
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Items: ${order.description}", style = MaterialTheme.typography.bodySmall, color = Color(0xFFB0B0B0), maxLines = 3)
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Text(text = "Total: £${"%.2f".format(order.price)}", style = MaterialTheme.typography.titleMedium, color = GoldAccent, fontWeight = FontWeight.Bold)
            }
        }
    }
}
