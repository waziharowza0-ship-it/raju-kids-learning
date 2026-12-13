
package com.raju.kids

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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

@Composable
fun BengaliAlphabetPage(
    speak: (String, String) -> Unit,
    onBack: () -> Unit
) {
    val vowels = listOf(
        BanglaLesson("অ", "অজগর", "🐍", "অ-তে অজগর, আসছে তেড়ে,\nদেখে সবাই পালায় দৌড়ে।"),
        BanglaLesson("আ", "আম", "🥭", "আ-তে আম, মিষ্টি যে ভারী,\nগাছ থেকে আম পেড়ে খাই সারি সারি।"),
        BanglaLesson("ই", "ইঁদুর", "🐭", "ই-তে ইঁদুর, ছোট্ট তার ঘর,\nচুপিচুপি খায় সে খাবার।"),
        BanglaLesson("ঈ", "ঈগল", "🦅", "ঈ-তে ঈগল, ডানা মেলে,\nনীল আকাশে উড়ে চলে।"),
        BanglaLesson("উ", "উট", "🐪", "উ-তে উট, মরুর বুকে,\nহেঁটে চলে আপন সুখে।"),
        BanglaLesson("ঊ", "ঊষা", "🌅", "ঊ-তে ঊষা, ভোরের আলো,\nনতুন দিনে লাগে ভালো।"),
        BanglaLesson("ঋ", "ঋষি", "🧘", "ঋ-তে ঋষি, বনের মাঝে,\nধ্যান করেন সকাল-সাঁঝে।"),
        BanglaLesson("এ", "একতারা", "🎸", "এ-তে একতারা, বাজে টুংটাং,\nবাউল গেয়ে ওঠে মনের গান।"),
        BanglaLesson("ঐ", "ঐরাবত", "🐘", "ঐ-তে ঐরাবত, হাতি যে ভাই,\nশুঁড় দুলিয়ে হেঁটে যায়।"),
        BanglaLesson("ও", "ওল", "🥔", "ও-তে ওল, মাটির তলে,\nরান্না হলে খাই যে মজা করে।"),
        BanglaLesson("ঔ", "ঔষধ", "💊", "ঔ-তে ঔষধ, অসুখ হলে,\nডাক্তারের কথা শুনি চলে।")
    )

    val consonants = listOf(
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

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF9E8))
            .padding(12.dp)
    ) {
        Text(
            "📚 বাংলা আদর্শলিপি",
            fontSize = 25.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF5D4037)
        )

        Button(onClick = onBack) {
            Text("⬅ ফিরে যাও")
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                "🌼 স্বরবর্ণ",
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFE76F51)
            )

            vowels.forEach { lesson ->
                BanglaLessonCard(lesson, speak)
            }

            Spacer(Modifier.height(18.dp))

            Text(
                "🌻 ব্যঞ্জনবর্ণ",
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2A9D8F)
            )

            consonants.forEach { lesson ->
                BanglaLessonCard(lesson, speak)
            }
        }
    }
}

@Composable
private fun BanglaLessonCard(
    lesson: BanglaLesson,
    speak: (String, String) -> Unit
) {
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

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
            .clickable {
                speak(lesson.rhyme, "bn")
            },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (imageRes != 0) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = lesson.word,
                    modifier = Modifier.size(76.dp)
                )
            } else {
                Text(
                    lesson.picture,
                    fontSize = 42.sp,
                    modifier = Modifier.width(76.dp),
                    textAlign = TextAlign.Center
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    lesson.letter,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF1565C0)
                )

                Text(
                    "${lesson.letter} - ${lesson.word}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF5D4037)
                )

                Text(
                    lesson.rhyme,
                    fontSize = 15.sp,
                    lineHeight = 23.sp,
                    color = Color(0xFF333333)
                )
            }

            Button(
                onClick = {
                    speak(lesson.rhyme, "bn")
                },
                contentPadding = PaddingValues(8.dp)
            ) {
                Text("🔊")
            }
        }
    }
}
