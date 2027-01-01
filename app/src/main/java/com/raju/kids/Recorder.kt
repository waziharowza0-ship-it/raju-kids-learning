package com.raju.kids

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.media.MediaPlayer
import android.media.MediaRecorder
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.io.File

fun voiceFile(context: Context, key: String) = File(context.filesDir, "voice_$key.m4a")

fun playFile(file: File) {
    val player = MediaPlayer()
    try {
        player.setDataSource(file.absolutePath)
        player.setOnCompletionListener { it.release() }
        player.prepare()
        player.start()
    } catch (e: Exception) {
        player.release()
    }
}

@Composable
fun RecordPage(onBack: () -> Unit) {
    var tab by remember { mutableStateOf(0) }
    var chosen by remember { mutableStateOf<Pair<String, String>?>(null) }
    var version by remember { mutableStateOf(0) }
    val context = LocalContext.current
    BackHandler(onBack = onBack)

    fun key(prefix: String, i: Int) = prefix + (i + 1).toString().padStart(2, '0')
    val groups = listOf(
        "স্বরবর্ণ" to vowelLessons.mapIndexed { i, l -> l.letter to key("sor_", i) },
        "ব্যঞ্জনবর্ণ" to consonantLessons.mapIndexed { i, l -> l.letter to key("ben_", i) },
        "ABC" to ('A'..'Z').map { it.toString() to "en_" + it.lowercaseChar() }
    )

    Column(Modifier.fillMaxSize().background(Color(0xFFFFF8E8)).padding(12.dp)) {
        Button(onClick = onBack) { Text("🏠 ভয়েস রেকর্ড") }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            groups.forEachIndexed { i, g -> OutlinedButton(onClick = { tab = i }) { Text(g.first) } }
        }
        LazyVerticalGrid(GridCells.Fixed(4), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(groups[tab].second) { item ->
                val done = version >= 0 && voiceFile(context, item.second).exists()
                Button(
                    onClick = { chosen = item },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (done) Color(0xFF2E7D32) else Color(0xFF757575)
                    )
                ) { Text(item.first, fontSize = 24.sp) }
            }
        }
    }
    chosen?.let { (letter, key) ->
        RecordDialog(letter, key) { chosen = null; version++ }
    }
}

@Composable
private fun RecordDialog(letter: String, key: String, onClose: () -> Unit) {
    val context = LocalContext.current
    val file = voiceFile(context, key)
    val temp = File(context.filesDir, "recording.m4a")
    var recorder by remember { mutableStateOf<MediaRecorder?>(null) }
    var saved by remember { mutableStateOf(file.exists()) }

    fun start() {
        val r = MediaRecorder()
        try {
            r.setAudioSource(MediaRecorder.AudioSource.MIC)
            r.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            r.setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
            r.setAudioEncodingBitRate(96000)
            r.setAudioSamplingRate(44100)
            r.setOutputFile(temp.absolutePath)
            r.prepare()
            r.start()
            recorder = r
        } catch (e: Exception) {
            r.release()
        }
    }

    fun stop() {
        val r = recorder ?: return
        try {
            r.stop()
            temp.copyTo(file, overwrite = true)
            saved = true
        } catch (e: Exception) {
            // খুব ছোট রেকর্ডিং: আগেরটাই থাকবে
        }
        r.release()
        recorder = null
    }

    val permission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {
        if (it) start()
    }
    DisposableEffect(Unit) { onDispose { recorder?.release() } }

    AlertDialog(
        onDismissRequest = onClose,
        title = { Text("$letter এর ভয়েস") },
        text = {
            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Button(onClick = {
                    if (recorder != null) stop()
                    else if (context.checkSelfPermission(Manifest.permission.RECORD_AUDIO) ==
                        PackageManager.PERMISSION_GRANTED
                    ) start()
                    else permission.launch(Manifest.permission.RECORD_AUDIO)
                }) { Text(if (recorder == null) "🎙 রেকর্ড" else "⏹ থামাই") }
                if (saved && recorder == null) {
                    OutlinedButton(onClick = { playFile(file) }) { Text("▶ শুনি") }
                    OutlinedButton(onClick = { file.delete(); saved = false }) { Text("🗑 মুছি") }
                }
            }
        },
        confirmButton = { TextButton(onClick = onClose) { Text("শেষ") } }
    )
}
