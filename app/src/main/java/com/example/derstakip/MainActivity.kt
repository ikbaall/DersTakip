package com.example.derstakip

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.derstakip.ui.theme.DersTakipTheme
import com.example.derstakip.ui.screen.hosgeldin_sayfasi.HosgeldinSayfasi
import com.example.derstakip.ui.screen.kayit_ekrani.KayitEkrani
import com.example.derstakip.ui.screen.giris_sayfasi.GirisSayfasi
import com.example.derstakip.ui.screen.AnaEkran

import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

class MainActivity : ComponentActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Firebase başlat
        FirebaseApp.initializeApp(this)
        auth = Firebase.auth

        setContent {
            DersTakipTheme {
                // Kullanıcı giriş yaptı mı?
                val currentUser = auth.currentUser
                var currentScreen by remember {
                    mutableStateOf(if (currentUser != null) "anaekran" else "hosgeldin")
                }

                when (currentScreen) {
                    "hosgeldin" -> HosgeldinSayfasi(
                        onStartClick = { currentScreen = "kayit" }
                    )
                    "kayit" -> KayitEkrani(
                        onRegisterSuccess = { currentScreen = "hosgeldin" },
                        onLoginClick = { currentScreen = "giris" },
                        auth = auth,
                        onSuccess = { currentScreen = "anaekran" }
                    )
                    "giris" -> GirisSayfasi(
                        onLoginSuccess = { currentScreen = "anaekran" },
                        onBackClick = { currentScreen = "kayit" },
                        auth = auth
                    )
                    "anaekran" -> AnaEkran(
                        onLogout = {
                            auth.signOut()
                            currentScreen = "hosgeldin"
                        }
                    )
                }
            }
        }
    }
}