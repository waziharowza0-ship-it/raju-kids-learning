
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

private data class BanglaLesson(
    val letter: String,
    val word: String,
    val picture: String,
    val rhyme: String
)

private val vowelLessons = listOf(
    BanglaLesson("অ", "অজগর", "🐍", "অ-তে অজগর আসছে তেড়ে,\nহাতে লাঠি নিয়ে যাব তারে মেরে।"),
    BanglaLesson("আ", "আম", "🥭", "আ-তে আম, মিষ্টি যে ভারী,\nগাছ থেকে আম পেড়ে খাই সারি সারি।"),
    BanglaLesson("ই", "ইঁদুর", "🐭", "ই-তে ইঁদুর, ছোট্ট তার ঘর,\nচুপিচুপি খায় সে খাবার।"),
    BanglaLesson("ঈ", "ঈগল", "🦅", "ঈ-তে ঈগল, ডানা মেলে,\nনীল আকাশে উড়ে চলে।"),
    BanglaLesson("উ", "উট", "🐪", "উ-তে উট, মরুর বুকে,\nহেঁটে চলে আপন সুখে।"),
    BanglaLesson("ঊ", "ঊষা", "🌅", "ঊ-তে ঊষা, ভোরের আলো,\nনতুন দিনে লাগে ভালো।"),
    BanglaLesson("ঋ", "ঋষি", "🧘", "ঋ-তে ঋষি, বনের মাঝে,\nধ্যান করেন সকাল-সাঁঝে।"),
    BanglaLesson("এ", "একতারা", "🎸", "এ-তে একতারা, বাজে টুংটাং,\nবাউল গেয়ে ওঠে মনের গান।"),
    BanglaLesson("ঐ", "ঐরাবত", "🐘", "ঐ-তে ঐরাবত, হাতি যে ভাই,\nশুঁড় দুলিয়ে হেঁটে যায়।"),
    BanglaLesson("ও", "ওল", "🥔", "ও-তে ওল, মাটির তলে,\nরান্না হলে খাই মজা করে।"),
    BanglaLesson("ঔ", "ঔষধ", "💊", "ঔ-তে ঔষধ, অসুখ হলে,\nডাক্তারের কথা শুনি চলে।")
)

private val consonantLessons = listOf(
    BanglaLesson("ক", "কাক", "🐦‍⬛", "ক-তে কাক, ডাকে কা কা,\nসকাল হলে যায় সে দেখা।"),
    BanglaLesson("খ", "খরগোশ", "🐰", "খ-তে খরগোশ, লাফায় বনে,\nগাজর খেতে ভালো মনে।"),
    BanglaLesson("গ", "গরু", "🐄", "গ-তে গরু, ঘাস খায়,\nসাদা দুধ আমাদের দেয়।"),
    BanglaLesson("ঘ", "ঘড়ি", "⏰", "ঘ-তে ঘড়ি, টিকটিক করে,\nসময় বলে ঘুরে ঘুরে।"),
    BanglaLesson("ঙ", "ব্যাঙ", "🐸", "ব্যাঙের মাঝে ঙ, বৃষ্টিতে সে গায়,\nলাফিয়ে লাফিয়ে পুকুরে যায়।"),
    BanglaLesson("চ", "চড়ুই", "🐦", "চ-তে চড়ুই, ছোট্ট পাখি,\nধানের দানা খায় যে ডাকি।"),
    BanglaLesson("ছ", "ছাতা", "☂️", "ছ-তে ছাতা, বৃষ্টি পড়ে,\nমাথার ওপর ধরি ধরে।"),
    BanglaLesson("জ", "জাহাজ", "🚢", "জ-তে জাহাজ, চলে জলে,\nদূর দেশে যায় ঢেউয়ের দলে।"),
    BanglaLesson("ঝ", "ঝরনা", "🏞️", "ঝ-তে ঝরনা, ঝরঝর বয়,\nপাহাড় দেখে মন ভরে যায়।"),
    BanglaLesson("ঞ", "অঞ্জনা", "🌼", "অঞ্জনা নামের মাঝে ঞ,\nশিখে নাও বন্ধু, মজা যেন!"),
    BanglaLesson("ট", "টমেটো", "🍅", "ট-তে টমেটো, টুকটুকে লাল,\nখেতে লাগে মজাই সকাল-বিকাল।"),
    BanglaLesson("ঠ", "ঠেলাগাড়ি", "🛒", "ঠ-তে ঠেলাগাড়ি, ঠেলে ঠেলে যায়,\nসবজি নিয়ে বাজারে সে যায়।"),
    BanglaLesson("ড", "ডাব", "🥥", "ড-তে ডাব, সবুজ তার গা,\nমিষ্টি পানি খেতে মজা।"),
    BanglaLesson("ঢ", "ঢোল", "🥁", "ঢ-তে ঢোল, বাজে ঢমঢম,\nনাচতে সবাই করে ধুমধাম।"),
    BanglaLesson("ণ", "হরিণ", "🦌", "হরিণের মাঝে ণ, বনে ছুটে যায়,\nসবুজ ঘাসে খুশিতে খায়।"),
    BanglaLesson("ত", "তরমুজ", "🍉", "ত-তে তরমুজ, সবুজ তার গা,\nলাল শাঁস খেতে মজা।"),
    BanglaLesson("থ", "থালা", "🍽️", "থ-তে থালা, খাবার সাজাই,\nসবাই মিলে বসে খাই।"),
    BanglaLesson("দ", "দোয়েল", "🐦", "দ-তে দোয়েল, মিষ্টি তার গান,\nসকাল হলে জুড়ায় প্রাণ।"),
    BanglaLesson("ধ", "ধান", "🌾", "ধ-তে ধান, সোনালি শীষ,\nধানের ভাত খেয়ে হই যে তৃপ্ত।"),
    BanglaLesson("ন", "নৌকা", "🛶", "ন-তে নৌকা, নদীর জলে,\nমাঝি চলে বৈঠা ঠেলে।"),
    BanglaLesson("প", "পাখি", "🦜", "প-তে পাখি, ডানা মেলে,\nউড়ে বেড়ায় আকাশ জুড়ে।"),
    BanglaLesson("ফ", "ফুল", "🌸", "ফ-তে ফুল, ফুটে বাগানে,\nপ্রজাপতি আসে গুনগুন গানে।"),
    BanglaLesson("ব", "বল", "⚽", "ব-তে বল, গোল গোল,\nখেলতে গিয়ে গড়ায় চল।"),
    BanglaLesson("ভ", "ভালুক", "🐻", "ভ-তে ভালুক, বনের রাজা,\nমধু খেতে তার লাগে মজা।"),
    BanglaLesson("ম", "মাছ", "🐟", "ম-তে মাছ, সাঁতার কাটে,\nনীল পানিতে ঘুরে বেড়ায় সাথে।"),
    BanglaLesson("য", "যমুনা", "🌊", "য-তে যমুনা, নদী যে ভাই,\nঢেউয়ের তালে বয়ে যায়।"),
    BanglaLesson("র", "রথ", "🛺", "র-তে রথ, চলে পথে,\nরঙিন সাজে উৎসব রাতে।"),
    BanglaLesson("ল", "লাটিম", "🪀", "ল-তে লাটিম, ঘোরে ঘুরে,\nরঙিন লাগে দেখতে দূরে।"),
    BanglaLesson("শ", "শাপলা", "🪷", "শ-তে শাপলা, ফুটে জলে,\nবাংলাদেশের গর্ব বলে।"),
    BanglaLesson("ষ", "ষাঁড়", "🐂", "ষ-তে ষাঁড়, শক্তি তার ভারী,\nমাঠে চলে ধীরে ধীরে।"),
    BanglaLesson("স", "সাপ", "🐍", "স-তে সাপ, বনে থাকে,\nদূর থেকে দেখি, কাছে না ডাকি।"),
    BanglaLesson("হ", "হাতি", "🐘", "হ-তে হাতি, বড় তার গা,\nশুঁড় দুলিয়ে চলে হা হা!"),
    BanglaLesson("ড়", "ঘোড়া", "🐎", "ঘোড়ার মাঝে ড়, ছুটে চলে জোরে,\nটগবগিয়ে যায় সে মাঠের পরে।"),
    BanglaLesson("ঢ়", "আষাঢ়", "🌧️", "আষাঢ় মাসে ঢ়, বৃষ্টি ঝরে ঝমঝম,\nমেঘের ডাকে বাজে গরম!"),
    BanglaLesson("য়", "ময়ূর", "🦚", "ময়ূরের মাঝে য়, পেখম মেলে নাচে,\nরঙিন পালক মনটা নাচায় কাছে।")
)

@Composable
fun BengaliAlphabetPage(
    speak: (String, String) -> Unit,
    onBack: () -> Unit
) {
    var section by remember { mutableStateOf("menu") }

    when (section) {
        "vowels" -> BanglaCollectionPage(
            title = "🌼 বাংলা স্বরবর্ণ",
            subtitle = "স্বরবর্ণ শেখো, ছবি দেখো, ছড়া শোনো!",
            lessons = vowelLessons,
            speak = speak,
            onBack = { section = "menu" }
        )

        "consonants" -> BanglaCollectionPage(
            title = "🌻 বাংলা ব্যঞ্জনবর্ণ",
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
                    .padding(18.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "📚 বাংলা বর্ণমালা",
                        fontSize = 27.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF4E342E)
                    )
                    Text("কোনটি শিখতে চাও?", fontSize = 18.sp, color = Color(0xFF4E342E))
                    Spacer(Modifier.height(25.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth().height(175.dp)
                            .clickable { section = "vowels" },
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFDFA8))
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(15.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text("🌼", fontSize = 43.sp)
                            Text("স্বরবর্ণ", fontSize = 27.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF5D4037))
                            Text("অ আ ই ঈ উ ঊ ঋ এ ঐ ও ঔ", fontSize = 19.sp, color = Color(0xFF5D4037))
                        }
                    }

                    Spacer(Modifier.height(18.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth().height(175.dp)
                            .clickable { section = "consonants" },
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFBDE0FE))
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(15.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text("🌻", fontSize = 43.sp)
                            Text("ব্যঞ্জনবর্ণ", fontSize = 27.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF245B9B))
                            Text("ক খ গ ঘ ঙ চ ছ জ ঝ ...", fontSize = 19.sp, color = Color(0xFF245B9B))
                        }
                    }

                    Spacer(Modifier.weight(1f))
                    Button(onClick = onBack) {
                        Text("⬅ হোমে ফিরে যাও")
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
        BanglaDetailPage(
            lesson = lessons[selectedIndex],
            index = selectedIndex,
            total = lessons.size,
            speak = speak,
            onBack = { selectedIndex = -1 },
            onPrevious = { if (selectedIndex > 0) selectedIndex-- },
            onNext = { if (selectedIndex < lessons.lastIndex) selectedIndex++ }
        )
    } else {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFF8EDCCB), Color(0xFFFFE6A6), Color(0xFFB9E6A5))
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
                            modifier = Modifier.fillMaxWidth().height(78.dp)
                                .clickable { selectedIndex = index },
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White.copy(alpha = 0.88f)
                            ),
                            elevation = CardDefaults.cardElevation(3.dp)
                        ) {
                            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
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
                    Text("⬅ ফিরে যাও")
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

    val imageRes = when (lesson.letter) {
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
        else -> 0
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF8EDCCB), Color(0xFFFFE8AC), Color(0xFFB8E5A5))
                )
            )
            .padding(14.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = onBack) {
                    Text("⬅ বর্ণগুলো", color = Color(0xFF4E342E))
                }
                Spacer(Modifier.weight(1f))
                Text("${
                    index + 1
                } / $total", fontWeight = FontWeight.Bold, color = Color(0xFF4E342E))
            }

            Text("☁️       🌳       🦋       🌳", fontSize = 27.sp)
            Spacer(Modifier.height(5.dp))

            Box(
                modifier = Modifier
                    .size(175.dp)
                    .scale(pulse)
                    .background(Color.White.copy(alpha = 0.9f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    lesson.letter,
                    fontSize = 105.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF245B9B)
                )
            }

            Spacer(Modifier.height(12.dp))

            if (imageRes != 0) {
                androidx.compose.foundation.Image(
                    painter = painterResource(imageRes),
                    contentDescription = lesson.word,
                    modifier = Modifier.size(165.dp),
                    contentScale = ContentScale.Fit
                )
            } else {
                Text(lesson.picture, fontSize = 105.sp)
            }

            Text(
                "${lesson.letter}-তে ${lesson.word}",
                fontSize = 27.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF4E342E),
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(8.dp))

            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.9f)
                )
            ) {
                Text(
                    lesson.rhyme,
                    modifier = Modifier.fillMaxWidth().padding(15.dp),
                    fontSize = 20.sp,
                    lineHeight = 31.sp,
                    textAlign = TextAlign.Center,
                    color = Color(0xFF4E342E)
                )
            }

            Spacer(Modifier.height(10.dp))

            Button(
                onClick = { speak(lesson.rhyme, "bn") },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF249B78))
            ) {
                Text("🔊 ছড়া শোনো", fontSize = 18.sp)
            }

            Spacer(Modifier.weight(1f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(onClick = onPrevious, enabled = index > 0) {
                    Text("⬅ আগের বর্ণ")
                }
                Button(onClick = onNext, enabled = index < total - 1) {
                    Text("পরের বর্ণ ➡")
                }
            }
            Spacer(Modifier.height(8.dp))
        }
    }
}
