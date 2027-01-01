
package com.raju.kids

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class BanglaLesson(
    val letter: String,
    val word: String,
    val picture: String,
    val rhyme: String
)

val vowelLessons = listOf(
    BanglaLesson("অ", "অজগর", "🐍", "অজগরটি ওই আসছে তেড়ে।"),
    BanglaLesson("আ", "আম", "🥭", "আমটি আমি খাবো পেড়ে।"),
    BanglaLesson("ই", "ইঁদুর", "🐭", "ইঁদুর ছোটে গর্তের ভিতর।"),
    BanglaLesson("ঈ", "ঈগল", "🦅", "ঈগল উড়ে আকাশে বিহ্বল।"),
    BanglaLesson("উ", "উট", "🐪", "উট চলে মরুভূমির পথ।"),
    BanglaLesson("ঊ", "ঊষা", "🌅", "ভোরের আলো কী যে খুশি!"),
    BanglaLesson("ঋ", "ঋষি", "🧘", "ঋষি বসে ধ্যান করেন হাসি।"),
    BanglaLesson("এ", "একতারা", "🎸", "একতারা বাজে সুরের ধারা।"),
    BanglaLesson("ঐ", "ঐরাবত", "🐘", "হাতির মতো বিশাল সে কত!"),
    BanglaLesson("ও", "ওল", "🥔", "ওল দিয়ে রান্না হয় ঝোল।"),
    BanglaLesson("ঔ", "ঔষধ", "💊", "অসুখ হলে খেতে হয় ঔষধ।")
)

val consonantLessons = listOf(
    BanglaLesson("ক", "কলা", "🍌", "কলা খেতে ভালো লাগে।"),
    BanglaLesson("খ", "খরগোশ", "🐰", "খরগোশ ছোটে ফটাফট।"),
    BanglaLesson("গ", "গরু", "🐄", "গরু আমাদের দেয় দুধ।"),
    BanglaLesson("ঘ", "ঘুড়ি", "🪁", "ঘুড়ি উড়ে আকাশ জুড়ি।"),
    BanglaLesson("ঙ", "ব্যাঙ", "🐸", "ব্যাঙ ডাকে ঘ্যাঙর ঘ্যাঙ।"),
    BanglaLesson("চ", "চড়ুই", "🐦", "চড়ুই পাখি উড়ে যায়।"),
    BanglaLesson("ছ", "ছাতা", "☂️", "বৃষ্টি এলে ছাতা মাথায়।"),
    BanglaLesson("জ", "জাহাজ", "🚢", "জাহাজ চলে নদীর মাঝে।"),
    BanglaLesson("ঝ", "ঝিনুক", "🐚", "ঝিনুক থাকে সাগরের বুকে।"),
    BanglaLesson("ঞ", "অঞ্জনা", "🌼", "অঞ্জনা হাসে মিষ্টি মুখে।"),
    BanglaLesson("ট", "টমেটো", "🍅", "লাল টমেটো খেতে মজার।"),
    BanglaLesson("ঠ", "ঠেলাগাড়ি", "🛒", "ঠেলাগাড়ি চলে ধীরে ধীরে।"),
    BanglaLesson("ড", "ডাব", "🥥", "ডাবের পানি মিষ্টি স্বাদ।"),
    BanglaLesson("ঢ", "ঢোল", "🥁", "ঢোল বাজে ঢাকঢোল।"),
    BanglaLesson("ণ", "হরিণ", "🦌", "হরিণ ছোটে বনের ভিতর।"),
    BanglaLesson("ত", "তাল", "🌴", "তাল পাকে গরমকালে।"),
    BanglaLesson("থ", "থালা", "🍽️", "থালায় ভাত খাই আমরা।"),
    BanglaLesson("দ", "দোয়েল", "🐦", "দোয়েল পাখি গায় যে গান।"),
    BanglaLesson("ধ", "ধান", "🌾", "ধান থেকে হয় সোনার ধান।"),
    BanglaLesson("ন", "নৌকা", "🛶", "নৌকা চলে নদীর বুকে।"),
    BanglaLesson("প", "পাখি", "🦜", "পাখি গায় মধুর গান।"),
    BanglaLesson("ফ", "ফুল", "🌸", "ফুল ফোটে বাগানে।"),
    BanglaLesson("ব", "বাঘ", "⚽", "বাঘ থাকে বনের মাঝে।"),
    BanglaLesson("ভ", "ভাল্লুক", "🐻", "ভাল্লুক নাচে হেলেদুলে।"),
    BanglaLesson("ম", "ময়ূর", "🐟", "ময়ূর পেখম মেলে নাচে।"),
    BanglaLesson("য", "যাঁতা", "🌊", "যাঁতা ঘোরে হাতের জোরে।"),
    BanglaLesson("র", "রাজহাঁস", "🦢", "রাজহাঁসের গলাটি সাদা।"),
    BanglaLesson("ল", "লাটিম", "🪀", "লাটিম ঘোরে বনবন।"),
    BanglaLesson("শ", "শাপলা", "🪷", "শাপলা ফোটে দিঘির জলে।"),
    BanglaLesson("ষ", "ষাঁড়", "🐂", "ষাঁড় আসে রেগে মেগে।"),
    BanglaLesson("স", "সিংহ", "🐍", "সিংহ হলো বনের রাজা।"),
    BanglaLesson("হ", "হাতি", "🐘", "হাতি চলে হেলেদুলে।"),
    BanglaLesson("ড়", "ঘোড়া", "🐎", "ঘোড়া ছুটে মাঠের ধারে।"),
    BanglaLesson("ঢ়", "আষাঢ়", "🌧️", "আষাঢ় মাসে বৃষ্টি ঝরে।"),
    BanglaLesson("য়", "ময়ূর", "🦚", "ময়ূর নাচে পেখম মেলে।"),
    BanglaLesson("ৎ", "মৎস্য", "🐠", "মৎস্য ধরে জাল ফেলে।"),
    BanglaLesson("ং", "ফড়িং", "🦁", "ফড়িং ওড়ে আপন মনে।"),
    BanglaLesson("ঃ", "দুঃখ", "😢", "দুঃখ ভুলে হাসো সবাই।"),
    BanglaLesson("ঁ", "চাঁদ", "🌙", "চাঁদ ওঠে রাতের আকাশে।")
)

@Composable
fun BengaliAlphabetPage(
    speak: (String, String) -> Unit,
    onBack: () -> Unit
) {
    var section by remember { mutableStateOf("menu") }

    when (section) {
        "vowels" -> BanglaCollectionPage(
            title = "বাংলা স্বরবর্ণ",
            subtitle = "স্বরবর্ণ শেখো, ছবি দেখো, ছড়া শোনো!",
            lessons = vowelLessons,
            speak = speak,
            onBack = { section = "menu" }
        )

        "consonants" -> BanglaCollectionPage(
            title = "বাংলা ব্যঞ্জনবর্ণ",
            subtitle = "সব ব্যঞ্জনবর্ণ একসাথে শেখো!",
            lessons = consonantLessons,
            speak = speak,
            onBack = { section = "menu" }
        )

        else -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0xFF9BE7D8), Color(0xFFFFE8A8))
                        )
                    )
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "বাংলা বর্ণমালা",
                        fontSize = 29.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF4E342E)
                    )

                    Text(
                        "চলো মজা করে বাংলা শিখি!",
                        fontSize = 17.sp,
                        color = Color(0xFF4E342E)
                    )

                    Spacer(Modifier.height(20.dp))

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(190.dp)
                            .clickable { section = "vowels" },
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFFFDFA8)
                        ),
                        elevation = CardDefaults.cardElevation(5.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text("🌼", fontSize = 45.sp)
                            Text(
                                "স্বরবর্ণ",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF5D4037)
                            )
                            Text(
                                "অ আ ই ঈ উ ঊ ঋ এ ঐ ও ঔ",
                                fontSize = 19.sp,
                                color = Color(0xFF5D4037),
                                textAlign = TextAlign.Center
                            )
                            Text("১১টি বর্ণ", fontSize = 14.sp)
                        }
                    }

                    Spacer(Modifier.height(18.dp))

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(190.dp)
                            .clickable { section = "consonants" },
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFBDE0FE)
                        ),
                        elevation = CardDefaults.cardElevation(5.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text("🌻", fontSize = 45.sp)
                            Text(
                                "ব্যঞ্জনবর্ণ",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF245B9B)
                            )
                            Text(
                                "ক খ গ ঘ ঙ চ ছ জ ঝ ...",
                                fontSize = 19.sp,
                                color = Color(0xFF245B9B)
                            )
                            Text("৩৫টি বর্ণ", fontSize = 14.sp)
                        }
                    }

                    Spacer(Modifier.height(20.dp))

                    Button(onClick = onBack) {
                        Text("হোমে ফিরে যাও")
                    }
                }
            }
        }
    }
}

@Composable
private fun BanglaCollectionPage(
    title: String,
    subtitle: String,
    lessons: List<BanglaLesson>,
    speak: (String, String) -> Unit,
    onBack: () -> Unit
) {
    var selectedIndex by remember { mutableIntStateOf(-1) }

    if (selectedIndex >= 0) {
        val current = lessons[selectedIndex]
        val key = (if (lessons === vowelLessons) "sor_" else "ben_") +
            (selectedIndex + 1).toString().padStart(2, '0')
        val say = rememberVoice(key) {
            speak("${current.letter}। ${current.letter} তে ${current.word}। ${current.rhyme}", "bn")
        }
        LaunchedEffect(key) { say() }
        val pages = pageImages(key)
        PicturePage(
            images = pages.ifEmpty { listOf(R.drawable.template_tall) },
            say = say,
            onHome = { selectedIndex = -1 },
            onPrevious = { if (selectedIndex > 0) selectedIndex-- },
            onNext = { if (selectedIndex < lessons.lastIndex) selectedIndex++ },
            overlay = if (pages.isNotEmpty()) null else { w, h ->
                LetterOverlay(
                    w, h,
                    title = if (lessons === vowelLessons) "বাংলা স্বরবর্ণ" else "বাংলা ব্যঞ্জনবর্ণ",
                    letter = current.letter,
                    word = current.word,
                    line = "${current.letter} - তে ${current.word}",
                    sentence = current.rhyme,
                    picture = banglaImage(current.letter),
                    emoji = current.picture
                )
            }
        )
    } else {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFF8EDCCB),
                            Color(0xFFFFE6A6),
                            Color(0xFFB9E6A5)
                        )
                    )
                )
                .padding(horizontal = 12.dp)
        ) {
            Column(Modifier.fillMaxSize()) {
                Text(
                    title,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF4E342E),
                    modifier = Modifier.padding(top = 12.dp)
                )

                Text(subtitle, fontSize = 14.sp, color = Color(0xFF4E342E))

                Text(
                    "🌳     ☁️       🦋       🌳",
                    fontSize = 25.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                LazyVerticalGrid(
                    columns = GridCells.Fixed(4),
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(lessons.size) { index ->
                        val lesson = lessons[index]

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(78.dp)
                                .clickable { selectedIndex = index },
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White.copy(alpha = 0.92f)
                            ),
                            elevation = CardDefaults.cardElevation(3.dp)
                        ) {
                            Box(
                                Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    lesson.letter,
                                    fontSize = 34.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF245B9B)
                                )
                            }
                        }
                    }
                }

                Text(
                    "🌼  🌿  🌸  🦋  🌿  🌼",
                    fontSize = 25.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                Button(
                    onClick = onBack,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text("ফিরে যাও")
                }

                Spacer(Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun BanglaDetailPage(
    lesson: BanglaLesson,
    index: Int,
    total: Int,
    speak: (String, String) -> Unit,
    onBack: () -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {
    val transition = rememberInfiniteTransition(label = "letterAnimation")

    val pulse by transition.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(
            animation = tween(900),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    val imageRes = banglaImage(lesson.letter)

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.bn_learning_scene),
            contentDescription = "প্রকৃতির দৃশ্য",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = onBack) {
                    Text(
                        "← বর্ণগুলো",
                        color = Color(0xFF4E342E),
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(Modifier.weight(1f))

                Text(
                    "${index + 1} / $total",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF4E342E)
                )
            }

            Spacer(Modifier.height(8.dp))

            Box(
                modifier = Modifier
                    .size(145.dp)
                    .scale(pulse)
                    .background(
                        Color.White.copy(alpha = 0.94f),
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    lesson.letter,
                    fontSize = 100.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF245B9B)
                )
            }

            Spacer(Modifier.height(12.dp))

            if (imageRes != 0) {
                Image(
                    painter = painterResource(imageRes),
                    contentDescription = lesson.word,
                    modifier = Modifier.size(145.dp),
                    contentScale = ContentScale.Fit
                )
            } else {
                Text(lesson.picture, fontSize = 100.sp)
            }

            Spacer(Modifier.height(8.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFE4B5).copy(alpha = 0.97f)
                ),
                elevation = CardDefaults.cardElevation(5.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "${lesson.letter}-তে ${lesson.word}",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF4E342E),
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(6.dp))

                    Text(
                        lesson.rhyme,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF4E342E),
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            Button(
                onClick = {
                    speak(
                        "${lesson.letter}। ${lesson.letter}-তে ${lesson.word}। ${lesson.rhyme}",
                        "bn"
                    )
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF249B78)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("🔊 শোনো", fontSize = 19.sp)
            }

            Spacer(Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                OutlinedButton(
                    onClick = onPrevious,
                    enabled = index > 0
                ) {
                    Text("আগের বর্ণ")
                }

                Button(
                    onClick = onNext,
                    enabled = index < total - 1
                ) {
                    Text("পরের বর্ণ")
                }
            }

            Spacer(Modifier.height(16.dp))
        }
    }
}

fun banglaImage(letter: String): Int = when (letter) {
        "অ" -> R.drawable.bn_a_ajogor
        "আ" -> R.drawable.bn_aa_aam
        "ই" -> R.drawable.bn_i_idur
        "ঈ" -> R.drawable.bn_ii_igle
        "উ" -> R.drawable.bn_u_ut
        "ঊ" -> R.drawable.bn_uu_usha
        "ঋ" -> R.drawable.bn_ri_rishi
        "এ" -> R.drawable.bn_e_ektara
        "ঐ" -> R.drawable.bn_oi_airabot
        "ও" -> R.drawable.bn_o_ol
        "ঔ" -> R.drawable.bn_ou_oshudh
        "র" -> R.drawable.bn_r_rajhash
        else -> 0
    }
