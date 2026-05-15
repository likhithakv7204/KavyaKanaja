package com.example.kavyakanaja

import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.util.Locale

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            KavyaKanajaApp()
        }
    }
}

data class Poem(
    val title: String,
    val poet: String,
    val meaning: String,
    val fullPoem: String,
    val description: String,
    val audioText: String,
    val poetInfo: String,
    val image: Int
)


@Composable
fun KavyaKanajaApp() {

    val poems = listOf(

        Poem(
            "ಕಾಯಕವೇ ಕೈಲಾಸ",
            "Basavanna",
            "Work is Worship",
            "ಕಾಯಕವೇ ಕೈಲಾಸ\nಶ್ರಮವೇ ಶಿವಾಲಯ",
            "Basavanna teaches that hard work itself is sacred.",
            "Kayakave Kailasa. Shrama ve Shivalaya.",
            "Basavanna was a 12th century philosopher, poet and social reformer known for Vachana literature.",
            R.drawable.basavanna
        ),

        Poem(
            "ಬಾಳೆಂಬುದೇ ಬೆಳಕು",
            "Kuvempu",
            "Life itself is Light",
            "ಬಾಳೆಂಬುದೇ ಬೆಳಕು\nಜೀವವೇ ಜ್ಯೋತಿ",
            "Kuvempu explains that life itself is beautiful.",
            "Baalembude Belaku. Jeevave Jyothi.",
            "Kuvempu was one of the greatest Kannada poets and the first Kannada writer to receive Jnanpith Award.",
            R.drawable.kuvempu
        ),

        Poem(
            "ನೀನೆ ರಾಜ",
            "DVG",
            "Believe in yourself",
            "ನೀನೆ ರಾಜ\nನಿನ್ನೊಳಗೆ ಶಕ್ತಿ ಇದೆ",
            "DVG motivates self confidence.",
            "Neene Raja. Ninnolage Shakti Ide.",
            "DVG, also known as D. V. Gundappa, was a famous Kannada writer and philosopher.",
            R.drawable.dvg
        )
    )

    var selectedPoem by remember {
        mutableStateOf<Poem?>(null)
    }

    var showSplash by remember {
        mutableStateOf(true)
    }

    var darkMode by remember {
        mutableStateOf(false)
    }

    var showAboutScreen by remember {
        mutableStateOf(false)
    }

    var showPoetsScreen by remember {
        mutableStateOf(false)
    }

    var showFavoritesScreen by remember {
        mutableStateOf(false)
    }

    val favoritePoems = remember {
        mutableStateListOf<Poem>()
    }

    LaunchedEffect(Unit) {

        delay(2500)

        showSplash = false
    }

    MaterialTheme {

        Surface(
            modifier = Modifier.fillMaxSize(),
            color = if (darkMode)
                Color(0xFF121212)
            else
                Color(0xFFFFF8F1)
        ) {

            if (showSplash) {

                SplashScreen()

            } else {

                when {

                    showPoetsScreen -> {

                        PoetsScreen(
                            poems = poems,
                            onBack = {
                                showPoetsScreen = false
                            }
                        )
                    }

                    showFavoritesScreen -> {

                        FavoritesScreen(
                            favoritePoems = favoritePoems,
                            onBack = {
                                showFavoritesScreen = false
                            },
                            onReadMore = {
                                selectedPoem = it
                                showFavoritesScreen = false
                            }
                        )
                    }

                    showAboutScreen -> {

                        AboutScreen(
                            onBack = {
                                showAboutScreen = false
                            }
                        )
                    }

                    selectedPoem == null -> {

                        HomeScreen(
                            poems = poems,
                            favoritePoems = favoritePoems,
                            darkMode = darkMode,

                            onToggleDarkMode = {
                                darkMode = !darkMode
                            },

                            onReadMore = {
                                selectedPoem = it
                            },

                            onAboutClick = {
                                showAboutScreen = true
                            },

                            onPoetsClick = {
                                showPoetsScreen = true
                            },

                            onFavoritesClick = {
                                showFavoritesScreen = true
                            }
                        )
                    }

                    else -> {

                        DetailScreen(
                            poem = selectedPoem!!,
                            onBack = {
                                selectedPoem = null
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SplashScreen() {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF3E8)),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Icon(
                imageVector = Icons.Default.MenuBook,
                contentDescription = null,
                tint = Color(0xFF7A4E2D),
                modifier = Modifier.size(100.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Kavya-Kanaja",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF5B372A)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Reviving Kannada Literature",
                fontSize = 18.sp,
                color = Color.DarkGray
            )
        }
    }
}

@Composable
fun HomeScreen(
    poems: List<Poem>,
    favoritePoems: MutableList<Poem>,
    darkMode: Boolean,
    onToggleDarkMode: () -> Unit,
    onReadMore: (Poem) -> Unit,
    onAboutClick: () -> Unit,
    onPoetsClick: () -> Unit,
    onFavoritesClick: () -> Unit
) {

    var searchText by remember {
        mutableStateOf("")
    }

    val filteredPoems = poems.filter {

        it.title.contains(searchText, true) ||
                it.poet.contains(searchText, true)
    }

    val dailyPoem = poems.random()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 20.dp)
        ) {

            item {

                Spacer(modifier = Modifier.height(40.dp))

                Text(
                    text = "Kavya-Kanaja",
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (darkMode) Color.White else Color(0xFF5B372A)
                )

                Spacer(modifier = Modifier.height(30.dp))

                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFFEAD7)
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Text(
                            text = "📊 App Statistics",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF5B372A)
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {

                            StatItem(
                                number = poems.size.toString(),
                                label = "Poems"
                            )

                            StatItem(
                                number = "3",
                                label = "Poets"
                            )

                            StatItem(
                                number = "24/7",
                                label = "Audio"
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(25.dp))

                OutlinedTextField(
                    value = searchText,
                    onValueChange = {
                        searchText = it
                    },

                    modifier = Modifier.fillMaxWidth(),

                    placeholder = {
                        Text("Search poems or poets...")
                    },

                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null
                        )
                    },

                    shape = RoundedCornerShape(20.dp),

                    singleLine = true
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = onToggleDarkMode
                ) {

                    Text(
                        text = if (darkMode)
                            "☀ Light Mode"
                        else
                            "🌙 Dark Mode"
                    )
                }

                Spacer(modifier = Modifier.height(25.dp))

                Text(
                    text = "🌟 Poem of the Day",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))

                Card {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Text(
                            text = dailyPoem.title,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = dailyPoem.meaning,
                            fontSize = 18.sp
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = {
                                onReadMore(dailyPoem)
                            }
                        ) {

                            Text("Explore")
                        }
                    }
                }

                Spacer(modifier = Modifier.height(25.dp))
            }

            items(filteredPoems) { poem ->

                PremiumPoemCard(
                    poem = poem,
                    favoritePoems = favoritePoems,
                    onReadMore = {
                        onReadMore(poem)
                    }
                )

                Spacer(modifier = Modifier.height(20.dp))
            }
        }

        PremiumBottomBar(
            onAboutClick = onAboutClick,
            onPoetsClick = onPoetsClick,
            onFavoritesClick = onFavoritesClick
        )
    }
}

@Composable
fun PremiumPoemCard(
    poem: Poem,
    favoritePoems: MutableList<Poem>,
    onReadMore: () -> Unit
) {

    var isFavorite by remember {
        mutableStateOf(favoritePoems.contains(poem))
    }

    AnimatedVisibility(
        visible = true,
        enter = fadeIn() +
                slideInVertically(
                    initialOffsetY = { it / 2 }
                )
    ) {

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp)
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Image(
                    painter = painterResource(id = poem.image),
                    contentDescription = null,
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.width(18.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = poem.title,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "- ${poem.poet}",
                        fontSize = 17.sp
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = poem.meaning,
                        fontSize = 18.sp
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Button(
                        onClick = onReadMore
                    ) {

                        Text("Read More")
                    }
                }

                IconButton(
                    onClick = {

                        isFavorite = !isFavorite

                        if (isFavorite) {

                            if (!favoritePoems.contains(poem)) {

                                favoritePoems.add(poem)
                            }

                        } else {

                            favoritePoems.remove(poem)
                        }
                    }
                ) {

                    Icon(
                        imageVector = if (isFavorite)
                            Icons.Default.Favorite
                        else
                            Icons.Default.FavoriteBorder,

                        contentDescription = null,

                        tint = if (isFavorite)
                            Color.Red
                        else
                            Color.Gray
                    )
                }
            }
        }
    }
}

@Composable
fun DetailScreen(
    poem: Poem,
    onBack: () -> Unit
) {

    val context = LocalContext.current

    val textToSpeech = remember {
        TextToSpeech(context, null)
    }

    LaunchedEffect(Unit) {
        textToSpeech.language = Locale.US
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Spacer(modifier = Modifier.height(30.dp))

        Icon(
            imageVector = Icons.Default.ArrowBack,
            contentDescription = null,
            modifier = Modifier
                .size(30.dp)
                .clickable {
                    onBack()
                }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = poem.title,
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Image(
            painter = painterResource(id = poem.image),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .clip(RoundedCornerShape(20.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = poem.fullPoem,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = poem.description,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = poem.poetInfo,
            fontSize = 17.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                textToSpeech.speak(
                    poem.audioText,
                    TextToSpeech.QUEUE_FLUSH,
                    null,
                    null
                )
            }
        ) {

            Icon(
                imageVector = Icons.Default.PlayArrow,
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text("Play Audio")
        }
    }
}

@Composable
fun AboutScreen(
    onBack: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Spacer(modifier = Modifier.height(30.dp))

        Icon(
            imageVector = Icons.Default.ArrowBack,
            contentDescription = null,
            modifier = Modifier
                .size(30.dp)
                .clickable {
                    onBack()
                }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "About Kavya-Kanaja",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Kavya-Kanaja is a Kannada literature learning app built using Kotlin and Jetpack Compose.",
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "👨‍💻 Developed By",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Developed By Likhitha K V",
            fontSize = 18.sp
        )
    }
}

@Composable
fun PoetsScreen(
    poems: List<Poem>,
    onBack: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Spacer(modifier = Modifier.height(30.dp))

        Icon(
            imageVector = Icons.Default.ArrowBack,
            contentDescription = null,
            modifier = Modifier
                .size(30.dp)
                .clickable {
                    onBack()
                }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Famous Kannada Poets",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn {

            items(poems) { poem ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 20.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Image(
                            painter = painterResource(id = poem.image),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(220.dp),
                            contentScale = ContentScale.Crop
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Text(
                            text = poem.poet,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = poem.poetInfo,
                            fontSize = 17.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun FavoritesScreen(
    favoritePoems: List<Poem>,
    onBack: () -> Unit,
    onReadMore: (Poem) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Spacer(modifier = Modifier.height(30.dp))

        Icon(
            imageVector = Icons.Default.ArrowBack,
            contentDescription = null,
            modifier = Modifier
                .size(30.dp)
                .clickable {
                    onBack()
                }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "❤️ Favorite Poems",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (favoritePoems.isEmpty()) {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "No favorite poems yet",
                    fontSize = 20.sp
                )
            }

        } else {

            LazyColumn {

                items(favoritePoems) { poem ->

                    PremiumPoemCard(
                        poem = poem,
                        favoritePoems = favoritePoems.toMutableList(),
                        onReadMore = {
                            onReadMore(poem)
                        }
                    )

                    Spacer(modifier = Modifier.height(20.dp))
                }
            }
        }
    }
}

@Composable
fun PremiumBottomBar(
    onAboutClick: () -> Unit,
    onPoetsClick: () -> Unit,
    onFavoritesClick: () -> Unit
) {

    NavigationBar {

        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = {
                Icon(Icons.Default.Home, null)
            },
            label = {
                Text("Home")
            }
        )

        NavigationBarItem(
            selected = false,
            onClick = onPoetsClick,
            icon = {
                Icon(Icons.Default.Person, null)
            },
            label = {
                Text("Poets")
            }
        )

        NavigationBarItem(
            selected = false,
            onClick = onFavoritesClick,
            icon = {
                Icon(Icons.Default.FavoriteBorder, null)
            },
            label = {
                Text("Favorites")
            }
        )

        NavigationBarItem(
            selected = false,
            onClick = onAboutClick,
            icon = {
                Icon(Icons.Default.Info, null)
            },
            label = {
                Text("About")
            }
        )
    }
}

@Composable
fun StatItem(
    number: String,
    label: String
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = number,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = label,
            fontSize = 15.sp
        )
    }
}