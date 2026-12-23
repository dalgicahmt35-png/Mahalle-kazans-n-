package com.mahallekazansin.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import kotlinx.coroutines.delay
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF101B35)
private val Navy = Color(0xFF172747)
private val NavySoft = Color(0xFF24385D)
private val Orange = Color(0xFFFF7138)
private val Yellow = Color(0xFFFFC857)
private val Canvas = Color(0xFFF5F6FA)
private val Muted = Color(0xFF78839A)
private val Mint = Color(0xFFE5F7EF)
private val Green = Color(0xFF16845B)
private val White = Color.White

private data class Campaign(
    val business: String,
    val title: String,
    val oldPrice: String,
    val newPrice: String,
    val distance: String,
    val category: String,
    val emoji: String,
    val student: Boolean = false,
    val accent: Color = Orange
)

private val sampleCampaigns = listOf(
    Campaign("Mahalle Kahvecisi", "Kahve + tatlı menüsü", "100 TL", "80 TL", "350 m", "Kafe", "☕", accent = Orange),
    Campaign("Öğrenci Dostu Döner", "Doyuran öğrenci menüsü", "60 TL", "40 TL", "800 m", "Yemek", "🥙", student = true, accent = Color(0xFF25A47A)),
    Campaign("Usta Berber", "Saç kesimi", "350 TL", "250 TL", "1,2 km", "Hizmet", "✂️", accent = Color(0xFF6677D8))
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MahalleApp() }
    }
}

@Composable
fun MahalleApp() {
    var selected by remember { mutableIntStateOf(0) }
    var distance by remember { mutableFloatStateOf(3f) }
    var won by remember { mutableStateOf(false) }
    var adDone by remember { mutableStateOf(false) }
    var businessName by remember { mutableStateOf("") }
    var offer by remember { mutableStateOf("") }
    var normalPrice by remember { mutableStateOf("") }
    var campaignPrice by remember { mutableStateOf("") }
    var studentOnly by remember { mutableStateOf(false) }
    var published by remember { mutableStateOf(false) }
    var merchantError by remember { mutableStateOf("") }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Orange,
            onPrimary = White,
            secondary = Yellow,
            background = Canvas,
            surface = White,
            onSurface = Ink
        )
    ) {
        Scaffold(
            containerColor = Canvas,
            bottomBar = {
                NavigationBar(containerColor = White, contentColor = Ink, tonalElevation = 12.dp) {
                    val tabs = listOf(
                        Triple("Keşfet", Icons.Filled.Explore, 0),
                        Triple("Oyunlar", Icons.Filled.SportsEsports, 1),
                        Triple("Esnaf", Icons.Filled.Storefront, 2),
                        Triple("Kuponlar", Icons.Filled.CardGiftcard, 3)
                    )
                    tabs.forEach { (label, icon, index) ->
                        NavigationBarItem(
                            selected = selected == index,
                            onClick = { selected = index },
                            icon = { Icon(icon, contentDescription = label) },
                            label = { Text(label, fontSize = 10.sp, fontWeight = if (selected == index) FontWeight.Bold else FontWeight.Medium) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Orange,
                                selectedTextColor = Orange,
                                indicatorColor = Color(0xFFFFE9DF),
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            when (selected) {
                0 -> HomeScreen(distance, { distance = it }, Modifier.padding(padding))
                1 -> GameScreen(won, { won = it }, adDone, { adDone = it }, Modifier.padding(padding))
                2 -> MerchantScreen(
                    businessName, { businessName = it; published = false },
                    offer, { offer = it; published = false },
                    normalPrice, { normalPrice = it; published = false },
                    campaignPrice, { campaignPrice = it; published = false },
                    studentOnly, { studentOnly = it; published = false },
                    published, { published = it },
                    merchantError, { merchantError = it },
                    Modifier.padding(padding)
                )
                else -> RewardsScreen(won && adDone, Modifier.padding(padding))
            }
        }
    }
}

@Composable
private fun BrandMark(size: Int = 42) {
    Box(
        Modifier.size(size.dp).clip(RoundedCornerShape((size / 3).dp))
            .background(Brush.linearGradient(listOf(Orange, Color(0xFFFF9850)))),
        contentAlignment = Alignment.Center
    ) {
        Icon(Icons.Filled.Storefront, null, tint = White, modifier = Modifier.size((size * .58f).dp))
    }
}

@Composable
private fun HomeScreen(distance: Float, onDistance: (Float) -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 22.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(Modifier.fillMaxWidth().background(White).padding(horizontal = 20.dp, vertical = 14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    BrandMark()
                    Spacer(Modifier.width(11.dp))
                    Column(Modifier.weight(1f)) {
                        Text("MAHALLE KAZANSIN", color = Ink, fontSize = 16.sp, fontWeight = FontWeight.Black, letterSpacing = 1.sp)
                        Text("Yakınındaki iyilik, cebindeki kazanç.", color = Muted, fontSize = 11.sp)
                    }
                    Box(Modifier.size(40.dp).clip(CircleShape).background(Canvas), contentAlignment = Alignment.Center) {
                        Icon(Icons.Filled.NotificationsNone, null, tint = Navy)
                    }
                }
            }
        }
        item {
            Column(Modifier.padding(horizontal = 16.dp)) {
                Box(
                    Modifier.fillMaxWidth().clip(RoundedCornerShape(28.dp))
                        .background(Brush.linearGradient(listOf(Navy, Color(0xFF263E68), Color(0xFF334C78))))
                        .padding(20.dp)
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(color = Color(0x33FFFFFF), shape = RoundedCornerShape(50.dp)) {
                                Row(Modifier.padding(horizontal = 10.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.LocationOn, null, tint = Yellow, modifier = Modifier.size(14.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("MAHALLENDE", color = White, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                                }
                            }
                            Spacer(Modifier.weight(1f))
                            Text("✦", color = Yellow, fontSize = 24.sp)
                        }
                        Spacer(Modifier.height(18.dp))
                        Text("Mahalleni keşfet.\nKazancını katla.", color = White, fontSize = 28.sp, lineHeight = 33.sp, fontWeight = FontWeight.ExtraBold)
                        Spacer(Modifier.height(8.dp))
                        Text("Yakınındaki esnaftan özel fırsatlar seni bekliyor.", color = Color(0xFFD9E2F2), fontSize = 13.sp)
                        Spacer(Modifier.height(18.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(color = Yellow, shape = RoundedCornerShape(14.dp)) {
                                Row(Modifier.clickable { }.padding(horizontal = 14.dp, vertical = 11.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Text("Fırsatları keşfet", color = Ink, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                    Spacer(Modifier.width(8.dp))
                                    Icon(Icons.Filled.ArrowForward, null, tint = Ink, modifier = Modifier.size(16.dp))
                                }
                            }
                            Spacer(Modifier.width(10.dp))
                            Text("Esnaf için ücretsiz", color = Color(0xFFD9E2F2), fontSize = 11.sp)
                        }
                    }
                }
            }
        }
        item {
            Column(Modifier.padding(horizontal = 18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("Yakınındaki fırsatlar", color = Ink, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
                        Text("Mahallendeki işletmelerden seçtiklerimiz", color = Muted, fontSize = 12.sp)
                    }
                    Surface(color = Color(0xFFFFE9DF), shape = RoundedCornerShape(50.dp)) {
                        Text("Tümünü gör", color = Orange, fontWeight = FontWeight.Bold, fontSize = 11.sp, modifier = Modifier.padding(horizontal = 11.dp, vertical = 8.dp))
                    }
                }
                Spacer(Modifier.height(10.dp))
                Card(colors = CardDefaults.cardColors(containerColor = White), shape = RoundedCornerShape(18.dp), border = BorderStroke(1.dp, Color(0xFFE9ECF2))) {
                    Column(Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.MyLocation, null, tint = Orange, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Arama mesafesi", color = Ink, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Spacer(Modifier.weight(1f))
                            Text("${distance.toInt()} km", color = Orange, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
                        }
                        Slider(value = distance, onValueChange = onDistance, valueRange = 1f..3f, steps = 1, colors = SliderDefaults.colors(thumbColor = Orange, activeTrackColor = Orange))
                        Text("Konum izni verildiğinde çevrendeki gerçek işletmeler gösterilecek.", color = Muted, fontSize = 10.sp)
                    }
                }
            }
        }
        item {
            Column(Modifier.padding(horizontal = 16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Bugünün seçilmişleri", color = Ink, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.weight(1f))
                    Icon(Icons.Filled.LocalFireDepartment, null, tint = Orange)
                }
                Spacer(Modifier.height(8.dp))
                sampleCampaigns.forEach { campaign -> CampaignCard(campaign) }
            }
        }
        item {
            Row(Modifier.padding(horizontal = 16.dp).fillMaxWidth().clip(RoundedCornerShape(22.dp)).background(Color(0xFFFFF0D2)).padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("Oyna, ödülünü kap!", color = Ink, fontSize = 17.sp, fontWeight = FontWeight.ExtraBold)
                    Text("Mini oyunları tamamla, kampanya kuponlarının kilidini aç.", color = Color(0xFF66583C), fontSize = 11.sp)
                }
                Text("🎮", fontSize = 38.sp)
            }
        }
        item {
            Column(Modifier.padding(horizontal = 16.dp)) {
                Text("Mahalleye destek ol", color = Ink, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    MiniInfoCard("Ücretsiz", "Esnaf kaydı", "🏪", Modifier.weight(1f))
                    MiniInfoCard("Yakınında", "Yerel fırsatlar", "📍", Modifier.weight(1f))
                    MiniInfoCard("Eğlenceli", "Ödüllü oyunlar", "🎁", Modifier.weight(1f))
                }
            }
        }
        item {
            Text("Örnek kampanyalar gösterilmektedir. Canlı işletme ve konum bağlantısı sonraki entegrasyon aşamasındadır.", color = Muted, fontSize = 10.sp, modifier = Modifier.padding(horizontal = 18.dp))
        }
    }
}

@Composable
private fun CampaignCard(campaign: Campaign) {
    Card(
        Modifier.fillMaxWidth().padding(vertical = 5.dp).animateContentSize(),
        colors = CardDefaults.cardColors(containerColor = White),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, Color(0xFFE9ECF2)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(Modifier.padding(13.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(76.dp).clip(RoundedCornerShape(17.dp))
                    .background(Brush.linearGradient(listOf(campaign.accent.copy(alpha = .18f), campaign.accent.copy(alpha = .07f)))),
                contentAlignment = Alignment.Center
            ) { Text(campaign.emoji, fontSize = 36.sp) }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(campaign.business, color = Ink, fontWeight = FontWeight.Bold, fontSize = 13.sp, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
                    if (campaign.student) {
                        Surface(color = Color(0xFFE8F4FF), shape = RoundedCornerShape(50.dp)) {
                            Text("ÖĞRENCİ", color = Color(0xFF3265A8), fontSize = 8.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp))
                        }
                    }
                }
                Text(campaign.title, color = Muted, fontSize = 11.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Spacer(Modifier.height(5.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.LocationOn, null, tint = Muted, modifier = Modifier.size(12.dp))
                    Text(campaign.distance, color = Muted, fontSize = 10.sp)
                    Spacer(Modifier.width(8.dp))
                    Surface(color = Color(0xFFF1F3F8), shape = RoundedCornerShape(50.dp)) {
                        Text(campaign.category, color = NavySoft, fontSize = 9.sp, modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp))
                    }
                }
            }
            Spacer(Modifier.width(8.dp))
            Column(horizontalAlignment = Alignment.End) {
                Text(campaign.oldPrice, color = Muted, fontSize = 10.sp, textDecoration = androidx.compose.ui.text.style.TextDecoration.LineThrough)
                Text(campaign.newPrice, color = Green, fontSize = 17.sp, fontWeight = FontWeight.Black)
                Text("FIRSAT", color = Orange, fontSize = 8.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp)
            }
        }
    }
}

@Composable
private fun MiniInfoCard(title: String, subtitle: String, emoji: String, modifier: Modifier = Modifier) {
    Column(modifier.clip(RoundedCornerShape(16.dp)).background(White).padding(11.dp)) {
        Text(emoji, fontSize = 22.sp)
        Spacer(Modifier.height(7.dp))
        Text(title, color = Ink, fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
        Text(subtitle, color = Muted, fontSize = 9.sp)
    }
}

@Composable
private fun GameScreen(won: Boolean, onWon: (Boolean) -> Unit, adDone: Boolean, onAdDone: (Boolean) -> Unit, modifier: Modifier = Modifier) {
    val symbols = remember { mutableStateListOf("☕", "🍔", "🎁", "⭐", "☕", "🍔", "🎁", "⭐").apply { shuffle() } }
    val matched = remember { mutableStateListOf<Int>() }
    var first by remember { mutableIntStateOf(-1) }
    var second by remember { mutableIntStateOf(-1) }
    var moves by remember { mutableIntStateOf(0) }
    var locked by remember { mutableStateOf(false) }

    LaunchedEffect(first, second) {
        if (first >= 0 && second >= 0) {
            locked = true
            delay(700)
            if (symbols[first] == symbols[second]) {
                if (first !in matched) matched.add(first)
                if (second !in matched) matched.add(second)
                if (matched.size == symbols.size) onWon(true)
            }
            first = -1
            second = -1
            locked = false
        }
    }

    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp)) {
        Text("OYUN ALANI", color = Orange, fontSize = 10.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
        Text("Eğlen, eşleştir, kazan.", color = Ink, fontSize = 26.sp, fontWeight = FontWeight.ExtraBold)
        Text("Mini oyunları tamamla, mahalle esnafından fırsat kazan.", color = Muted, fontSize = 12.sp)
        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            MiniInfoCard("4 çift", "Eşleştir", "🧠", Modifier.weight(1f))
            MiniInfoCard("Kupon", "Ödülün", "🎟️", Modifier.weight(1f))
            MiniInfoCard("Ücretsiz", "Katılım", "✨", Modifier.weight(1f))
        }
        Spacer(Modifier.height(16.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Navy), shape = RoundedCornerShape(24.dp)) {
            Column(Modifier.fillMaxWidth().padding(18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("HAFIZA USTASI", color = Yellow, fontWeight = FontWeight.Black, fontSize = 10.sp, letterSpacing = 1.5.sp)
                    Spacer(Modifier.weight(1f))
                    Icon(Icons.Filled.EmojiEvents, null, tint = Yellow)
                }
                Text("Aynı sembolleri bul!", color = White, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                Text("4 çifti tamamla, indirim kuponunun kilidini aç.", color = Color(0xFFD5DDF0), fontSize = 12.sp)
                Spacer(Modifier.height(14.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Hamle: $moves", color = White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.width(18.dp))
                    Text("Eşleşme: ${matched.size / 2}/4", color = Yellow, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(8.dp))
                LinearProgressIndicator(progress = { matched.size / 8f }, modifier = Modifier.fillMaxWidth().height(7.dp).clip(CircleShape), color = Yellow, trackColor = Color(0xFF405274))
            }
        }
        Spacer(Modifier.height(14.dp))
        AnimatedVisibility(visible = !won, enter = fadeIn()) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                modifier = Modifier.fillMaxWidth().height(230.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                userScrollEnabled = false
            ) {
                itemsIndexed(symbols) { index, symbol ->
                    val revealed = index == first || index == second || index in matched
                    val rotation by animateFloatAsState(if (revealed) 0f else 180f, animationSpec = tween(220), label = "cardFlip")
                    Card(
                        modifier = Modifier.aspectRatio(0.92f).rotate(rotation).clickable(enabled = !revealed && !locked && !won) {
                            if (first == -1) first = index else if (second == -1 && index != first) {
                                second = index
                                moves++
                            }
                        },
                        colors = CardDefaults.cardColors(containerColor = if (revealed) Color(0xFFFFF5E3) else if (index % 2 == 0) Orange else NavySoft),
                        shape = RoundedCornerShape(17.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text(if (revealed) symbol else "✦", fontSize = 29.sp, fontWeight = FontWeight.Black, color = if (revealed) Ink else White)
                        }
                    }
                }
            }
        }
        AnimatedVisibility(visible = won, enter = fadeIn()) {
            Card(colors = CardDefaults.cardColors(containerColor = Mint), shape = RoundedCornerShape(22.dp)) {
                Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🏆", fontSize = 48.sp)
                    Text("Başardın!", color = Green, fontSize = 23.sp, fontWeight = FontWeight.Black)
                    Text("100 TL yerine 80 TL kahve menüsü fırsatını açtın.", color = Ink, fontSize = 13.sp)
                    Spacer(Modifier.height(12.dp))
                    if (!adDone) {
                        Button(onClick = { onAdDone(true) }, colors = ButtonDefaults.buttonColors(containerColor = Orange)) {
                            Icon(Icons.Filled.PlayArrow, null)
                            Spacer(Modifier.width(6.dp))
                            Text("Demo reklamı tamamla")
                        }
                        Text("Gerçek reklam ağı henüz bağlanmadı.", color = Muted, fontSize = 10.sp)
                    } else {
                        Text("Kuponun hazır! Kuponlar sekmesinde.", color = Green, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        OutlinedButton(
            onClick = {
                matched.clear()
                first = -1
                second = -1
                moves = 0
                locked = false
                onWon(false)
                onAdDone(false)
                symbols.shuffle()
            },
            modifier = Modifier.fillMaxWidth(),
            border = BorderStroke(1.dp, Orange),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = Orange)
        ) {
            Icon(Icons.Filled.Refresh, null)
            Spacer(Modifier.width(7.dp))
            Text("Oyunu yeniden başlat")
        }
        Spacer(Modifier.height(12.dp))
        Text("Not: Reklam ve kupon şu an prototip akışıdır; gerçek reklam ve güvenli kupon doğrulaması sunucu entegrasyonunda tamamlanacaktır.", color = Muted, fontSize = 10.sp)
    }
}

@Composable
private fun MerchantScreen(
    business: String, onBusiness: (String) -> Unit,
    offer: String, onOffer: (String) -> Unit,
    normal: String, onNormal: (String) -> Unit,
    price: String, onPrice: (String) -> Unit,
    student: Boolean, onStudent: (Boolean) -> Unit,
    published: Boolean, onPublished: (Boolean) -> Unit,
    error: String, onError: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp)) {
        Text("İŞLETME MERKEZİ", color = Orange, fontSize = 10.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
        Text("Mahallene katıl.", color = Ink, fontSize = 27.sp, fontWeight = FontWeight.ExtraBold)
        Text("İşletmeni tanıt, ücretsiz kampanya yayınla ve yeni müşterilere ulaş.", color = Muted, fontSize = 12.sp)
        Spacer(Modifier.height(16.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Navy), shape = RoundedCornerShape(22.dp)) {
            Row(Modifier.fillMaxWidth().padding(17.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("ESNAFA ÜCRETSİZ", color = Yellow, fontSize = 10.sp, fontWeight = FontWeight.Black, letterSpacing = 1.sp)
                    Text("Mahallende daha çok kişiye ulaş.", color = White, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                    Text("Kayıt ve kampanya yayınlama ücreti yok.", color = Color(0xFFD5DDF0), fontSize = 11.sp)
                }
                Text("🏪", fontSize = 42.sp)
            }
        }
        Spacer(Modifier.height(16.dp))
        Text("Kampanya bilgileri", color = Ink, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = business, onValueChange = onBusiness, label = { Text("İşletme adı") }, leadingIcon = { Icon(Icons.Filled.Storefront, null) }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        Spacer(Modifier.height(9.dp))
        OutlinedTextField(value = offer, onValueChange = onOffer, label = { Text("Ürün veya hizmet") }, leadingIcon = { Icon(Icons.Filled.LocalOffer, null) }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        Spacer(Modifier.height(9.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
            OutlinedTextField(value = normal, onValueChange = onNormal, label = { Text("Normal fiyat") }, suffix = { Text("₺") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.weight(1f), singleLine = true)
            OutlinedTextField(value = price, onValueChange = onPrice, label = { Text("Kampanyalı") }, suffix = { Text("₺") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.weight(1f), singleLine = true)
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = student, onCheckedChange = onStudent, colors = CheckboxDefaults.colors(checkedColor = Orange))
            Text("Öğrenciye özel kampanya", color = Ink, fontSize = 13.sp)
        }
        if (error.isNotBlank()) {
            Text(error, color = Color(0xFFB3261E), fontSize = 11.sp, modifier = Modifier.padding(bottom = 8.dp))
        }
        Button(
            onClick = {
                val old = normal.replace(",", ".").toDoubleOrNull()
                val new = price.replace(",", ".").toDoubleOrNull()
                when {
                    business.isBlank() || offer.isBlank() -> onError("İşletme ve ürün/hizmet alanlarını doldur.")
                    old == null || new == null || old <= 0 || new <= 0 -> onError("Geçerli fiyat bilgisi gir.")
                    new >= old -> onError("Kampanyalı fiyat normal fiyattan düşük olmalı.")
                    else -> { onError(""); onPublished(true) }
                }
            },
            modifier = Modifier.fillMaxWidth().height(52.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Orange),
            shape = RoundedCornerShape(15.dp)
        ) {
            Icon(Icons.Filled.AddBusiness, null)
            Spacer(Modifier.width(8.dp))
            Text("Kampanyayı ücretsiz yayınla", fontWeight = FontWeight.Bold)
        }
        AnimatedVisibility(visible = published, enter = fadeIn()) {
            Card(Modifier.fillMaxWidth().padding(top = 14.dp), colors = CardDefaults.cardColors(containerColor = Mint), shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(15.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.CheckCircle, null, tint = Green)
                        Spacer(Modifier.width(7.dp))
                        Text("Kampanya taslağın oluşturuldu", color = Green, fontWeight = FontWeight.Bold)
                    }
                    Text("$business • $offer", color = Ink, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp))
                    Text("$normal TL yerine $price TL${if (student) " • Öğrenciye özel" else ""}", color = Green, fontWeight = FontWeight.ExtraBold)
                    Text("Bu prototipte kayıt yalnızca cihaz ekranında gösterilir; canlı yayın için işletme hesabı ve sunucu gerekir.", color = Muted, fontSize = 10.sp)
                }
            }
        }
        Spacer(Modifier.height(16.dp))
        Text("Nasıl çalışır?", color = Ink, fontSize = 17.sp, fontWeight = FontWeight.ExtraBold)
        StepRow("01", "İşletmeni tanıt", "Temel bilgilerini ve kampanyanı ekle.")
        StepRow("02", "Ücretsiz yayınla", "Kampanyan uygulamada listelenmeye hazır olsun.")
        StepRow("03", "Yeni müşteriler kazan", "Yakınındaki kullanıcılar fırsatını keşfetsin.")
    }
}

@Composable
private fun StepRow(number: String, title: String, subtitle: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) {
        Surface(color = Color(0xFFFFE9DF), shape = RoundedCornerShape(12.dp)) {
            Text(number, color = Orange, fontWeight = FontWeight.Black, modifier = Modifier.padding(horizontal = 11.dp, vertical = 9.dp))
        }
        Spacer(Modifier.width(11.dp))
        Column {
            Text(title, color = Ink, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Text(subtitle, color = Muted, fontSize = 10.sp)
        }
    }
}

@Composable
private fun RewardsScreen(ready: Boolean, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp)) {
        Text("ÖDÜL CÜZDANIM", color = Orange, fontSize = 10.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
        Text("Kazandıkların burada.", color = Ink, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold)
        Text("Oyunlardan açtığın kampanya kuponlarını takip et.", color = Muted, fontSize = 12.sp)
        Spacer(Modifier.height(18.dp))
        if (ready) {
            Card(colors = CardDefaults.cardColors(containerColor = White), shape = RoundedCornerShape(24.dp), border = BorderStroke(1.dp, Color(0xFFE9ECF2))) {
                Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp)).background(Brush.linearGradient(listOf(Navy, NavySoft))).padding(18.dp)) {
                        Column {
                            Text("MAHALLE KAZANSIN", color = Yellow, fontSize = 10.sp, fontWeight = FontWeight.Black, letterSpacing = 1.5.sp)
                            Text("Kahve keyfi sende!", color = White, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
                            Text("Mahalle Kahvecisi", color = Color(0xFFD5DDF0), fontSize = 12.sp)
                            Spacer(Modifier.height(14.dp))
                            Row(verticalAlignment = Alignment.Bottom) {
                                Text("80₺", color = Yellow, fontSize = 31.sp, fontWeight = FontWeight.Black)
                                Spacer(Modifier.width(8.dp))
                                Text("menü fırsatı", color = White, fontSize = 12.sp, modifier = Modifier.padding(bottom = 5.dp))
                            }
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                    Icon(Icons.Filled.QrCode2, null, tint = Navy, modifier = Modifier.size(104.dp))
                    Text("ÖRNEK KUPON KODU", color = Muted, fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                    Text("MAHALLE-80-DEMO", color = Ink, fontWeight = FontWeight.Black, fontSize = 15.sp)
                    Spacer(Modifier.height(8.dp))
                    Text("Bu QR/kod demo amaçlıdır. Gerçek kullanımda tek kullanımlık sunucu doğrulaması gerekir.", color = Muted, fontSize = 10.sp)
                }
            }
        } else {
            Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp)).background(White).padding(vertical = 38.dp, horizontal = 22.dp), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🎁", fontSize = 54.sp)
                    Spacer(Modifier.height(10.dp))
                    Text("Henüz kuponun yok", color = Ink, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
                    Text("Oyunlar sekmesine geç, eşleştirmeleri tamamla ve ilk fırsatını aç.", color = Muted, fontSize = 12.sp)
                }
            }
        }
        Spacer(Modifier.height(18.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Filled.VerifiedUser, null, tint = Green)
            Spacer(Modifier.width(8.dp))
            Text("Kupon güvenliği", color = Ink, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
        Text("Canlı sürümde her kupon işletmede yalnızca bir kez doğrulanacak ve kullanıldıktan sonra geçersiz hale gelecek.", color = Muted, fontSize = 11.sp)
    }
}
