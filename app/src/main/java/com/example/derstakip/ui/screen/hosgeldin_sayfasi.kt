package com.example.derstakip.ui.screen.hosgeldin_sayfasi  // Dosya konumu

import androidx.compose.foundation.layout.*  // Column, Spaces, padding gibi işlere
import androidx.compose.material3.*  // Button , Text, Surface gibi şeylere
import androidx.compose.runtime.Composable  // Fonksiyonları composable olarak işaretler
import androidx.compose.ui.Alignment  // Ortala sola yasla
import androidx.compose.ui.Modifier  // padding, fillMaxWidth gibi özelliklere
import androidx.compose.ui.text.font.FontWeight  // Kalın yazılmasını sağlar
import androidx.compose.ui.text.style.TextAlign  // Metni ortalamak için kullanılır
import androidx.compose.ui.unit.dp  // Boyutlandırma için kullanılır
import androidx.compose.ui.unit.sp  // yazı botuyu

@OptIn(ExperimentalMaterial3Api::class) // Material3 deneysel özelliklerini kullanabilmek için
@Composable  // Fonksiyonu composable olarak işaretler
fun HosgeldinSayfasi(onStartClick: () -> Unit) {  // onStarClik = Başlama Butonu , basınca ne olacak
    Surface(modifier = Modifier.fillMaxSize()) { // Ekranın tamamını kaplar
        Column( // dikey düzen yapar
            modifier = Modifier.fillMaxSize().padding(32.dp),  // tüm ekranı kaplayıp 32dplik boşluk bırakır
            verticalArrangement = Arrangement.Center,  // Dİkeyde ortala
            horizontalAlignment = Alignment.CenterHorizontally  // Yatayda ortala
        ) {
            Text( // Büyük başlığın kod başlangıcı
                "Hoşgeldiniz",
                fontSize = 48.sp,  // yazı boyutu
                fontWeight = FontWeight.Bold,  // kalın
                textAlign = TextAlign.Center,  // ortala
                color = MaterialTheme.colorScheme.primary, // Tema rengi
                modifier = Modifier.padding(bottom = 48.dp)  // alttan boşluk
            )
            Button(  // buton özellikleri
                onClick = onStartClick,  // tıklanınca onStarClick çalışacak
                modifier = Modifier.fillMaxWidth().height(60.dp)  // genişlik tam, yükseklik 60dp
            ) {
                Text("BAŞLA", fontSize = 20.sp) // butondaki yazı
            }
        }
    }
}