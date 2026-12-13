
package com.raju.kids

import android.os.Bundle
import android.media.MediaPlayer
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KidsLearningApp()
        }
    }
}

@Composable
fun KidsLearningApp() {
    var showSplash by remember { mutableStateOf(true) }

    if (showSplash) {
        SplashScreen {
            showSplash = false
        }
    } else {
        KidsLearningHome()
    }
}

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val context = LocalContext.current

    val transition = rememberInfiniteTransition(label = "intro")
    val imageScale by transition.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400),
            repeatMode = RepeatMode.Reverse
        ),
        label = "imageScale"
    )

    DisposableEffect(Unit) {
        val player = MediaPlayer.create(
            context,
            R.raw.raju_intro_music
        )

        player?.start()

        onDispose {
            player?.release()
        }
    }

    LaunchedEffect(Unit) {
        delay(5000)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF9E8)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(
                    id = R.drawable.raju_splash
                ),
                contentDescription = "RAJU Kids Learning",
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .scale(imageScale),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "RAJU Kids Learning",
                fontSize = 27.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF5D4037)
            )

            Text(
                text = "চলো মজা করে শিখি! 🌈",
                fontSize = 18.sp,
                color = Color(0xFF795548)
            )
        }
    }
}

data class Lesson(
    val emoji: String,
    val title: String,
    val subtitle: String,
    val color: Color
)

@Composable
fun KidsLearningHome() {
    var selected by remember { mutableStateOf("Home") }

    val lessons = listOf(
        Lesson("অ", "বাংলা বর্ণমালা", "স্বরবর্ণ ও ব্যঞ্জনবর্ণ", Color(0xFFFFD6A5)),
        Lesson("A", "English Alphabet", "Learn A to Z", Color(0xFFBDE0FE)),
        Lesson("🎵", "বাংলা ছড়া", "মজার মজার ছড়া", Color(0xFFCDEAC0)),
        Lesson("📖", "গল্পের জগৎ", "শিশুদের সুন্দর গল্প", Color(0xFFFFC8DD)),
        Lesson("🎨", "শেখার খেলা", "খেলতে খেলতে শেখো", Color(0xFFE2C6FF))
    )

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFFFFF9E8)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Text(
                    "🦁 RAJU Kids Learning",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF5D4037)
                )

                Text(
                    "চলো মজা করে শিখি!",
                    fontSize = 17.sp,
                    color = Color(0xFF795548)
                )

                Spacer(modifier = Modifier.height(18.dp))

                when (selected) {
                    "Home" -> {
                        Text(
                            "স্বাগতম ছোট্ট বন্ধু! 🌈",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(lessons) { lesson ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(145.dp)
                                        .clickable {
                                            selected = lesson.title
                                        },
                                    shape = RoundedCornerShape(22.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = lesson.color
                                    )
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(12.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.Center
                                    ) {
                                        Text(
                                            lesson.emoji,
                                            fontSize = 36.sp
                                        )

                                        Text(
                                            lesson.title,
                                            fontSize = 17.sp,
                                            fontWeight = FontWeight.Bold,
                                            textAlign = TextAlign.Center
                                        )

                                        Text(
                                            lesson.subtitle,
                                            fontSize = 12.sp,
                                            textAlign = TextAlign.Center
                                        )
                                    }
                                }
                            }
                        }
                    }

                    "বাংলা বর্ণমালা" -> LearningPage(
                        title = "বাংলা বর্ণমালা",
                        items = listOf(
                            "অ - অজগর", "আ - আম", "ই - ইলিশ",
                            "ঈ - ঈগল", "উ - উট", "ঊ - ঊষা",
                            "ঋ - ঋষি", "এ - একতারা",
                            "ঐ - ঐক্য", "ও - ওল",
                            "ঔ - ঔষধ", "ক - কলা",
                            "খ - খরগোশ", "গ - গরু",
                            "ঘ - ঘোড়া", "চ - চাঁদ",
                            "ছ - ছাতা", "জ - জাহাজ",
                            "ট - টমেটো", "ড - ডাক"
                        ),
                        onBack = { selected = "Home" }
                    )

                    "English Alphabet" -> LearningPage(
                        title = "English Alphabet",
                        items = ('A'..'Z').map {
                            "$it - ${englishWord(it)}"
                        },
                        onBack = { selected = "Home" }
                    )

                    "বাংলা ছড়া" -> LearningPage(
                        title = "বাংলা ছড়া",
                        items = listOf(
                            "আয় আয় চাঁদ মামা",
                            "হাট্টিমাটিম টিম",
                            "খোকন খোকন ডাক পাড়ি",
                            "আম পাতা জোড়া জোড়া"
                        ),
                        onBack = { selected = "Home" }
                    )

                    "গল্পের জগৎ" -> LearningPage(
                        title = "গল্পের জগৎ",
                        items = listOf(
                            "সিংহ ও ইঁদুর",
                            "সৎ কাঠুরে",
                            "খরগোশ ও কচ্ছপ"
                        ),
                        onBack = { selected = "Home" }
                    )

                    "শেখার খেলা" -> QuizPage(
                        onBack = { selected = "Home" }
                    )

                    else -> {
                        Button(onClick = { selected = "Home" }) {
                            Text("হোমে ফিরে যাও")
                        }
                    }
                }
            }
        }
    }
}

fun englishWord(letter: Char): String {
    val words = mapOf(
        'A' to "Apple", 'B' to "Ball",
        'C' to "Cat", 'D' to "Dog",
        'E' to "Elephant", 'F' to "Fish",
        'G' to "Grapes", 'H' to "Hen",
        'I' to "Ice cream", 'J' to "Jug",
        'K' to "Kite", 'L' to "Lion",
        'M' to "Mango", 'N' to "Nest",
        'O' to "Orange", 'P' to "Parrot",
        'Q' to "Queen", 'R' to "Rabbit",
        'S' to "Sun", 'T' to "Tiger",
        'U' to "Umbrella", 'V' to "Van",
        'W' to "Watch", 'X' to "X-ray",
        'Y' to "Yak", 'Z' to "Zebra"
    )
    return words[letter] ?: ""
}

@Composable
fun LearningPage(
    title: String,
    items: List<String>,
    onBack: () -> Unit
) {
    Text(title, fontSize = 23.sp, fontWeight = FontWeight.Bold)

    Spacer(modifier = Modifier.height(10.dp))

    Button(onClick = onBack) {
        Text("⬅ ফিরে যাও")
    }

    Spacer(modifier = Modifier.height(10.dp))

    items.forEach { item ->
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFFFE5B4)
            )
        ) {
            Text(
                item,
                modifier = Modifier.padding(16.dp),
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun QuizPage(onBack: () -> Unit) {
    var answer by remember { mutableStateOf("") }
    var submitted by remember { mutableStateOf(false) }

    Column {
        Text(
            "🧠 ছোট্ট কুইজ",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            "বাংলায় আম কোন অক্ষর দিয়ে শুরু?",
            fontSize = 20.sp
        )

        listOf("অ", "আ", "ই").forEach {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        answer = it
                        submitted = false
                    }
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = answer == it,
                    onClick = {
                        answer = it
                        submitted = false
                    }
                )

                Text(it, fontSize = 20.sp)
            }
        }

        Button(onClick = { submitted = true }) {
            Text("উত্তর দেখো")
        }

        if (submitted) {
            Text(
                if (answer == "আ") "🎉 বাহ! সঠিক উত্তর!"
                else "আবার চেষ্টা করো!",
                fontSize = 20.sp
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = onBack) {
            Text("⬅ হোমে ফিরে যাও")
        }
    }
}
