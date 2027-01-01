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
import android.graphics.Movie
import android.os.SystemClock
import android.view.View
import androidx.compose.ui.viewinterop.AndroidView

private val Cream = Color(0xFFFFF8E8)
private val Brown = Color(0xFF5D4037)
private val Purple = Color(0xFF8E63CE)
private val Blue = Color(0xFF65B7E8)
private val Green = Color(0xFF65BD8A)
private val Pink = Color(0xFFF28DB4)
private val Orange = Color(0xFFFFB45F)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            KidsLearningApp()
        }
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

data class Poem(
    val title: String,
    val picture: String,
    val lines: String
)

data class Story(
    val title: String,
    val picture: String,
    val story: String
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
        if (text.isBlank()) {
            tts.stop()
        } else if (ttsReady) {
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

    MaterialTheme {
        if (showSplash) {
            SplashScreen {
                showSplash = false
            }
        } else {
            KidsLearningHome(speak)
        }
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
            .background(Cream),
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
                fontSize = 29.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Brown
            )

            Text(
                "চলো মজা করে শিখি! 🌈",
                fontSize = 21.sp
            )
        }
    }
}
@Composable
fun KidsLearningHome(
    speak: (String, String) -> Unit
) {
    val context = LocalContext.current
    var selected by remember { mutableStateOf("Home") }
    var animalPlayer by remember { mutableStateOf<MediaPlayer?>(null) }

    val lessons = listOf(
        Lesson("অ", "বাংলা বর্ণমালা", "স্বরবর্ণ ও ব্যঞ্জনবর্ণ", Color(0xFFFFD6A5)),
        Lesson("🅰️", "English Alphabet", "Learn A to Z", Color(0xFFBDE0FE)),
        Lesson("✏️", "লেখা শিখি", "হাতের লেখা অনুশীলন", Color(0xFFCDEAC0)),
        Lesson("🎙", "ভয়েস রেকর্ড", "নিজের কণ্ঠ দিন", Color(0xFFFFE082)),
        Lesson("🔢", "অংক", "সংখ্যা ও যোগ-বিয়োগ", Color(0xFFFFE082)),
        Lesson("🎵", "বাংলা ছড়া", "মজার ছড়া ও কবিতা", Color(0xFFCDEAC0)),
        Lesson("🎶", "English Rhymes", "Fun nursery rhymes", Color(0xFFD0F4DE)),
        Lesson("📖", "বাংলা গল্প", "সুন্দর গল্পের জগৎ", Color(0xFFFFC8DD)),
        Lesson("📚", "English Stories", "Fun stories in English", Color(0xFFFFD6E0)),
        Lesson("🧠", "কুইজ", "মজার প্রশ্ন ও উত্তর", Color(0xFFE2C6FF)),
        Lesson("🐾", "প্রাণী পরিচিতি", "প্রাণীদের নাম ও ডাক শিখি", Color(0xFFD8F4CB))
    )

    fun playAnimal(soundId: Int) {
        animalPlayer?.release()
        animalPlayer = MediaPlayer.create(context, soundId)
        animalPlayer?.setOnCompletionListener {
            it.release()
            animalPlayer = null
        }
        animalPlayer?.start()
    }

    DisposableEffect(Unit) {
        onDispose {
            animalPlayer?.release()
            animalPlayer = null
        }
    }

    DisposableEffect(selected) {
        var musicPlayer: MediaPlayer? = null

        if (selected == "Home") {
            musicPlayer = MediaPlayer.create(context, R.raw.kids_background)
            musicPlayer?.isLooping = true
            musicPlayer?.setVolume(0.18f, 0.18f)
            musicPlayer?.start()
        }

        onDispose {
            musicPlayer?.let {
                if (it.isPlaying) it.stop()
                it.release()
            }
        }
    }

    LaunchedEffect(selected) {
        if (selected == "Home") {
            val sounds = listOf(
                R.raw.bird,
                R.raw.cat,
                R.raw.elephant,
                R.raw.lion
            )
            var index = 0

            while (true) {
                delay(12000)
                if (selected == "Home") {
                    playAnimal(sounds[index])
                    index = (index + 1) % sounds.size
                }
            }
        } else {
            animalPlayer?.release()
            animalPlayer = null
        }
    }

    val movement = rememberInfiniteTransition(label = "children_scene")

    val childOneY by movement.animateFloat(
        -5f, 7f,
        infiniteRepeatable(tween(850), RepeatMode.Reverse),
        label = "child_one"
    )

    val childTwoY by movement.animateFloat(
        7f, -7f,
        infiniteRepeatable(tween(1050), RepeatMode.Reverse),
        label = "child_two"
    )

    val childThreeY by movement.animateFloat(
        -7f, 5f,
        infiniteRepeatable(tween(950), RepeatMode.Reverse),
        label = "child_three"
    )

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Cream
    ) {
        if (selected == "Home") {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            "RAJU Kids Learning",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Brown
                        )
                        Text(
                            "চলো মজা করে শিখি! 🌈",
                            fontSize = 12.sp,
                            color = Brown
                        )
                    }

                    Text(
                        "হ্যালো ছোট্ট বন্ধু! ❤️",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Brown
                    )
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 7.dp),
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFB8E9FF)
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "🌈 বর্ণ ও সংখ্যার খেলার জগৎ",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Brown
                        )





                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 8.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            listOf("১", "২", "৩", "৪", "৫", "৬", "৭")
                                .forEachIndexed { i, item ->
                                    AnimatedPlayEmoji(
                                        item,
                                        listOf(Orange, Pink, Green, Purple, Blue, Orange, Pink)[i]
                                    ) {
                                        speak(item, "bn")
                                    }
                                }
                        }



             AndroidView(
    factory = { context ->
        GifMovieView(
            context,
            R.raw.raju_kids_home_animation
        )
    },
    modifier = Modifier
        .fillMaxWidth()
        .height(240.dp)
        .padding(top = 7.dp)
)

                        Text(
                            "🎉 চলো সবাই মিলে শিখি ও খেলি!",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Brown
                        )
                    }
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 7.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFD8F4CB)
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "🐾 প্রাণীদের আনন্দের মেলা",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Brown
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 12.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            AnimatedPlayEmoji("🐦", Blue) {
                                playAnimal(R.raw.bird)
                            }
                            AnimatedPlayEmoji("🐱", Pink) {
                                playAnimal(R.raw.cat)
                            }
                            AnimatedPlayEmoji("🐘", Green) {
                                playAnimal(R.raw.elephant)
                            }
                            AnimatedPlayEmoji("🦁", Orange) {
                                playAnimal(R.raw.lion)
                            }
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 12.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            AnimatedPlayEmoji("🐰", Pink) {
                                speak("খরগোশ", "bn")
                            }
                            AnimatedPlayEmoji("🦋", Purple) {
                                speak("প্রজাপতি", "bn")
                            }
                            AnimatedPlayEmoji("🐵", Orange) {
                                speak("বানর", "bn")
                            }
                            AnimatedPlayEmoji("🐢", Green) {
                                speak("কচ্ছপ", "bn")
                            }
                        }

                        Text(
                            "প্রাণীদের টাচ করো, তাদের ডাক শোনো! 🔊",
                            fontSize = 12.sp,
                            color = Brown,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                }

                Text(
                    "📚 কী শিখতে চাও?",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Brown,
                    modifier = Modifier.padding(vertical = 8.dp)
                )

                lessons.chunked(2).forEach { rowLessons ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        rowLessons.forEach { lesson ->
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(92.dp)
                                    .clickable {
                                        animalPlayer?.release()
                                        animalPlayer = null
                                        selected = lesson.title
                                    },
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = lesson.color
                                ),
                                elevation = CardDefaults.cardElevation(3.dp)
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(5.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Text(lesson.emoji, fontSize = 25.sp)
                                    Text(
                                        lesson.title,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        textAlign = TextAlign.Center,
                                        color = Brown
                                    )
                                    Text(
                                        lesson.subtitle,
                                        fontSize = 9.sp,
                                        textAlign = TextAlign.Center,
                                        color = Brown
                                    )
                                }
                            }
                        }
                    }
                }

                Text(
                    "Feel the Music… See the Magic… 🌈",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 14.dp),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Purple,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            when (selected) {
                "বাংলা বর্ণমালা" ->
                    BengaliAlphabetPage(speak) {
                        selected = "Home"
                    }

                "English Alphabet" ->
                    AlphabetPage(englishLetters(), speak) {
                        selected = "Home"
                    }

                "ভয়েস রেকর্ড" ->
                    RecordPage { selected = "Home" }

                "লেখা শিখি" ->
                    WritePage { selected = "Home" }

                "অংক" ->
                    MathPage(speak) {
                        selected = "Home"
                    }

                "বাংলা ছড়া" ->
                    PoemsPage(speak) {
                        selected = "Home"
                    }

                "English Rhymes" ->
                    EnglishRhymesPage(speak) {
                        selected = "Home"
                    }

                "বাংলা গল্প" ->
                    StoriesPage(speak) {
                        selected = "Home"
                    }

                "English Stories" ->
                    EnglishStoriesPage(speak) {
                        selected = "Home"
                    }

                "কুইজ" ->
                    QuizPage {
                        selected = "Home"
                    }
                                    "প্রাণী পরিচিতি" ->
                    AnimalIntroductionPage(speak) {
                        selected = "Home"
                    }
            }
        }
    }
}
@Composable
private fun AnimatedPlayEmoji(
    emoji: String,
    color: Color,
    onClick: () -> Unit
) {
    val animation = rememberInfiniteTransition(label = "play_item")

    val movement by animation.animateFloat(
        initialValue = -5f,
        targetValue = 5f,
        animationSpec = infiniteRepeatable(
            animation = tween(650, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "movement"
    )

    val scale by animation.animateFloat(
        initialValue = 0.90f,
        targetValue = 1.12f,
        animationSpec = infiniteRepeatable(
            animation = tween(800),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    Box(
        modifier = Modifier
            .offset(y = movement.dp)
            .scale(scale)
            .size(39.dp)
            .background(color, RoundedCornerShape(13.dp))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            emoji,
            fontSize = 21.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White
        )
    }
}

@Composable
fun AnimalSoundCard(
    emoji: String,
    name: String,
    color: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(83.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(17.dp),
        colors = CardDefaults.cardColors(
            containerColor = color
        ),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(emoji, fontSize = 29.sp)
            Text(
                name,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = Brown
            )
        }
    }
}

@Composable
fun PageHeader(
    title: String,
    subtitle: String,
    color: Color,
    onBack: () -> Unit
) {
    Column {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp, bottom = 10.dp),
            shape = RoundedCornerShape(23.dp),
            colors = CardDefaults.cardColors(
                containerColor = color
            )
        ) {
            Column(Modifier.padding(15.dp)) {
                Text(
                    title,
                    fontSize = 23.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Brown
                )
                Text(
                    subtitle,
                    fontSize = 14.sp,
                    color = Brown
                )
            }
        }

        OutlinedButton(
            onClick = onBack,
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Brown
            )
        ) {
            Text("⬅ হোমে ফিরে যাও")
        }

        Spacer(Modifier.height(8.dp))
    }
}

@Composable
fun AlphabetPage(
    data: List<LearnItem>,
    speak: (String, String) -> Unit,
    onBack: () -> Unit
) {
    var opened by remember { mutableStateOf(-1) }
    if (opened >= 0) {
        EnglishDetailPage(
            data[opened], speak,
            onBack = { opened = -1 },
            onPrevious = { if (opened > 0) opened-- },
            onNext = { if (opened < data.lastIndex) opened++ }
        )
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF07133D))
            .padding(horizontal = 8.dp)
    ) {
        PageHeader(
            "🌈 ENGLISH ALPHABET",
            "Tap any letter to hear its pronunciation.",
            Color(0xFF8E63CE),
            onBack
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(7.dp),
            horizontalArrangement = Arrangement.spacedBy(7.dp),
            contentPadding = PaddingValues(bottom = 8.dp)
        ) {
            items(data) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(72.dp)
                        .clickable { opened = data.indexOf(item) },
                    shape = RoundedCornerShape(13.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF14265B)
                    ),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Image(
                        painter = painterResource(
                            englishImage(item.letter)
                        ),
                        contentDescription =
                            "${item.letter} for ${item.word}",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Fit
                    )
                }
            }
        }
    }
}

fun englishImage(letter: String): Int {
    return when (letter) {
        "A" -> R.drawable.a_apple
        "B" -> R.drawable.b_ball
        "C" -> R.drawable.c_cat
        "D" -> R.drawable.d_dog
        "E" -> R.drawable.e_elephant
        "F" -> R.drawable.f_fish
        "G" -> R.drawable.g_grapes
        "H" -> R.drawable.h_house
        "I" -> R.drawable.i_ice_cream
        "J" -> R.drawable.j_juice
        "K" -> R.drawable.k_kite
        "L" -> R.drawable.l_lion
        "M" -> R.drawable.m_mango
        "N" -> R.drawable.n_nest
        "O" -> R.drawable.o_orange
        "P" -> R.drawable.p_penguin
        "Q" -> R.drawable.q_queen
        "R" -> R.drawable.r_rose
        "S" -> R.drawable.s_sun
        "T" -> R.drawable.t_tree
        "U" -> R.drawable.u_umbrella
        "V" -> R.drawable.v_van
        "W" -> R.drawable.w_watch
        "X" -> R.drawable.x_xylophone
        "Y" -> R.drawable.y_yacht
        "Z" -> R.drawable.z_zebra
        else -> R.drawable.a_apple
    }
}

fun englishLetters(): List<LearnItem> {
    val words = listOf(
        "Apple", "Ball", "Cat", "Dog",
        "Elephant", "Fish", "Grapes", "House",
        "Ice Cream", "Juice", "Kite", "Lion",
        "Mango", "Nest", "Orange", "Penguin",
        "Queen", "Rose", "Sun", "Tree",
        "Umbrella", "Van", "Watch", "Xylophone",
        "Yacht", "Zebra"
    )

    return ('A'..'Z').mapIndexed { index, letter ->
        LearnItem(letter.toString(), words[index], "")
    }
}

@Composable
fun MathPage(
    speak: (String, String) -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 8.dp)
    ) {
        PageHeader(
            "🔢 মজার অংক",
            "সংখ্যা গুনি, যোগ-বিয়োগ শিখি!",
            Color(0xFFFFE082),
            onBack
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            SectionTitle("১ থেকে ২০ পর্যন্ত সংখ্যা")

            MathExample(
                "🔢 সংখ্যা গুনি",
                "এক, দুই, তিন, চার, পাঁচ, ছয়, সাত, আট, নয়, দশ",
                "1️⃣ 2️⃣ 3️⃣ 4️⃣ 5️⃣ 6️⃣ 7️⃣ 8️⃣ 9️⃣ 🔟",
                Color(0xFFFFE082)
            ) {
                speak(
                    "এক দুই তিন চার পাঁচ ছয় সাত আট নয় দশ",
                    "bn"
                )
            }

            MathExample(
                "➕ যোগ করি",
                "২ + ৩ = ৫",
                "🍎🍎 + 🍎🍎🍎 = 🍎🍎🍎🍎🍎",
                Color(0xFFCDEAC0)
            ) {
                speak("দুই যোগ তিন সমান পাঁচ", "bn")
            }

            MathExample(
                "➖ বিয়োগ করি",
                "৫ - ২ = ৩",
                "⭐ ⭐ ⭐ ⭐ ⭐ থেকে ⭐ ⭐ বাদ দিলে ⭐ ⭐ ⭐",
                Color(0xFFBDE0FE)
            ) {
                speak("পাঁচ থেকে দুই বাদ দিলে তিন", "bn")
            }

            MathExample(
                "🔺 আকার চিনে নিই",
                "বৃত্ত, ত্রিভুজ, বর্গ",
                "🔴  🔺  🟦",
                Color(0xFFFFD6E0)
            ) {
                speak("বৃত্ত, ত্রিভুজ, বর্গ", "bn")
            }

            MathExample(
                "⭐ গুনে দেখি",
                "এক, দুই, তিন, চার, পাঁচ",
                "⭐ ⭐ ⭐ ⭐ ⭐",
                Color(0xFFFFC8DD)
            ) {
                speak("এক দুই তিন চার পাঁচ", "bn")
            }
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        title,
        fontSize = 20.sp,
        fontWeight = FontWeight.ExtraBold,
        color = Brown,
        modifier = Modifier.padding(vertical = 9.dp)
    )
}

@Composable
fun MathExample(
    title: String,
    detail: String,
    pictures: String,
    color: Color,
    onListen: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp),
        shape = RoundedCornerShape(23.dp),
        colors = CardDefaults.cardColors(
            containerColor = color
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                title,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )
            Text(detail, fontSize = 19.sp)
            Text(pictures, fontSize = 26.sp)

            Button(
                onClick = onListen,
                shape = RoundedCornerShape(18.dp)
            ) {
                Text("🔊 শুনে শেখো")
            }
        }
    }
}

@Composable
fun PoemsPage(
    speak: (String, String) -> Unit,
    onBack: () -> Unit
) {
    val poems = listOf(
        Poem(
            "ছোট্ট পাখি",
            "🐦🌳",
            "ছোট্ট পাখি ডাকে,\nসকাল হলো ঝাঁকে ঝাঁকে।\nডানা মেলে উড়ে যায়,\nনীল আকাশে গান শোনায়।"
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

    PoemLibraryPage(
        title = "🎵 বাংলা কবিতা ও ছড়া",
        subtitle = "পছন্দের কবিতার নাম টাচ করো",
        poems = poems,
        language = "bn",
        tts = speak,
        onBack = onBack
    )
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

    PoemLibraryPage(
        title = "🎶 English Rhymes",
        subtitle = "Tap a rhyme name to listen",
        poems = rhymes,
        language = "en",
        tts = speak,
        onBack = onBack
    )
}

@Composable
fun PoemLibraryPage(
    title: String,
    subtitle: String,
    poems: List<Poem>,
    language: String,
    tts: (String, String) -> Unit,
    onBack: () -> Unit
) {
    var selectedPoem by remember {
        mutableStateOf<Poem?>(null)
    }

    val current = selectedPoem

    // নিজের রেকর্ড করা কণ্ঠ থাকলে সেটি, না থাকলে ফোনের কণ্ঠ
    val context = androidx.compose.ui.platform.LocalContext.current
    val player = remember { android.media.MediaPlayer() }
    androidx.compose.runtime.DisposableEffect(Unit) { onDispose { player.release() } }
    var recording by remember { mutableStateOf(false) }

    fun voiceKey(poem: Poem) = "poem_${language}_${poems.indexOf(poem) + 1}"

    fun speak(text: String, lang: String) {
        player.reset()
        tts("", lang)
        if (text.isEmpty()) return
        val own = selectedPoem?.let { voiceFile(context, voiceKey(it)) }
        if (own != null && own.exists()) {
            try {
                player.setDataSource(own.absolutePath)
                player.prepare()
                player.start()
            } catch (e: Exception) {
                tts(text, lang)
            }
        } else {
            tts(text, lang)
        }
    }

    if (recording && current != null) {
        RecordDialog(current.title, voiceKey(current)) { recording = false }
    }

    LaunchedEffect(current?.title) {
        if (current != null) {
            delay(800)
            speak(current.lines, language)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        PageHeader(
            if (current == null) title else current.title,
            if (current == null) subtitle else "শোনো এবং আনন্দ করে শেখো",
            Color(0xFFCDEAC0)
        ) {
            if (current != null) {
                speak("", language)
                selectedPoem = null
            } else {
                speak("", language)
                onBack()
            }
        }

        if (current == null) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                poems.forEach { poem ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .clickable {
                                speak("", language)
                                selectedPoem = poem
                            },
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFFFE8B6)
                        ),
                        elevation = CardDefaults.cardElevation(3.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                poem.picture,
                                fontSize = 30.sp
                            )

                            Spacer(Modifier.width(16.dp))

                            Text(
                                poem.title,
                                modifier = Modifier.weight(1f),
                                fontSize = 21.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Brown
                            )

                            Text("▶️", fontSize = 25.sp)
                        }
                    }
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(current.picture, fontSize = 65.sp)

                Text(
                    current.title,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Brown
                )

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 15.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFFE8B6)
                    )
                ) {
                    Text(
                        current.lines,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(25.dp),
                        fontSize = 23.sp,
                        lineHeight = 38.sp,
                        textAlign = TextAlign.Center,
                        color = Brown
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = {
                            speak("", language)
                        }
                    ) {
                        Text("⏹ থামাও")
                    }

                    Button(
                        onClick = {
                            speak(current.lines, language)
                        }
                    ) {
                        Text("🔊 আবার শোনো")
                    }
                }

                OutlinedButton(
                    onClick = {
                        speak("", language)
                        recording = true
                    }
                ) {
                    Text("🎙 নিজের কণ্ঠে রেকর্ড")
                }
            }
        }
    }
}

@Composable
fun ContentCard(
    picture: String,
    title: String,
    text: String,
    color: Color,
    buttonText: String,
    onListen: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = color
        ),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(picture, fontSize = 43.sp)

            Text(
                title,
                fontSize = 21.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Brown
            )

            Spacer(Modifier.height(7.dp))

            Text(
                text,
                fontSize = 17.sp,
                textAlign = TextAlign.Center,
                lineHeight = 27.sp,
                color = Brown
            )

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = onListen,
                shape = RoundedCornerShape(18.dp)
            ) {
                Text(buttonText)
            }
        }
    }
}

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

    Column(Modifier.fillMaxSize()) {
        PageHeader(
            "📖 বাংলা গল্পের জগৎ",
            "গল্প পড়ি, ভালো কথা শিখি!",
            Color(0xFFFFC8DD),
            onBack
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            stories.forEach { story ->
                ContentCard(
                    story.picture,
                    story.title,
                    story.story,
                    Color(0xFFFFC8DD),
                    "🔊 গল্প শোনো"
                ) {
                    speak(story.story, "bn")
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

    Column(Modifier.fillMaxSize()) {
        PageHeader(
            "📚 English Stories",
            "Enjoy stories and learn good things!",
            Color(0xFFFFD6E0),
            onBack
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            stories.forEach { story ->
                ContentCard(
                    story.picture,
                    story.title,
                    story.story,
                    Color(0xFFFFD6E0),
                    "🔊 Listen to story"
                ) {
                    speak(story.story, "en")
                }
            }
        }
    }
}

@Composable
fun QuizPage(onBack: () -> Unit) {
    var answer by remember {
        mutableStateOf("")
    }

    var submitted by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        PageHeader(
            "🧠 ছোট্ট কুইজ",
            "সঠিক উত্তর দিয়ে তারকা জিতে নাও!",
            Color(0xFFE2C6FF),
            onBack
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 20.dp)
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                shape = RoundedCornerShape(25.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFE2C6FF)
                )
            ) {
                Column(
                    modifier = Modifier.padding(18.dp)
                ) {
                    Text("🌟 প্রশ্ন ১", fontSize = 17.sp)

                    Text(
                        "আম কোন অক্ষর দিয়ে শুরু?",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Brown
                    )

                    Spacer(Modifier.height(12.dp))

                    listOf("অ", "আ", "ই").forEach { option ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 5.dp)
                                .clickable {
                                    answer = option
                                    submitted = false
                                },
                            shape = RoundedCornerShape(17.dp),
                            colors = CardDefaults.cardColors(
                                containerColor =
                                    if (answer == option)
                                        Color(0xFFFFDFA8)
                                    else
                                        Color.White
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(9.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = answer == option,
                                    onClick = {
                                        answer = option
                                        submitted = false
                                    }
                                )

                                Text(
                                    option,
                                    fontSize = 24.sp
                                )
                            }
                        }
                    }

                    Button(
                        onClick = {
                            submitted = true
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp)
                    ) {
                        Text("উত্তর দেখো ⭐")
                    }

                    if (submitted) {
                        Text(
                            if (answer == "আ")
                                "🎉 বাহ! সঠিক উত্তর!"
                            else
                                "আবার চেষ্টা করো! ❤️",
                            fontSize = 21.sp,
                            fontWeight = FontWeight.Bold,
                            color = Brown
                        )
                    }

                    Spacer(Modifier.height(30.dp))

                    Text(
                        "🌈 আরও নতুন কুইজ আসছে!",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Brown
                    )

                    Spacer(Modifier.height(30.dp))
                }
            }
        }
    }
}
class GifMovieView(
    context: android.content.Context,
    resourceId: Int
) : View(context) {

    private val movie: Movie? = try {
        Movie.decodeStream(
            resources.openRawResource(resourceId)
        )
    } catch (e: Exception) {
        null
    }

    private val startTime = SystemClock.uptimeMillis()

    init {
        setLayerType(View.LAYER_TYPE_SOFTWARE, null)
        setBackgroundColor(android.graphics.Color.TRANSPARENT)
    }

    override fun onDraw(canvas: android.graphics.Canvas) {
        super.onDraw(canvas)

        val gif = movie ?: return

        val duration = gif.duration().coerceAtLeast(1)
        val elapsed = (
            (SystemClock.uptimeMillis() - startTime) % duration
        ).toInt()

        gif.setTime(elapsed)

        val gifWidth = gif.width().toFloat()
        val gifHeight = gif.height().toFloat()

        if (gifWidth > 0f && gifHeight > 0f) {
            val margin = 20f

            val availableWidth = (width - margin * 2).coerceAtLeast(1f)
            val availableHeight = (height - margin * 2).coerceAtLeast(1f)

            val scale = minOf(
                availableWidth / gifWidth,
                availableHeight / gifHeight
            )

            val left = (width - gifWidth * scale) / 2f
            val top = (height - gifHeight * scale) / 2f

            canvas.save()
            canvas.translate(left, top)
            canvas.scale(scale, scale)
            gif.draw(canvas, 0f, 0f)
            canvas.restore()
        }

        postInvalidateOnAnimation()
    }
}
  
@Composable
fun AnimalIntroductionPage(
    speak: (String, String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var player by remember { mutableStateOf<MediaPlayer?>(null) }

    val animals = listOf(
        Triple("পাখি 🐦", R.raw.bird, true),
        Triple("বিড়াল 🐱", R.raw.cat, true),
        Triple("হাতি 🐘", R.raw.elephant, true),
        Triple("সিংহ 🦁", R.raw.lion, true),
        Triple("গরু 🐄", R.raw.voice_animal_cow, false),
        Triple("কাক 🐦", R.raw.voice_animal_crow, false),
        Triple("কুকুর 🐕", R.raw.voice_animal_dog, false),
        Triple("ব্যাঙ 🐸", R.raw.voice_animal_frog, false),
        Triple("মুরগি 🐔", R.raw.voice_animal_hen, false),
        Triple("শূকর 🐷", R.raw.voice_animal_pig, false),
        Triple("মোরগ 🐓", R.raw.voice_animal_rooster, false),
        Triple("ভেড়া 🐑", R.raw.voice_animal_sheep, false)
    )

    DisposableEffect(Unit) {
        onDispose {
            player?.release()
            player = null
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream)
            .verticalScroll(rememberScrollState())
            .padding(14.dp)
    ) {
        Text(
            text = "🐾 প্রাণীদের পরিচয়",
            fontSize = 28.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Brown
        )

        Spacer(Modifier.height(6.dp))

        Text(
            text = "ছবি দেখে প্রাণী চেনো, নাম বলো আর ডাক শোনো!",
            fontSize = 15.sp,
            color = Purple
        )

        Spacer(Modifier.height(18.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFFFE6A7)
            )
        ) {
            Column(Modifier.padding(15.dp)) {
                Text(
                    "🎧 মজার প্রাণী শেখার ঘর",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = Brown
                )
                Text(
                    "প্রতিটি প্রাণীর নিচের বোতামে টাচ করো।",
                    fontSize = 14.sp,
                    color = Brown
                )
            }
        }

        Spacer(Modifier.height(14.dp))

        animals.chunked(2).forEach { animalRow ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                animalRow.forEach { animal ->
                    val animalImage = when (animal.first.substringBefore(" ")) {
                        "পাখি" -> R.drawable.english_p_parrot
                        "বিড়াল" -> R.drawable.c_cat
                        "হাতি" -> R.drawable.e_elephant
                        "সিংহ" -> R.drawable.l_lion
                        "গরু" -> R.drawable.cow
                        "কাক" -> R.drawable.crow
                        "কুকুর" -> R.drawable.d_dog
                        "ব্যাঙ" -> R.drawable.frog
                        "মুরগি" -> R.drawable.english_h_hen
                        "শূকর" -> R.drawable.pig
                        "মোরগ" -> R.drawable.rooster
                        "ভেড়া" -> R.drawable.sheep
                        else -> 0
                    }

                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .padding(vertical = 5.dp),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 4.dp
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            if (animalImage != 0) {
                                Image(
                                    painter = painterResource(id = animalImage),
                                    contentDescription = animal.first,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(112.dp),
                                    contentScale = ContentScale.Fit
                                )
                            }

                            Spacer(Modifier.height(8.dp))

                            Text(
                                text = animal.first,
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold,
                                color = Brown
                            )

                            Spacer(Modifier.height(8.dp))

                            Button(
                                onClick = {
                                    player?.release()
                                    player = null

                                    val name =
                                        animal.first.substringBefore(" ")

                                    speak(name, "bn")

                                    player = MediaPlayer.create(
                                        context,
                                        animal.second
                                    )

                                    player?.setOnCompletionListener {
                                        it.release()
                                        player = null
                                    }

                                    player?.start()
                                },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Purple
                                )
                            ) {
                                Text(
                                    if (animal.third) "🔊 আসল ডাক"
                                    else "🔊 নাম শুনো",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                if (animalRow.size == 1) {
                    Spacer(Modifier.weight(1f))
                }
            }
        }

        Spacer(Modifier.height(18.dp))

        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                "⬅ ফিরে যাও",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
