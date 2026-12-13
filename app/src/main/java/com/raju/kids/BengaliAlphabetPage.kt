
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
        BanglaLesson("অ", "অজগর", "🐍", "অ-তে অজগর। অজগরটি ওই আসছে তেড়ে।"),
        BanglaLesson("আ", "আম", "🥭", "আ-তে আম। আমটি আমি খাবো পেড়ে।"),
        BanglaLesson("ই", "ইঁদুর", "🐭", "ই-তে ইঁদুর। ছোট্ট ইঁদুর থাকে গর্তের ভিতর।"),
        BanglaLesson("ঈ", "ঈগল", "🦅", "ঈ-তে ঈগল। ডানা মেলে উড়ে সকাল-বিকাল।"),
        BanglaLesson("উ", "উট", "🐪", "উ-তে উট। মরুভূমিতে চলে ধীর পায়ে হেঁটে।"),
        BanglaLesson("ঊ", "ঊষা", "🌅", "ঊ-তে ঊষা। ভোরের আলোয় হাসে দিশা।"),
        BanglaLesson("ঋ", "ঋষি", "🧘", "ঋ-তে ঋষি। বনে বসে করেন তপস্যা।"),
        BanglaLesson("এ", "একতারা", "🎸", "এ-তে একতারা। বাউল গেয়ে বেড়ায় সারা পাড়া।"),
        BanglaLesson("ঐ", "ঐরাবত", "🐘", "ঐ-তে ঐরাবত। গল্পের হাতি বড়ই অদ্ভুত।"),
        BanglaLesson("ও", "ওল", "🥔", "ও-তে ওল। রান্না হলে খেতে ভারী ভালো।"),
        BanglaLesson("ঔ", "ঔষধ", "💊", "ঔ-তে ঔষধ। অসুখ হলে ডাক্তার দেন পরামর্শ।")
    )

    val consonants = listOf(
        BanglaLesson("ক", "কাক", "🐦‍⬛", "ক-তে কাক। কালো কাক ডাকে কা কা।"),
        BanglaLesson("খ", "খরগোশ", "🐰", "খ-তে খরগোশ। লাফিয়ে চলে ঘাসের উপর।"),
        BanglaLesson("গ", "গরু", "🐄", "গ-তে গরু। ঘাস খেয়ে দেয় দুধ ভরপুর।"),
        BanglaLesson("ঘ", "ঘড়ি", "⏰", "ঘ-তে ঘড়ি। টিকটিক করে সময় ধরি।"),
        BanglaLesson("ঙ", "ব্যাঙ", "🐸", "ঙ-তে ব্যাঙ। বৃষ্টির জলে ডাকে ব্যাঙ।"),
        BanglaLesson("চ", "চড়ুই", "🐦", "চ-তে চড়ুই। ছোট্ট পাখি উড়ে বেড়ায় খুশি।"),
        BanglaLesson("ছ", "ছাতা", "☂️", "ছ-তে ছাতা। বৃষ্টি এলে মাথায় দিই তা।"),
        BanglaLesson("জ", "জাহাজ", "🚢", "জ-তে জাহাজ। নদীর বুকে চলে সে আজ।"),
        BanglaLesson("ঝ", "ঝরনা", "🏞️", "ঝ-তে ঝরনা। পাহাড় বেয়ে পড়ে ঝরঝর ধারা।"),
        BanglaLesson("ঞ", "অঞ্জনা", "🌼", "ঞ-তে অঞ্জনা। শব্দের মাঝে ঞ-কে চেনা।"),
        BanglaLesson("ট", "টমেটো", "🍅", "ট-তে টমেটো। লাল টমেটো দেখতে ভালো।"),
        BanglaLesson("ঠ", "ঠেলাগাড়ি", "🛒", "ঠ-তে ঠেলাগাড়ি। ঠেলে নিয়ে যায় সবজি ভারী।"),
        BanglaLesson("ড", "ডাব", "🥥", "ড-তে ডাব। মিষ্টি পানি খেতে জবাব!"),
        BanglaLesson("ঢ", "ঢোল", "🥁", "ঢ-তে ঢোল। বাজে ঢোল, নাচে সবাই দোল।"),
        BanglaLesson("ণ", "হরিণ", "🦌", "ণ-তে হরিণ। বনে ছুটে যায় সারা দিন।"),
        BanglaLesson("ত", "তরমুজ", "🍉", "ত-তে তরমুজ। গরম দিনে খেতে মিষ্টি খুব।"),
        BanglaLesson("থ", "থালা", "🍽️", "থ-তে থালা। থালায় খাবার সাজানো হলো।"),
        BanglaLesson("দ", "দোয়েল", "🐦", "দ-তে দোয়েল। মিষ্টি সুরে গান সে গায়।"),
        BanglaLesson("ধ", "ধান", "🌾", "ধ-তে ধান। ধান থেকে হয় চাল, ভাত খেয়ে বাঁচে প্রাণ।"),
        BanglaLesson("ন", "নৌকা", "🛶", "ন-তে নৌকা। নদীর জলে ভাসে একা।"),
        BanglaLesson("প", "পাখি", "🦜", "প-তে পাখি। ডানা মেলে উড়ে যায় দেখি।"),
        BanglaLesson("ফ", "ফুল", "🌸", "ফ-তে ফুল। ফুলে ফুলে ভরে ওঠে বাগান।"),
        BanglaLesson("ব", "বল", "⚽", "ব-তে বল। খেলতে সবাই লাগে দল।"),
        BanglaLesson("ভ", "ভালুক", "🐻", "ভ-তে ভালুক। বনের মাঝে থাকে সে।"),
        BanglaLesson("ম", "মাছ", "🐟", "ম-তে মাছ। পানির মাঝে করে বসবাস।"),
        BanglaLesson("য", "যমুনা", "🌊", "য-তে যমুনা। বাংলাদেশের সুন্দর নদী।"),
        BanglaLesson("র", "রথ", "🛺", "র-তে রথ। উৎসবে চলে পথের উপর।"),
        BanglaLesson("ল", "লাটিম", "🪀", "ল-তে লাটিম। ঘুরতে থাকে টিমটিম।"),
        BanglaLesson("শ", "শাপলা", "🪷", "শ-তে শাপলা। বাংলাদেশের জাতীয় ফুল।"),
        BanglaLesson("ষ", "ষাঁড়", "🐂", "ষ-তে ষাঁড়। মাঠে চলে শক্তি তার।"),
        BanglaLesson("স", "সাপ", "🐍", "স-তে সাপ। সাবধানে থাকি, দূরে রাখি হাত।"),
        BanglaLesson("হ", "হাতি", "🐘", "হ-তে হাতি। শুঁড় দুলিয়ে চলে হাতি।"),
        BanglaLesson("ড়", "ঘোড়া", "🐎", "ড়-তে ঘোড়া। শব্দের মাঝে থাকে ড-এ ফোঁটা।"),
        BanglaLesson("ঢ়", "আষাঢ়", "🌧️", "ঢ়-তে আষাঢ়। বৃষ্টি নামে ঝমঝম ধার।"),
        BanglaLesson("য়", "ময়ূর", "🦚", "য়-তে ময়ূর। পেখম মেলে নাচে ভরপুর।")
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
                speak(
                    lesson.rhyme,
                    "bn"
                )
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

            Column(
                modifier = Modifier.weight(1f)
            ) {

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
