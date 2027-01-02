package com.raju.kids

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import android.net.Uri
import android.widget.VideoView
import kotlinx.coroutines.delay

private data class Animal(val id: String, val emoji: String, val name: String, val call: String)

private val animals = listOf(
    Animal("cow", "🐄", "গরু", "হাম্বা, হাম্বা"),
    Animal("goat", "🐐", "ছাগল", "ম্যাঁ, ম্যাঁ"),
    Animal("sheep", "🐑", "ভেড়া", "ভ্যা, ভ্যা"),
    Animal("dog", "🐕", "কুকুর", "ঘেউ, ঘেউ"),
    Animal("cat", "🐈", "বিড়াল", "মিউ, মিউ"),
    Animal("horse", "🐎", "ঘোড়া", "চিঁহিঁ, চিঁহিঁ"),
    Animal("elephant", "🐘", "হাতি", "ভোঁ, ভোঁ"),
    Animal("lion", "🦁", "সিংহ", "গর্‌র্, গর্‌র্"),
    Animal("tiger", "🐅", "বাঘ", "হালুম, হালুম"),
    Animal("bear", "🐻", "ভাল্লুক", "ঘোঁৎ, ঘোঁৎ"),
    Animal("monkey", "🐒", "বানর", "কিচ, কিচ"),
    Animal("deer", "🦌", "হরিণ", "টিউ, টিউ"),
    Animal("rabbit", "🐇", "খরগোশ", "কুঁই, কুঁই"),
    Animal("pig", "🐖", "শূকর", "ঘোঁৎ, ঘোঁৎ"),
    Animal("frog", "🐸", "ব্যাঙ", "ঘ্যাঙর, ঘ্যাঙর"),
    Animal("snake", "🐍", "সাপ", "হিস, হিস"),
    Animal("hen", "🐔", "মুরগি", "কক, কক"),
    Animal("rooster", "🐓", "মোরগ", "কুক্কুরু-কু, কুক্কুরু-কু"),
    Animal("duck", "🦆", "হাঁস", "প্যাঁক, প্যাঁক"),
    Animal("crow", "🐦", "কাক", "কা, কা"),
    Animal("owl", "🦉", "পেঁচা", "হুতুম, হুতুম"),
    Animal("parrot", "🦜", "টিয়া", "ট্যাঁ, ট্যাঁ"),
    Animal("peacock", "🦚", "ময়ূর", "কেকা, কেকা"),
    Animal("bee", "🐝", "মৌমাছি", "ভন, ভন")
)

@Composable
fun AnimalsPage(speak: (String, String) -> Unit, onBack: () -> Unit) {
    var chosen by remember { mutableStateOf<Animal?>(null) }
    val current = chosen
    if (current != null) {
        AnimalScreen(current, speak) { chosen = null }
        return
    }
    BackHandler(onBack = onBack)
    Column(Modifier.fillMaxSize().background(Color(0xFFE3F6D5)).padding(12.dp)) {
        Button(onClick = onBack) { Text("🏠 চলন্ত প্রাণী") }
        LazyVerticalGrid(
            GridCells.Fixed(3),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(animals) { a ->
                Card(Modifier.clickable { chosen = a }) {
                    Column(Modifier.fillMaxWidth().padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(a.emoji, fontSize = 48.sp)
                        Text(a.name, fontSize = 18.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun AnimalScreen(animal: Animal, speak: (String, String) -> Unit, onClose: () -> Unit) {
    val context = LocalContext.current
    val picture = context.resources.getIdentifier(animal.id, "drawable", context.packageName)
    var tap by remember { mutableStateOf(0) }
    // res/raw/video_animal_<id>.mp4 থাকলে ভিডিও চলবে
    val video = context.resources.getIdentifier("video_animal_" + animal.id, "raw", context.packageName)
    var recording by remember { mutableStateOf(false) }
    val key = "animal_" + animal.id
    val sound = rememberVoice(key) { speak(animal.call, "bn") }

    LaunchedEffect(tap) {
        speak(animal.name, "bn")
        delay(1500)
        sound()
    }
    BackHandler { speak("", "bn"); onClose() }

    val move = rememberInfiniteTransition(label = "walk")
    val walk by move.animateFloat(0f, 2f, infiniteRepeatable(tween(6000, easing = LinearEasing)), label = "x")
    val step by move.animateFloat(-1f, 1f, infiniteRepeatable(tween(350), RepeatMode.Reverse), label = "step")
    val going = walk < 1f
    val place = if (going) walk else 2f - walk

    Column(
        Modifier.fillMaxSize().background(Color(0xFFB3E5FC)).clickable { tap++ }.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = { speak("", "bn"); onClose() }) { Text("⬅ ফিরে যাই") }
        BoxWithConstraints(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
            val moving = Modifier.offset(x = maxWidth * 0.3f * (place - 0.5f)).graphicsLayer {
                scaleX = if (going) -1f else 1f
                rotationZ = step * 6f
                translationY = step * 18f
            }
            if (video != 0) {
                AndroidView(
                    factory = { c ->
                        VideoView(c).apply {
                            setVideoURI(Uri.parse("android.resource://${c.packageName}/$video"))
                            setOnPreparedListener {
                                it.isLooping = true
                                it.setVolume(0f, 0f)
                                start()
                            }
                        }
                    },
                    modifier = Modifier.fillMaxSize()
                )
            } else if (picture != 0) {
                Image(painterResource(picture), animal.name, moving.fillMaxWidth(0.75f).aspectRatio(1f))
            } else {
                Text(animal.emoji, fontSize = 170.sp, modifier = moving)
            }
        }
        Text(animal.name, fontSize = 44.sp, color = Color(0xFF1B5E20))
        OutlinedButton(onClick = { speak("", "bn"); recording = true }) { Text("🎙 আসল ডাক রেকর্ড") }
    }
    if (recording) RecordDialog(animal.name, key) { recording = false }
}
