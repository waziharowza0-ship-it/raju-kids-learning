package com.raju.kids

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import android.app.Activity
import android.content.pm.ActivityInfo
import android.media.MediaPlayer
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog

/** res/raw/voice_<key> থাকলে রেকর্ড করা কণ্ঠ, না থাকলে ফোনের কণ্ঠ */
@Composable
fun rememberVoice(key: String, fallback: () -> Unit): () -> Unit {
    val context = LocalContext.current
    val player = remember(key) {
        val id = context.resources.getIdentifier("voice_$key", "raw", context.packageName)
        if (id != 0) MediaPlayer.create(context, id) else null
    }
    DisposableEffect(player) { onDispose { player?.release() } }
    return { if (player != null) { player.seekTo(0); player.start() } else fallback() }
}

/** page_<key>, page_<key>_2, page_<key>_3 ... যত খুশি ছবি */
@Composable
fun pageImages(key: String): List<Int> {
    val context = LocalContext.current
    fun id(name: String) = context.resources.getIdentifier(name, "drawable", context.packageName)
    return remember(key) {
        val first = id("page_$key")
        if (first == 0) emptyList()
        else listOf(first) + generateSequence(2) { it + 1 }
            .map { id("page_${key}_$it") }.takeWhile { it != 0 }.toList()
    }
}

@Composable
fun PicturePage(
    images: List<Int>,
    say: () -> Unit,
    onHome: () -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    overlay: (@Composable (Dp, Dp) -> Unit)? = null
) {
    val activity = LocalContext.current as? Activity
    BackHandler(onBack = onHome)
    var shown by remember(images) { mutableStateOf(0) }
    val painter = painterResource(images[shown])
    val ratio = painter.intrinsicSize.width / painter.intrinsicSize.height
    val tall = ratio < 1f
    DisposableEffect(tall) {
        activity?.requestedOrientation =
            if (tall) ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
            else ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE
        onDispose { activity?.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT }
    }

    Box(Modifier.fillMaxSize().background(Color.Black), contentAlignment = Alignment.Center) {
        BoxWithConstraints(Modifier.aspectRatio(ratio)) {
            Image(painter, null, Modifier.fillMaxSize(), contentScale = ContentScale.Fit)
            val w = maxWidth
            val h = maxHeight
            overlay?.invoke(w, h)
            @Composable
            fun zone(l: Float, t: Float, r: Float, b: Float, tap: () -> Unit) {
                Box(Modifier.offset(w * l, h * t).size(w * (r - l), h * (b - t)).clickable { tap() })
            }
            val next = { shown = (shown + 1) % images.size; say() }
            if (tall) {
                zone(0.82f, 0.02f, 0.98f, 0.11f, onHome)
                zone(0.02f, 0.90f, 0.20f, 0.99f, onPrevious)
                zone(0.81f, 0.90f, 0.99f, 0.99f, onNext)
                zone(0.33f, 0.90f, 0.49f, 0.99f, next)
                zone(0.51f, 0.90f, 0.67f, 0.99f, say)
                zone(0.81f, 0.56f, 0.99f, 0.88f, say)
            } else {
                zone(0.02f, 0.02f, 0.10f, 0.16f, onHome)
                zone(0.01f, 0.86f, 0.24f, 0.99f, onPrevious)
                zone(0.77f, 0.86f, 0.99f, 0.99f, onNext)
                zone(0.41f, 0.85f, 0.50f, 0.99f) { shown = (shown + 1) % images.size; say() }
                zone(0.52f, 0.85f, 0.61f, 0.99f, say)
                zone(0.89f, 0.26f, 0.995f, 0.86f, say)
            }
        }
    }
}

@Composable
fun WritePad(letter: String, onClose: () -> Unit) {
    val lines = remember(letter) { mutableStateListOf<Pair<Offset, Offset>>() }
    Dialog(onDismissRequest = onClose) {
        Column(
            Modifier.background(Color.White).padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(Modifier.fillMaxWidth().aspectRatio(1f).clipToBounds(), contentAlignment = Alignment.Center) {
                Text(letter, fontSize = 180.sp, color = Color(0x33000000))
                Canvas(Modifier.fillMaxSize().pointerInput(letter) {
                    detectDragGestures { change, drag ->
                        change.consume()
                        lines.add(change.position - drag to change.position)
                    }
                }) {
                    lines.forEach { (a, b) -> drawLine(Color.Red, a, b, 14.dp.toPx(), StrokeCap.Round) }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(onClick = { lines.clear() }) { Text("মুছি") }
                Button(onClick = onClose) { Text("শেষ") }
            }
        }
    }
}

@Composable
fun WritePage(onBack: () -> Unit) {
    var letter by remember { mutableStateOf<String?>(null) }
    var tab by remember { mutableStateOf(0) }
    BackHandler(onBack = onBack)
    val groups = listOf(
        "স্বরবর্ণ" to vowelLessons.map { it.letter },
        "ব্যঞ্জনবর্ণ" to consonantLessons.map { it.letter },
        "ABC" to ('A'..'Z').map { it.toString() }
    )
    Column(Modifier.fillMaxSize().background(Color(0xFFFFF8E8)).padding(12.dp)) {
        Button(onClick = onBack) { Text("🏠 লেখা শিখি") }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            groups.forEachIndexed { i, g -> OutlinedButton(onClick = { tab = i }) { Text(g.first) } }
        }
        LazyVerticalGrid(GridCells.Fixed(4), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(groups[tab].second) { item ->
                Button(onClick = { letter = item }) { Text(item, fontSize = 26.sp) }
            }
        }
    }
    letter?.let { WritePad(it) { letter = null } }
}

@Composable
fun EnglishDetailPage(
    item: LearnItem,
    speak: (String, String) -> Unit,
    onBack: () -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {
    val key = "en_" + item.letter.lowercase(java.util.Locale.US)
    val say = rememberVoice(key) { speak("${item.letter}. ${item.letter} for ${item.word}", "en") }
    LaunchedEffect(item.letter) { say() }
    val pages = pageImages(key)
    PicturePage(
        images = pages.ifEmpty { listOf(R.drawable.template_page) },
        say = say,
        onHome = onBack,
        onPrevious = onPrevious,
        onNext = onNext,
        overlay = if (pages.isNotEmpty()) null else { w, h ->
            LetterOverlay(
                w, h, "English Alphabet", item.letter, item.word,
                "${item.letter} for ${item.word}", "This is ${item.word}.",
                englishImage(item.letter), ""
            )
        }
    )
}

/** ছবির ডিজাইনের উপর প্রতিটি অক্ষরের নিজের লেখা ও ছবি (ছবির মাপ 1672x941) */
@Composable
fun LetterOverlay(
    w: Dp, h: Dp,
    title: String, letter: String, word: String, line: String, sentence: String,
    picture: Int, emoji: String
) {
    val density = LocalDensity.current
    val cream = Color(0xFFFFF0BF)
    val blue = Color(0xFF14258F)

    @Composable
    fun panel(
        l: Int, t: Int, r: Int, b: Int, text: String, size: Float,
        textColor: Color = blue, fill: Color = cream
    ) {
        val shape = RoundedCornerShape(h * 0.03f)
        Box(
            Modifier.offset(w * (l / 1672f), h * (t / 941f))
                .size(w * ((r - l) / 1672f), h * ((b - t) / 941f))
                .background(fill, shape)
                .border(h * 0.006f, Color(0xFFD99A3D), shape),
            contentAlignment = Alignment.Center
        ) {
            val font = with(density) { (h * (size / 941f)).toSp() }
            Text(
                text, fontSize = font, lineHeight = font * 1.2f, color = textColor,
                fontWeight = FontWeight.ExtraBold, textAlign = TextAlign.Center, maxLines = 1
            )
        }
    }

    panel(395, 12, 1235, 165, title, 72f)
    panel(1340, 25, 1650, 135, "$letter - $word", 40f)
    panel(420, 170, 880, 550, letter, 250f, Color(0xFFD71920), Color(0xFFFFFBD6))
    panel(900, 140, 1482, 660, if (picture == 0) emoji else "", 250f, fill = Color(0xFFF4FFE8))
    if (picture != 0) {
        Image(
            painterResource(picture), word,
            Modifier.offset(w * (915 / 1672f), h * (155 / 941f))
                .size(w * (552 / 1672f), h * (490 / 941f)),
            contentScale = ContentScale.Fit
        )
    }
    panel(370, 555, 965, 672, line, 62f)
    panel(405, 678, 1290, 808, sentence, 58f)
    panel(1512, 692, 1648, 742, "মনে রাখুন", 24f, Color.White, Color(0xFF8A1FD1))
}
