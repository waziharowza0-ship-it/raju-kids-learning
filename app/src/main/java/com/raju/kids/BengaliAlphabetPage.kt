package com.raju.kids

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class BanglaLetter(
    val letter: String,
    val word: String,
    val picture: String
)

@Composable
fun BengaliAlphabetPage(
    speak: (String, String) -> Unit,
    onBack: () -> Unit
) {
    val vowels = listOf(
        BanglaLetter("অ", "অজগর", "🐍"),
        BanglaLetter("আ", "আম", "🥭"),
        BanglaLetter("ই", "ইলিশ", "🐟"),
        BanglaLetter("ঈ", "ঈগল", "🦅"),
        BanglaLetter("উ", "উট", "🐪"),
        BanglaLetter("ঊ", "ঊষা", "🌅"),
        BanglaLetter("ঋ", "ঋষি", "📿"),
        BanglaLetter("এ", "একতারা", "🎸"),
        BanglaLetter("ঐ", "ঐক্য", "🤝"),
        BanglaLetter("ও", "ওল", "🥔"),
        BanglaLetter("ঔ", "ঔষধ", "💊")
    )

    val consonants = listOf(
        BanglaLetter("ক", "কলা", "🍌"),
        BanglaLetter("খ", "খরগোশ", "🐰"),
        BanglaLetter("গ", "গরু", "🐄"),
        BanglaLetter("ঘ", "ঘড়ি", "⏰"),
        BanglaLetter("ঙ", "ব্যাঙ", "🐸"),
        BanglaLetter("চ", "চাঁদ", "🌙"),
        BanglaLetter("ছ", "ছাতা", "☂️"),
        BanglaLetter("জ", "জাহাজ", "🚢"),
        BanglaLetter("ঝ", "ঝরনা", "🏞️"),
        BanglaLetter("ঞ", "পঞ্চ", "👦"),
        BanglaLetter("ট", "টমেটো", "🍅"),
        BanglaLetter("ঠ", "ঠেলা", "🛒"),
        BanglaLetter("ড", "ডাব", "🥥"),
        BanglaLetter("ঢ", "ঢোল", "🥁"),
        BanglaLetter("ণ", "হরিণ", "🦌"),
        BanglaLetter("ত", "তরমুজ", "🍉"),
        BanglaLetter("থ", "থালা", "🍽️"),
        BanglaLetter("দ", "দোয়েল", "🐦"),
        BanglaLetter("ধ", "ধান", "🌾"),
        BanglaLetter("ন", "নৌকা", "🛶"),
        BanglaLetter("প", "পাখি", "🦜"),
        BanglaLetter("ফ", "ফুল", "🌸"),
        BanglaLetter("ব", "বল", "⚽"),
        BanglaLetter("ভ", "ভালুক", "🐻"),
        BanglaLetter("ম", "মাছ", "🐠"),
        BanglaLetter("য", "যমুনা", "🌊"),
        BanglaLetter("র", "রথ", "🛺"),
        BanglaLetter("ল", "লাটিম", "🪀"),
        BanglaLetter("শ", "শাপলা", "🪷"),
        BanglaLetter("ষ", "ষাঁড়", "🐂"),
        BanglaLetter("স", "সাপ", "🐍"),
        BanglaLetter("হ", "হাতি", "🐘"),
        BanglaLetter("ড়", "ঘোড়া", "🐎"),
        BanglaLetter("ঢ়", "আষাঢ়", "🌧️"),
        BanglaLetter("য়", "ময়ূর", "🦚")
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

        Text(
            "🌼 স্বরবর্ণ",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFE76F51)
        )

        LetterGrid(vowels, speak)

        Spacer(Modifier.height(12.dp))

        Text(
            "🌻 ব্যঞ্জনবর্ণ",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2A9D8F)
        )

        LetterGrid(consonants, speak)
    }
}

@Composable
private fun LetterGrid(
    letters: List<BanglaLetter>,
    speak: (String, String) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = 360.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(letters) { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(112.dp)
                    .clickable {
                        speak(
                            "${item.letter} তে ${item.word}",
                            "bn"
                        )
                    },
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFE0B2)
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(5.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(item.picture, fontSize = 27.sp)
                    Text(
                        item.letter,
                        fontSize = 27.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        "${item.letter} তে ${item.word}",
                        fontSize = 12.sp,
                        textAlign = TextAlign.Center
                    )
                    Text("🔊", fontSize = 13.sp)
                }
            }
        }
    }
}
