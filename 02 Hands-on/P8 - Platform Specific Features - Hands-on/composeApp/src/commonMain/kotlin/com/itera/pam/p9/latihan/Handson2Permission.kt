package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.hasCameraPermission

// Hands-on 2: Permission Check (Platform-Aware)
// `hasCameraPermission()` sudah diimplementasikan lewat expect/actual: cek
// ASLI di Android (ContextCompat.checkSelfPermission), stub `true` di
// iOS/Desktop karena model permission-nya berbeda dan di luar cakupan
// hands-on ini.

@Composable
fun Handson2Screen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Permission Check")
        Spacer(modifier = Modifier.height(8.dp))
        // TODO 2 & 3
        Text("Status izin kamera:  ${if (isGranted) "Diizinkan (true)" else "Belum Diizinkan (false)"}")

        if (isGranted) {
            Text("Kamera dapat digunakan!")
        } else {
            Text("Akses kamera belum diberikan. Silakan berikan izin kamera.")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = { isGranted = hasCameraPermission() }) {
            Text("Simulasikan Minta Izin")
        }
    }
}
