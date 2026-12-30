package com.raju.kids

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog

/** লেখার অনুশীলন: হালকা অক্ষরের উপর আঙুল বুলিয়ে লেখা */
@Composable
fun WriteButton(letter: String, modifier: Modifier = Modifier) {
    var open by remember(letter) { mutableStateOf(false) }
    Button(onClick = { open = true }, modifier = modifier) { Text("✏️ লিখি") }
    if (!open) return

    val lines = remember { mutableStateListOf<Pair<Offset, Offset>>() }
    Dialog(onDismissRequest = { open = false }) {
        Column(
            Modifier.background(Color.White).padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                Modifier.fillMaxWidth().aspectRatio(1f).clipToBounds(),
                contentAlignment = Alignment.Center
            ) {
                Text(letter, fontSize = 180.sp, color = Color(0x33000000))
                Canvas(
                    Modifier.fillMaxSize().pointerInput(Unit) {
                        detectDragGestures { change, drag ->
                            change.consume()
                            lines.add(change.position - drag to change.position)
                        }
                    }
                ) {
                    lines.forEach { (a, b) ->
                        drawLine(Color.Red, a, b, 14.dp.toPx(), StrokeCap.Round)
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(onClick = { lines.clear() }) { Text("মুছি") }
                Button(onClick = { open = false }) { Text("শেষ") }
            }
        }
    }
}

@Composable
fun EnglishDetailPage(
    item: LearnItem,
    speak: (String, String) -> Unit,
    onBack: () -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {
    val say = { speak("${item.letter}. ${item.letter} for ${item.word}", "en") }
    LaunchedEffect(item.letter) { say() }

    Column(
        Modifier.fillMaxSize().background(Color(0xFFBDE7FF)).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = onBack, modifier = Modifier.align(Alignment.End)) { Text("🏠") }
        Text(item.letter, fontSize = 150.sp, color = Color(0xFFD32F2F))
        Image(
            painterResource(englishImage(item.letter)),
            contentDescription = item.word,
            modifier = Modifier.weight(1f).fillMaxWidth()
        )
        Text("${item.letter} for ${item.word}", fontSize = 30.sp, color = Color(0xFF5D4037))
        WriteButton(item.letter)
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(onClick = onPrevious) { Text("◀") }
            Button(onClick = { say() }) { Text("🔊") }
            Button(onClick = onNext) { Text("▶") }
        }
    }
}
