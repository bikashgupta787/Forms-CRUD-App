package com.example.formsapp.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.formsapp.Data.UserEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserDetailsBottomSheet(
    user: UserEntity,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Text(
                text = "User Details",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            UserDetailRow(
                label = "ID",
                value = user.id.toString().padStart(3, '0')
            )

            UserDetailRow(
                label = "Name",
                value = user.name
            )

            UserDetailRow(
                label = "DOB",
                value = user.dob
            )

            UserDetailRow(
                label = "Gender",
                value = user.gender
            )

            UserDetailRow(
                label = "Contact",
                value = user.contact
            )

            UserDetailRow(
                label = "Address",
                value = user.address
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun UserDetailRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ){
        Text(
            text = "$label: ",
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(0.35f)
        )

        Text(
            text = value,
            modifier = Modifier.weight(0.65f)
        )

    }
}