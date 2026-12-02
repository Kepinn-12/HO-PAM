package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.vibrate

// Hands-on 1: expect/actual Lanjutan — Getar Perangkat
// `vibrate()` sudah diimplementasikan lewat expect/actual (lihat Platform.kt
// dan actual-nya di androidMain/iosMain/desktopMain) — tugasmu di sini hanya
// memanggilnya dari tombol di bawah.

@Composable
fun Handson1Screen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Getar Perangkat (expect/actual)")

        Spacer(modifier = Modifier.height(8.dp))
        Text("Platform yang benar-benar bergetar adalah Android dan Ios sedangkan" +
                " Desktop ini mencetak log ke console tanpa getar ")
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = {
            vibrate()
        }) {
            Text("Getar!")
        }
    }
}
