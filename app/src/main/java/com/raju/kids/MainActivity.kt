package com.raju.kids

import android.os.Bundle
import android.media.MediaPlayer
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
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
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { KidsLearningApp() }
    }
}

data class Lesson(
    val emoji: String,
    val title: String,
    val subtitle: String,
    val color: Color
)

data class LearnItem(
    val letter: String,
    val word: String,
    val picture: String
)

@Composable
fun KidsLearningApp() {
    var showSplash by remember { mutableStateOf(true) }
    val context = LocalContext.current
    var ttsReady by remember { mutableStateOf(false) }

    val tts = remember {
        TextToSpeech(context) { status ->
            ttsReady = status == TextToSpeech.SUCCESS
        }
    }

    DisposableEffect(tts) {
        onDispose {
            tts.stop()
            tts.shutdown()
        }
    }

    val speak: (String, String) -> Unit = { text, language ->
        if (ttsReady) {
            tts.language =
                if (language == "bn") Locale("bn", "BD")
                else Locale.US

            tts.speak(
                text,
                TextToSpeech.QUEUE_FLUSH,
                null,
                "raju_speech"
            )
        }
    }

    if (showSplash) {
        SplashScreen { showSplash = false }
    } else {
        KidsLearningHome(speak)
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
        label = "scale"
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
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(R.drawable.raju_splash),
                contentDescription = "RAJU Kids",
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .scale(imageScale),
                contentScale = ContentScale.Fit
            )

            Text(
                "RAJU Kids Learning",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF5D4037)
            )

            Text(
                "চলো মজা করে শিখি! 🌈",
                fontSize = 20.sp
            )
        }
    }
}

@Composable
fun KidsLearningHome(speak: (String, String) -> Unit) {
    var selected by remember { mutableStateOf("Home") }

    val lessons = listOf(
        Lesson("অ", "বাংলা বর্ণমালা", "স্বরবর্ণ ও ব্যঞ্জনবর্ণ", Color(0xFFFFD6A5)),
        Lesson("🅰️", "English Alphabet", "Learn A to Z", Color(0xFFBDE0FE)),
        Lesson("🔢", "অংক", "সংখ্যা ও যোগ-বিয়োগ", Color(0xFFFFE082)),
        Lesson("🎵", "বাংলা ছড়া", "মজার ছড়া ও কবিতা", Color(0xFFCDEAC0)),
        Lesson("🎶", "English Rhymes", "Fun nursery rhymes", Color(0xFFD0F4DE)),
        Lesson("📖", "বাংলা গল্প", "সুন্দর গল্পের জগৎ", Color(0xFFFFC8DD)),
        Lesson("📚", "English Stories", "Fun stories in English", Color(0xFFFFD6E0)),
        Lesson("🧠", "কুইজ", "মজার প্রশ্ন ও উত্তর", Color(0xFFE2C6FF))
    )

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFFFFF9E8)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(14.dp)
            ) {
                Text(
                    "🦁 RAJU Kids Learning",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF5D4037)
                )

                Text("চলো মজা করে শিখি! 🌈", fontSize = 17.sp)
                Spacer(Modifier.height(12.dp))

                when (selected) {
                    "Home" -> {
                        Text(
                            "স্বাগতম ছোট্ট বন্ধু! ❤️",
                            fontSize = 21.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(12.dp))

                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            modifier = Modifier.weight(1f),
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
                                            .padding(10.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.Center
                                    ) {
                                        Text(lesson.emoji, fontSize = 38.sp)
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

                    "বাংলা বর্ণমালা" ->
                        AlphabetPage(bengaliLetters(), "bn", speak) {
                            selected = "Home"
                        }

                    "English Alphabet" ->
                        AlphabetPage(englishLetters(), "en", speak) {
                            selected = "Home"
                        }

                    "অংক" ->
                        MathPage(speak) { selected = "Home" }

                    "বাংলা ছড়া" ->
                        PoemsPage(speak) { selected = "Home" }

                    "English Rhymes" ->
                        EnglishRhymesPage(speak) { selected = "Home" }

                    "বাংলা গল্প" ->
                        StoriesPage(speak) { selected = "Home" }

                    "English Stories" ->
                        EnglishStoriesPage(speak) { selected = "Home" }

                    "কুইজ" ->
                        QuizPage { selected = "Home" }
                }
            }
        }
    }
}

fun bengaliLetters(): List<LearnItem> {
    return listOf(
        LearnItem("অ", "অজগর", "🐍"),
        LearnItem("আ", "আম", "🥭"),
        LearnItem("ই", "ইলিশ", "🐟"),
        LearnItem("ঈ", "ঈগল", "🦅"),
        LearnItem("উ", "উট", "🐪"),
        LearnItem("ঊ", "ঊষা", "🌅"),
        LearnItem("ঋ", "ঋষি", "🧘"),
        LearnItem("এ", "একতারা", "🎸"),
        LearnItem("ঐ", "ঐরাবত", "🐘"),
        LearnItem("ও", "ওল", "🥔"),
        LearnItem("ঔ", "ঔষধ", "💊"),
        LearnItem("ক", "কলা", "🍌"),
        LearnItem("খ", "খরগোশ", "🐰"),
        LearnItem("গ", "গরু", "🐄"),
        LearnItem("ঘ", "ঘড়ি", "⏰"),
        LearnItem("ঙ", "ব্যাঙ", "🐸"),
        LearnItem("চ", "চাঁদ", "🌙"),
        LearnItem("ছ", "ছাতা", "☂️"),
        LearnItem("জ", "জাহাজ", "🚢"),
        LearnItem("ঝ", "ঝুড়ি", "🧺"),
        LearnItem("ঞ", "অঞ্জলি", "🙏"),
        LearnItem("ট", "টমেটো", "🍅"),
        LearnItem("ঠ", "ঠেলাগাড়ি", "🛒"),
        LearnItem("ড", "ডাব", "🥥"),
        LearnItem("ঢ", "ঢোল", "🥁"),
        LearnItem("ণ", "বীণা", "🎻"),
        LearnItem("ত", "তরমুজ", "🍉"),
        LearnItem("থ", "থালা", "🍽️"),
        LearnItem("দ", "দোয়েল", "🐦"),
        LearnItem("ধ", "ধান", "🌾"),
        LearnItem("ন", "নৌকা", "🛶"),
        LearnItem("প", "পাখি", "🦜"),
        LearnItem("ফ", "ফুল", "🌸"),
        LearnItem("ব", "বল", "⚽"),
        LearnItem("ভ", "ভালুক", "🐻"),
        LearnItem("ম", "মাছ", "🐠"),
        LearnItem("য", "যন্ত্র", "⚙️"),
        LearnItem("র", "রথ", "🛺"),
        LearnItem("ল", "লাটিম", "🪀"),
        LearnItem("শ", "শাপলা", "🪷"),
        LearnItem("ষ", "ষাঁড়", "🐂"),
        LearnItem("স", "সাপ", "🐍"),
        LearnItem("হ", "হাতি", "🐘"),
        LearnItem("ড়", "ঘোড়া", "🐎"),
        LearnItem("ঢ়", "আষাঢ়", "🌧️"),
        LearnItem("য়", "খেয়া", "⛵")
    )
}

fun englishLetters(): List<LearnItem> {
    val words = listOf(
        "Apple" to "🍎", "Ball" to "⚽",
        "Cat" to "🐱", "Dog" to "🐶",
        "Elephant" to "🐘", "Fish" to "🐟",
        "Grapes" to "🍇", "Hen" to "🐔",
        "Ice cream" to "🍦", "Jug" to "🫖",
        "Kite" to "🪁", "Lion" to "🦁",
        "Mango" to "🥭", "Nest" to "🪺",
        "Orange" to "🍊", "Parrot" to "🦜",
        "Queen" to "👑", "Rabbit" to "🐰",
        "Sun" to "☀️", "Tiger" to "🐯",
        "Umbrella" to "☂️", "Van" to "🚐",
        "Watch" to "⌚", "Xylophone" to "🎼",
        "Yak" to "🐂", "Zebra" to "🦓"
    )

    return ('A'..'Z').mapIndexed { index, letter ->
        LearnItem(
            letter.toString(),
            words[index].first,
            words[index].second
        )
    }
}

@Composable
fun AlphabetPage(
    data: List<LearnItem>,
    language: String,
    speak: (String, String) -> Unit,
    onBack: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            if (language == "bn") "বাংলা বর্ণমালা" else "English Alphabet",
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold
        )

        Button(onClick = onBack) {
            Text("⬅ ফিরে যাও")
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(9.dp),
            horizontalArrangement = Arrangement.spacedBy(9.dp),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(data) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(135.dp)
                        .clickable {
                            speak("${item.letter}, ${item.word}", language)
                        },
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor =
                            if (language == "bn") Color(0xFFFFD6A5)
                            else Color(0xFFBDE0FE)
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(item.picture, fontSize = 31.sp)
                        Text(
                            item.letter,
                            fontSize = 29.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(item.word, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Text("🔊 শুনতে চাপ দাও", fontSize = 10.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun MathPage(
    speak: (String, String) -> Unit,
    onBack: () -> Unit
) {
    val numbers = (1..20).toList()

    Column(modifier = Modifier.fillMaxSize()) {
        Text("🔢 মজার অংক", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Button(onClick = onBack) { Text("⬅ ফিরে যাও") }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            Text("সংখ্যা শেখো: ১ থেকে ২০", fontSize = 19.sp, fontWeight = FontWeight.Bold)

            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                modifier = Modifier.height(230.dp),
                userScrollEnabled = false
            ) {
                items(numbers) { number ->
                    Card(
                        modifier = Modifier
                            .padding(4.dp)
                            .height(65.dp)
                            .clickable {
                                speak(number.toString(), "bn")
                            },
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFFFE082)
                        )
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                number.toString(),
                                fontSize = 25.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            MathExample("➕ যোগ", "১ + ১ = ২", "🍎 + 🍎 = 🍎🍎") {
                speak("এক যোগ এক সমান দুই", "bn")
            }

            MathExample("➖ বিয়োগ", "৩ - ১ = ২", "🍌🍌🍌 থেকে 🍌 বাদ দিলে 🍌🍌") {
                speak("তিন বিয়োগ এক সমান দুই", "bn")
            }

            MathExample("🔺 আকার চেনো", "বৃত্ত • বর্গ • ত্রিভুজ", "⭕  ◼️  🔺") {
                speak("বৃত্ত, বর্গ, ত্রিভুজ", "bn")
            }

            MathExample("🔢 গুনে দেখো", "এক, দুই, তিন, চার, পাঁচ", "⭐ ⭐ ⭐ ⭐ ⭐") {
                speak("এক দুই তিন চার পাঁচ", "bn")
            }
        }
    }
}

@Composable
fun MathExample(
    title: String,
    detail: String,
    pictures: String,
    onListen: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFEBC2)
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(title, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text(detail, fontSize = 19.sp)
            Text(pictures, fontSize = 25.sp)
            Button(onClick = onListen) {
                Text("🔊 শুনে শেখো")
            }
        }
    }
}

data class Poem(
    val title: String,
    val picture: String,
    val lines: String
)

@Composable
fun PoemsPage(
    speak: (String, String) -> Unit,
    onBack: () -> Unit
) {
    val poems = listOf(
        Poem(
            "ছোট্ট পাখি",
            "🐦🌳",
            "ছোট্ট পাখি ডাকে,\nসকাল হলো ঝাকে ঝাকে।\nডানা মেলে উড়ে যায়,\nনীল আকাশে গান শোনায়।"
        ),
        Poem(
            "আম গাছ",
            "🥭🌳",
            "আম গাছে আম ধরে,\nপাখি আসে ঝাঁকে ঝাঁকে।\nমিষ্টি আমের ঘ্রাণ,\nখুশিতে ভরে প্রাণ।"
        ),
        Poem(
            "বৃষ্টি পড়ে",
            "🌧️☔",
            "বৃষ্টি পড়ে টাপুর টুপুর,\nনাচে ব্যাঙের ছোট্ট নুপুর।\nকাগজ নৌকা ভাসাই জলে,\nহাসি খুশি সবার দলে।"
        ),
        Poem(
            "রঙিন প্রজাপতি",
            "🦋🌸",
            "রঙিন ডানা মেলে,\nপ্রজাপতি ফুলে খেলে।\nফুলের বনে যায়,\nসুন্দর ছবি আঁকায়।"
        ),
        Poem(
            "চাঁদ মামা",
            "🌙⭐",
            "আকাশ ভরা তারা,\nচাঁদটি কত সারা।\nমিষ্টি আলো দেয়,\nঘুমের দেশে নেয়।"
        )
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Text("🎵 বাংলা ছড়া ও কবিতা", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Button(onClick = onBack) { Text("⬅ ফিরে যাও") }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            poems.forEach { poem ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFCDEAC0)
                    ),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(poem.picture, fontSize = 40.sp)
                        Text(poem.title, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text(
                            poem.lines,
                            fontSize = 18.sp,
                            textAlign = TextAlign.Center,
                            lineHeight = 29.sp
                        )
                        Button(onClick = { speak(poem.lines, "bn") }) {
                            Text("🔊 ছড়া শোনো")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EnglishRhymesPage(
    speak: (String, String) -> Unit,
    onBack: () -> Unit
) {
    val rhymes = listOf(
        Poem(
            "Twinkle Little Star",
            "⭐🌙",
            "Twinkle, twinkle, little star,\nHow I wonder what you are!\nUp above the world so high,\nLike a diamond in the sky."
        ),
        Poem(
            "Little Bird",
            "🐦🌳",
            "Little bird up in the tree,\nSing a happy song for me.\nFlap your wings and fly so high,\nWave hello up in the sky."
        ),
        Poem(
            "Rainy Day",
            "🌧️☔",
            "Rain is falling, drip drop down,\nPuddles shining all around.\nSplash your feet and laugh with me,\nHappy as a child can be."
        )
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Text("🎶 English Rhymes", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Button(onClick = onBack) { Text("⬅ Back") }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            rhymes.forEach { rhyme ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFD0F4DE)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(rhyme.picture, fontSize = 40.sp)
                        Text(rhyme.title, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text(
                            rhyme.lines,
                            fontSize = 17.sp,
                            textAlign = TextAlign.Center,
                            lineHeight = 27.sp
                        )
                        Button(onClick = { speak(rhyme.lines, "en") }) {
                            Text("🔊 Listen")
                        }
                    }
                }
            }
        }
    }
}

data class Story(
    val title: String,
    val picture: String,
    val story: String
)

@Composable
fun StoriesPage(
    speak: (String, String) -> Unit,
    onBack: () -> Unit
) {
    val stories = listOf(
        Story(
            "সিংহ ও ইঁদুর",
            "🦁🐭🌳",
            "এক বনে একটি সিংহ ঘুমাচ্ছিল। একটি ছোট ইঁদুর তার গায়ের উপর দৌড়াতে লাগল। সিংহ রেগে গেল। ইঁদুর বলল, আমাকে ছেড়ে দিন, একদিন আপনার উপকার করব। সিংহ তাকে ছেড়ে দিল। কিছুদিন পর সিংহ জালে আটকা পড়ল। ইঁদুর এসে জাল কেটে তাকে মুক্ত করল। শিক্ষা: ছোট হলেও কাউকে অবহেলা করা উচিত নয়।"
        ),
        Story(
            "খরগোশ ও কচ্ছপ",
            "🐰🐢🏁",
            "একদিন খরগোশ কচ্ছপকে দৌড় প্রতিযোগিতায় ডাকল। খরগোশ খুব দ্রুত দৌড়াল, তারপর গাছের নিচে ঘুমিয়ে পড়ল। কচ্ছপ ধীরে ধীরে এগিয়ে চলল। শেষে কচ্ছপ আগে গন্তব্যে পৌঁছে গেল। শিক্ষা: ধৈর্য ও চেষ্টা সফলতা আনে।"
        ),
        Story(
            "সৎ কাঠুরে",
            "🧔🌳🪓",
            "একজন কাঠুরে নদীর পাশে কাঠ কাটছিল। হঠাৎ তার কুড়াল নদীতে পড়ে গেল। সে খুব দুঃখ পেল। একজন পরী এসে সোনার কুড়াল দেখাল। কাঠুরে বলল, এটি আমার নয়। পরী তার সততায় খুশি হয়ে তাকে পুরস্কার দিল। শিক্ষা: সততা একটি মহৎ গুণ।"
        )
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Text("📖 বাংলা গল্পের জগৎ", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Button(onClick = onBack) { Text("⬅ ফিরে যাও") }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            stories.forEach { story ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFFC8DD)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(story.picture, fontSize = 42.sp)
                        Text(story.title, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                        Text(story.story, fontSize = 16.sp, lineHeight = 25.sp)
                        Button(onClick = { speak(story.story, "bn") }) {
                            Text("🔊 গল্প শোনো")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EnglishStoriesPage(
    speak: (String, String) -> Unit,
    onBack: () -> Unit
) {
    val stories = listOf(
        Story(
            "The Lion and the Mouse",
            "🦁🐭",
            "One day, a little mouse ran over a sleeping lion. The lion caught the mouse. The mouse asked the lion to let him go. Later, the lion was caught in a net. The little mouse came and chewed the net. The lion was free. Moral: Kindness is never wasted."
        ),
        Story(
            "The Hare and the Tortoise",
            "🐰🐢",
            "A hare laughed at a slow tortoise. They had a race. The hare ran fast and then slept under a tree. The tortoise kept walking slowly. At last, the tortoise won the race. Moral: Slow and steady wins the race."
        ),
        Story(
            "The Helpful Little Bird",
            "🐦🌳",
            "A little bird saw a thirsty rabbit. The bird found a big leaf and filled it with water. The rabbit drank the water and smiled. They became good friends. Moral: Helping others makes us happy."
        )
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Text("📚 English Stories", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Button(onClick = onBack) { Text("⬅ Back") }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            stories.forEach { story ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFFD6E0)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(story.picture, fontSize = 42.sp)
                        Text(story.title, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text(story.story, fontSize = 16.sp, lineHeight = 25.sp)
                        Button(onClick = { speak(story.story, "en") }) {
                            Text("🔊 Listen to story")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun QuizPage(onBack: () -> Unit) {
    var answer by remember { mutableStateOf("") }
    var submitted by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Text("🧠 ছোট্ট কুইজ", fontSize = 24.sp, fontWeight = FontWeight.Bold)

        Text("আম কোন অক্ষর দিয়ে শুরু?", fontSize = 21.sp)

        listOf("অ", "আ", "ই").forEach { option ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        answer = option
                        submitted = false
                    }
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = answer == option,
                    onClick = {
                        answer = option
                        submitted = false
                    }
                )
                Text(option, fontSize = 22.sp)
            }
        }

        Button(onClick = { submitted = true }) {
            Text("উত্তর দেখো")
        }

        if (submitted) {
            Text(
                if (answer == "আ") "🎉 বাহ! সঠিক উত্তর!"
                else "আবার চেষ্টা করো! ❤️",
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(12.dp))

        Button(onClick = onBack) {
            Text("⬅ হোমে ফিরে যাও")
        }
    }
}
