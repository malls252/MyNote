package com.dosen.mynotemaster.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.outlined.PushPin
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import com.dosen.mynotemaster.navigation.Screen
import com.dosen.mynotemaster.viewmodel.NoteViewModel

// Daftar warna pilihan untuk sticky notes
val NoteColors = listOf(
    Color(0xFFFFFFFF), // Putih (Default)
    Color(0xFFFFF475), // Kuning
    Color(0xFFFFD8D8), // Merah Muda
    Color(0xFFCCFF90), // Hijau Muda
    Color(0xFFAECBFA), // Biru Muda
    Color(0xFFD7AEFB), // Ungu Muda
)

/**
 * EditorScreen melayani DUA mode dengan satu kode (DRY):
 * - noteId == NO_ID → CREATE : mulai dari teks kosong
 * - noteId != NO_ID → EDIT   : muat isi catatan lama sebagai teks awal
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditorScreen(
    viewModel: NoteViewModel,
    noteId: Long,
    onNavigateBack: () -> Unit
) {
    val isEditMode = noteId != Screen.Editor.NO_ID
    val existingNote = if (isEditMode) viewModel.getNoteById(noteId) else null

    // State teks bersifat LOKAL di layar ini
    var textContent by rememberSaveable {
        mutableStateOf(existingNote?.content.orEmpty())
    }

    // State warna
    var selectedColor by rememberSaveable {
        mutableIntStateOf(existingNote?.color ?: NoteColors[0].toArgb())
    }

    // State pin
    var isPinned by rememberSaveable {
        mutableStateOf(existingNote?.isPinned ?: false)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(if (isEditMode) "Edit Catatan" else "Catatan Baru")
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali tanpa menyimpan"
                        )
                    }
                },
                actions = {
                    // Tombol Pin
                    IconButton(onClick = { isPinned = !isPinned }) {
                        Icon(
                            imageVector = if (isPinned) Icons.Filled.PushPin else Icons.Outlined.PushPin,
                            contentDescription = "Pin catatan"
                        )
                    }
                    // Tombol SIMPAN (✓)
                    IconButton(
                        onClick = {
                            viewModel.saveNote(
                                id = if (isEditMode) noteId else null,
                                content = textContent,
                                color = selectedColor,
                                isPinned = isPinned
                            )
                            onNavigateBack()
                        },
                        enabled = textContent.isNotBlank()
                    ) {
                        Icon(Icons.Filled.Check, contentDescription = "Simpan catatan")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(selectedColor))
        ) {
            // Pemilih Warna (Horizontal)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                NoteColors.forEach { color ->
                    val colorInt = color.toArgb()
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(color)
                            .border(
                                width = if (selectedColor == colorInt) 3.dp else 1.dp,
                                color = if (selectedColor == colorInt)
                                    MaterialTheme.colorScheme.primary
                                else
                                    Color.Gray.copy(alpha = 0.5f),
                                shape = CircleShape
                            )
                            .clickable { selectedColor = colorInt }
                    )
                }
            }

            // TextField memenuhi sisa layar
            TextField(
                value = textContent,
                onValueChange = { newText -> textContent = newText },
                modifier = Modifier.fillMaxSize(),
                placeholder = { Text("Tulis catatanmu di sini...") },
                textStyle = MaterialTheme.typography.bodyLarge,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )
        }
    }
}