package com.mahallekazansin.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import kotlinx.coroutines.delay
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Forest = Color(0xFF173D35)
private val Green = Color(0xFF26734D)
private val Cream = Color(0xFFFFF4E2)
private val Gold = Color(0xFFE9B94F)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MahalleApp() }
    }
}

@Composable
fun MahalleApp() {
    var selected by remember { mutableStateOf(0) }
    var distance by remember { mutableFloatStateOf(3f) }
    var won by remember { mutableStateOf(false) }
    var adDone by remember { mutableStateOf(false) }
    var businessName by remember { mutableStateOf("") }
    var offer by remember { mutableStateOf("") }
    var normalPrice by remember { mutableStateOf("") }
    var campaignPrice by remember { mutableStateOf("") }
    var studentOnly by remember { mutableStateOf(false) }
    var published by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = Color(0xFFF7F7F2),
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(selected == 0, { selected = 0 }, icon = { Icon(Icons.Default.Home, null) }, label = { Text("Ana sayfa") })
                NavigationBarItem(selected == 1, { selected = 1 }, icon = { Icon(Icons.Default.Casino, null) }, label = { Text("Oyunlar") })
                NavigationBarItem(selected == 2, { selected = 2 }, icon = { Icon(Icons.Default.Storefront, null) }, label = { Text("Esnaf") })
                NavigationBarItem(selected == 3, { selected = 3 }, icon = { Icon(Icons.Default.CardGiftcard, null) }, label = { Text("Ödüller") })
            }
        }
    ) { padding ->
        when (selected) {
            0 -> HomeScreen(distance, { distance = it }, Modifier.padding(padding))
            1 -> GameScreen(won, { won = it }, adDone, { adDone = it }, Modifier.padding(padding))
            2 -> MerchantScreen(
                businessName, { businessName = it },
                offer, { offer = it },
                normalPrice, { normalPrice = it },
                campaignPrice, { campaignPrice = it },
                studentOnly, { studentOnly = it },
                published, { published = it },
                Modifier.padding(padding)
            )
            else -> RewardsScreen(won && adDone, Modifier.padding(padding))
        }
    }
}

@Composable
fun Header() {
    Column(
        Modifier.fillMaxWidth().background(Forest).padding(20.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.CardGiftcard, null, tint = Gold, modifier = Modifier.size(34.dp))
            Spacer(Modifier.width(10.dp))
            Column {
                Text("Mahalle Kazansın", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                Text("Oyna • Kazan • Mahallende harca", color = Color(0xFFD5E7DC), fontSize = 12.sp)
            }
        }
        Spacer(Modifier.height(18.dp))
        Text("Mahallene hoş geldin! 👋", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
        Text("Yakınındaki fırsatları keşfet.", color = Color(0xFFD5E7DC))
    }
}

@Composable
fun HomeScreen(distance: Float, onDistance: (Float) -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(modifier.fillMaxSize()) {
        item { Header() }
        item {
            Column(Modifier.padding(16.dp)) {
                Card(colors = CardDefaults.cardColors(containerColor = Forest), shape = RoundedCornerShape(18.dp)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("📍 Yakınımdaki fırsatlar", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("Kampanya arama mesafesi: ${distance.toInt()} km", color = Color.White)
                        Slider(value = distance, onValueChange = onDistance, valueRange = 1f..3f, steps = 1)
                        Text("Konum erişimi sonraki sürümde cihaz izniyle etkinleştirilecek.", color = Color(0xFFD5E7DC), fontSize = 11.sp)
                    }
                }
                Spacer(Modifier.height(18.dp))
                Text("🎁 Günün fırsatları", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Forest)
                Spacer(Modifier.height(8.dp))
                OfferCard("Mahalle Kahvecisi", "Kahve + tatlı menüsü", "100 TL", "80 TL", "350 m • Herkese açık")
                OfferCard("Öğrenci Dostu Döner", "Öğrenci menüsü", "60 TL", "40 TL", "800 m • Öğrenciye özel")
                OfferCard("Usta Berber", "Saç kesimi", "350 TL", "250 TL", "1,2 km • Herkese açık")
                Spacer(Modifier.height(12.dp))
                Text("🎮 Oyununu seç", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Forest)
                Text("Çarkıfelek ve hafıza oyunlarıyla kampanya hakkı kazan.", color = Color.DarkGray)
            }
        }
    }
}

@Composable
fun OfferCard(shop: String, name: String, old: String, price: String, detail: String) {
    Card(Modifier.fillMaxWidth().padding(vertical = 5.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(48.dp).background(Cream, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.LocalOffer, null, tint = Green, modifier = Modifier.size(26.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(shop, fontWeight = FontWeight.Bold, color = Forest)
                Text(name, fontSize = 13.sp)
                Text(detail, fontSize = 11.sp, color = Color.Gray)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(old, color = Color.Gray, fontSize = 12.sp)
                Text(price, color = Green, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            }
        }
    }
}

@Composable
fun GameScreen(won: Boolean, onWon: (Boolean) -> Unit, adDone: Boolean, onAdDone: (Boolean) -> Unit, modifier: Modifier = Modifier) {
    val symbols = remember { mutableStateListOf("☕", "🍔", "🎁", "⭐", "☕", "🍔", "🎁", "⭐").apply { shuffle() } }
    val matched = remember { mutableStateListOf<Int>() }
    var first by remember { mutableIntStateOf(-1) }
    var second by remember { mutableIntStateOf(-1) }
    var moves by remember { mutableIntStateOf(0) }

    LaunchedEffect(first, second) {
        if (first >= 0 && second >= 0) {
            delay(650)
            if (symbols[first] == symbols[second]) {
                if (first !in matched) matched.add(first)
                if (second !in matched) matched.add(second)
                if (matched.size == symbols.size) onWon(true)
            }
            first = -1
            second = -1
        }
    }

    Column(modifier.fillMaxSize().padding(16.dp)) {
        Text("🎮 Oyun alanı", fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = Forest)
        Text("Hafıza Ustası • Aynı sembolleri eşleştir, kampanya hakkı kazan.", color = Color.Gray, fontSize = 13.sp)
        Spacer(Modifier.height(12.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Forest), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.fillMaxWidth().padding(16.dp)) {
                Text("ÖDÜLÜNÜ KAZAN", color = Gold, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                Text("4 çifti bul, indirim kuponunu aç!", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text("Hamle: " + moves + "     Eşleşme: " + (matched.size / 2) + "/4", color = Gold, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(Modifier.height(14.dp))
        if (!won) {
            LazyVerticalGrid(columns = GridCells.Fixed(4), modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                itemsIndexed(symbols) { index, symbol ->
                    val revealed = index == first || index == second || index in matched
                    Card(
                        modifier = Modifier.aspectRatio(0.82f).clickable(enabled = !revealed && second == -1) {
                            if (first == -1) first = index else {
                                second = index
                                moves++
                            }
                        },
                        colors = CardDefaults.cardColors(containerColor = if (revealed) Color.White else if (index % 2 == 0) Purple else Green),
                        shape = RoundedCornerShape(16.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text(if (revealed) symbol else "?", fontSize = 34.sp, fontWeight = FontWeight.ExtraBold, color = if (revealed) Forest else Color.White)
                        }
                    }
                }
            }
            Text("Kartlara dokunarak iki aynı sembolü bul.", color = Color.Gray, fontSize = 12.sp, modifier = Modifier.padding(top = 8.dp))
        } else {
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFE5F7EC)), shape = RoundedCornerShape(20.dp)) {
                Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🎉🏆🎉", fontSize = 48.sp)
                    Text("Harika! Oyunu tamamladın.", fontSize = 21.sp, fontWeight = FontWeight.ExtraBold, color = Forest)
                    Text("100 TL yerine 80 TL kahve menüsü kampanyası için hakkı kazandın.", color = Forest)
                    Spacer(Modifier.height(12.dp))
                    if (!adDone) {
                        Button(onClick = { onAdDone(true) }, colors = ButtonDefaults.buttonColors(containerColor = Green)) {
                            Text("Reklamı izle ve kuponu aç")
                        }
                        Text("Demo: gerçek reklam ağı henüz bağlı değil.", fontSize = 10.sp, color = Color.Gray)
                    } else {
                        Text("Kuponun hazır! Ödüller sekmesinden görüntüleyebilirsin.", color = Green, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            OutlinedButton(onClick = {
                matched.clear()
                first = -1
                second = -1
                moves = 0
                onWon(false)
                onAdDone(false)
                symbols.shuffle()
            }) { Text("Yeniden oyna") }
        }
    }
}

@Composable
fun MerchantScreen(
    business: String, onBusiness: (String) -> Unit,
    offer: String, onOffer: (String) -> Unit,
    normal: String, onNormal: (String) -> Unit,
    price: String, onPrice: (String) -> Unit,
    student: Boolean, onStudent: (Boolean) -> Unit,
    published: Boolean, onPublished: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier.fillMaxSize().padding(18.dp)) {
        Text("Esnaf paneli", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Forest)
        Text("Kayıt ve kampanya yayınlama ücretsiz.", color = Green)
        Spacer(Modifier.height(14.dp))
        OutlinedTextField(business, onBusiness, label = { Text("İşletme adı") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(offer, onOffer, label = { Text("Ürün veya hizmet") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(normal, onNormal, label = { Text("Normal fiyat (TL)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(price, onPrice, label = { Text("Kampanyalı fiyat (TL)") }, modifier = Modifier.fillMaxWidth())
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(student, onStudent)
            Text("Öğrenciye özel kampanya")
        }
        Button(onClick = { onPublished(true) }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Green)) {
            Text("Kampanyayı ücretsiz yayınla")
        }
        if (published) {
            Spacer(Modifier.height(12.dp))
            Text("✓ Kampanya demo olarak oluşturuldu.", color = Green, fontWeight = FontWeight.Bold)
            Text("$business • $offer • $price TL")
        }
    }
}

@Composable
fun RewardsScreen(ready: Boolean, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(20.dp)) {
        Text("Kazandıklarım", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Forest)
        Spacer(Modifier.height(16.dp))
        if (ready) {
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFE5F3E9))) {
                Column(Modifier.fillMaxWidth().padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.QrCode2, null, tint = Green, modifier = Modifier.size(90.dp))
                    Text("80 TL kahve menüsü kuponu", fontWeight = FontWeight.Bold, color = Forest)
                    Text("Demo QR görünümü • Gerçek kullanım için sunucu doğrulaması gerekir.", fontSize = 12.sp)
                }
            }
        } else {
            Text("Henüz kazanılmış kuponun yok. Oyunlar sekmesinden şansını dene.", color = Color.Gray)
        }
    }
}
