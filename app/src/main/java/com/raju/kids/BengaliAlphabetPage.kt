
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

private val consonantLessons = listOf(
    BanglaLesson("ক", "কলা", "🍌", "পাকা কলা খেতে ভালো লাগে।"),
    BanglaLesson("খ", "খরগোশ", "🐰", "খরগোশ ছোটে ফটাফট।"),
    BanglaLesson("গ", "গরু", "🐄", "গরু আমাদের দেয় দুধ।"),
    BanglaLesson("ঘ", "ঘুড়ি", "🪁", "ঘুড়ি উড়ে আকাশ জুড়ি।"),
    BanglaLesson("ঙ", "ব্যাঙ", "🐸", "ব্যাঙ ডাকে ঘ্যাঙর ঘ্যাঙ।"),
    BanglaLesson("চ", "চড়ুই", "🐦", "চড়ুই পাখি উড়ে যায়।"),
    BanglaLesson("ছ", "ছাতা", "☂️", "বৃষ্টি এলে ছাতা মাথায়।"),
    BanglaLesson("জ", "জাহাজ", "🚢", "জাহাজ চলে নদীর মাঝ।"),
    BanglaLesson("ঝ", "ঝিনুক", "🐚", "ঝিনুক থাকে সাগরের বুকে।"),
    BanglaLesson("ঞ", "অঞ্জনা", "🌼", "অঞ্জনা হাসে মিষ্টি মুখে।"),
    BanglaLesson("ট", "টমেটো", "🍅", "লাল টমেটো খেতে মজার।"),
    BanglaLesson("ঠ", "ঠেলাগাড়ি", "🛒", "ঠেলাগাড়ি চলে ধীরে ধীরে।"),
    BanglaLesson("ড", "ডাব", "🥥", "ডাবের পানি মিষ্টি স্বাদ।"),
    BanglaLesson("ঢ", "ঢোল", "🥁", "ঢোল বাজে ঢাকঢোল।"),
    BanglaLesson("ণ", "হরিণ", "🦌", "হরিণ ছোটে বনের ভিতর।"),
    BanglaLesson("ত", "তাল", "🌴", "তাল পাকে গরমকালে।"),
    BanglaLesson("থ", "থালা", "🍽️", "থালায় ভাত খাই আমরা।"),
    BanglaLesson("দ", "দোয়েল", "🐦", "দোয়েল পাখি গায় যে গান।"),
    BanglaLesson("ধ", "ধান", "🌾", "ধান থেকে হয় সোনার ধান।"),
    BanglaLesson("ন", "নৌকা", "🛶", "নৌকা চলে নদীর বুকে।"),
    BanglaLesson("প", "পাখি", "🦜", "পাখি উড়ে ডালে ডালে।"),
    BanglaLesson("ফ", "ফুল", "🌸", "ফুলের গন্ধ বড়ই মধুর।"),
    BanglaLesson("ব", "বল", "⚽", "বল নিয়ে খেলি চল।"),
    BanglaLesson("ভ", "ভালুক", "🐻", "ভালুক চলে ধীরে ধীরে।"),
    BanglaLesson("ম", "মাছ", "🐟", "মাছ সাঁতরে জলের মাঝে।"),
    BanglaLesson("য", "যমুনা", "🌊", "যমুনা নদী বয়ে চলে।"),
    BanglaLesson("র", "রথ", "🛺", "রথ চলে পথে পথে।"),
    BanglaLesson("ল", "লাটিম", "🪀", "লাটিম ঘোরে ঝিমঝিম।"),
    BanglaLesson("শ", "শাপলা", "🪷", "শাপলা ফোটে জলের মাঝে।"),
    BanglaLesson("ষ", "ষাঁড়", "🐂", "ষাঁড় চলে মাঠের ধারে।"),
    BanglaLesson("স", "সাপ", "🐍", "সাপ চলে এঁকেবেঁকে।"),
    BanglaLesson("হ", "হাতি", "🐘", "হাতি চলে ধীরে ধীরে।"),
    BanglaLesson("ড়", "ঘোড়া", "🐎", "ঘোড়া ছুটে মাঠের ধারে।"),
    BanglaLesson("ঢ়", "আষাঢ়", "🌧️", "আষাঢ় মাসে বৃষ্টি ঝরে।"),
    BanglaLesson("য়", "ময়ূর", "🦚", "ময়ূর নাচে পেখম মেলে।")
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
                    .padding(18.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "বাংলা বর্ণমালা",
                        fontSize = 27.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF4E342E)
                    )
                    Text(
                        "কোনটি শিখতে চাও?",
                        fontSize = 18.sp,
                        color = Color(0xFF4E342E)
                    )
                    Spacer(Modifier.height(25.dp))

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(175.dp)
                            .clickable { section = "vowels" },
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFFFDFA8)
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(15.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text("🌼", fontSize = 43.sp)
                            Text(
                                "স্বরবর্ণ",
                                fontSize = 27.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF5D4037)
                            )
                            Text(
                                "অ আ ই ঈ উ ঊ ঋ এ ঐ ও ঔ",
                                fontSize = 19.sp,
                                color = Color(0xFF5D4037)
                            )
                        }
                    }

                    Spacer(Modifier.height(18.dp))

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(175.dp)
                            .clickable { section = "consonants" },
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFBDE0FE)
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(15.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text("🌻", fontSize = 43.sp)
                            Text(
                                "ব্যঞ্জনবর্ণ",
                                fontSize = 27.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF245B9B)
                            )
                            Text(
                                "ক খ গ ঘ ঙ চ ছ জ ঝ ...",
                                fontSize = 19.sp,
                                color = Color(0xFF245B9B)
                            )
                        }
                    }

                    Spacer(Modifier.weight(1f))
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
        BanglaDetailPage(
            lesson = lessons[selectedIndex],
            index = selectedIndex,
            total = lessons.size,
            speak = speak,
            onBack = { selectedIndex = -1 },
            onPrevious = {
                if (selectedIndex > 0) selectedIndex--
            },
            onNext = {
                if (selectedIndex < lessons.lastIndex) selectedIndex++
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
                Text(
                    subtitle,
                    fontSize = 14.sp,
                    color = Color(0xFF4E342E)
                )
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
                                containerColor = Color.White.copy(alpha = 0.88f)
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
                    listOf(
                        Color(0xFF8EDCCB),
                        Color(0xFFFFE8AC),
                        Color(0xFFB8E5A5)
                    )
                )
            )
            .padding(14.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = onBack) {
                    Text("বর্ণগুলো", color = Color(0xFF4E342E))
                }
                Spacer(Modifier.weight(1f))
                Text(
                    "${index + 1} / $total",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF4E342E)
                )
            }

            Text("☁️       🌳       🦋       🌳", fontSize = 27.sp)
            Spacer(Modifier.height(5.dp))

            Box(
                modifier = Modifier
                    .size(175.dp)
                    .scale(pulse)
                    .background(
                        Color.White.copy(alpha = 0.9f),
                        CircleShape
                    ),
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
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(15.dp),
                    fontSize = 20.sp,
                    lineHeight = 31.sp,
                    textAlign = TextAlign.Center,
                    color = Color(0xFF4E342E)
                )
            }

            Spacer(Modifier.height(10.dp))

            Button(
                onClick = {
                    speak(
                        "${lesson.letter}। ${lesson.letter}-তে ${lesson.word}। ${lesson.rhyme}",
                        "bn"
                    )
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF249B78)
                )
            ) {
                Text("ছড়া শোনো", fontSize = 18.sp)
            }

            Spacer(Modifier.weight(1f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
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
            Spacer(Modifier.height(8.dp))
        }
    }
}
