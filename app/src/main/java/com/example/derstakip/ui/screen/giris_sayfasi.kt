package com.example.derstakip.ui.screen.giris_sayfasi  // dosya konumu

import androidx.compose.foundation.layout.*  // düzeni
import androidx.compose.material.icons.Icons  // ikonları
import androidx.compose.material.icons.automirrored.filled.ArrowBack  // geri oku
import androidx.compose.material3.* // buton , textfield , scaffold
import androidx.compose.runtime.* // değişkenler , durum yönetimi
import androidx.compose.ui.Alignment // ortala
import androidx.compose.ui.Modifier  // padding ,fillMaxWidth gibi
import androidx.compose.ui.text.input.PasswordVisualTransformation // şifre gizlemek için
import androidx.compose.ui.unit.dp  // dp biriminde boşluklar
import androidx.compose.ui.unit.sp //
import com.google.firebase.auth.FirebaseAuth  // firebase autentikasiyon
import androidx.compose.material3.Scaffold



@OptIn(ExperimentalMaterial3Api::class)  // Material3
@Composable
fun GirisSayfasi(
    onLoginSuccess: () -> Unit, // giriş yap butonuna basıldığında çalışacak fonksiyon
    onBackClick: () -> Unit, // geri tuşuna basıldığında çalışacak fonksiyon)
    auth: FirebaseAuth // firebase autentikasiyon nesnesi
) {
    var email by remember { mutableStateOf("") }  // e-posta
    var password by remember { mutableStateOf("") } // şifre

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Giriş Yap") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Geri")
                    }
                }
            )
        }
    ) { padding ->  //içeriğe boşluk bırakır
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp), // tüm kenarları doldur , boşluk bırak
            verticalArrangement = Arrangement.spacedBy(16.dp), // elemanlar arası 16 boşluk bırak
            horizontalAlignment = Alignment.CenterHorizontally // ortala
        ) {
            OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("E-posta") }, modifier = Modifier.fillMaxWidth())
            //e-posta alanı
            OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Şifre") }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth())
            //şifre alanı

            Spacer(modifier = Modifier.height(32.dp))
            //boşluk bırak

            Button(
                    onClick = {
                        // Firebase'e giriş isteği gönder
                        auth.signInWithEmailAndPassword(email, password)
                            .addOnCompleteListener { task ->
                                if (task.isSuccessful) {
                                    // Giriş başarılı → Ana ekrana git
                                    onLoginSuccess()
                                } else {
                                    // Hata varsa (yanlış şifre, kullanıcı yok vs.)
                                    println("Giriş hatası: ${task.exception?.message}")
                                }
                            }
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    enabled = email.isNotBlank() && password.length >= 6
                ) {
                    Text("GİRİŞ YAP", fontSize = 18.sp)
                }
            }
              // Hesabın yok mu? Kayıt ol
            TextButton(onClick = onBackClick) {  // geri tuşuna basıldığında çalışacak fonksiyon
                Text("Hesabın yok mu? Kayıt ol") // buton metni
            }
        }
    }
