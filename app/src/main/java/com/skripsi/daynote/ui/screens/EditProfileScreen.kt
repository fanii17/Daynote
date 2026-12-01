
package com.skripsi.daynote.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.skripsi.daynote.ui.components.ProfileAvatar
import com.skripsi.daynote.viewModel.UserProfile

private val Cream = Color(0xFFFAF8F2)
private val Sage = Color(0xFF82977A)
private val DarkGreen = Color(0xFF405442)
private val Muted = Color(0xFF899087)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileScreen(
    profile: UserProfile,
    onSave: (
        nama: String,
        username: String,
        email: String,
        phone: String,
        bio: String,
        avatarUri: String
    ) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current

    var nama by remember(profile.nama) {
        mutableStateOf(profile.nama)
    }

    var username by remember(profile.username) {
        mutableStateOf(profile.username.removePrefix("@"))
    }

    var email by remember(profile.email) {
        mutableStateOf(profile.email)
    }

    var phone by remember(profile.phone) {
        mutableStateOf(profile.phone)
    }

    var bio by remember(profile.bio) {
        mutableStateOf(profile.bio)
    }

    var avatarUri by remember(profile.avatarUri) {
        mutableStateOf(profile.avatarUri)
    }

    var nameError by remember {
        mutableStateOf(false)
    }

    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            runCatching {
                context.contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            }

            avatarUri = uri.toString()
        }
    }

    Scaffold(
        containerColor = Cream,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Edit Profil",
                        color = DarkGreen,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Kembali",
                            tint = DarkGreen
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Cream
                )
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            ProfileAvatar(
                photoUri = avatarUri,
                name = nama,
                size = 104.dp,
                colorIndex = profile.avatarColorIndex
            )

            TextButton(
                onClick = {
                    imagePicker.launch(arrayOf("image/*"))
                }
            ) {
                Text(
                    text = "📷 Ubah Foto Profil",
                    color = Sage,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(11.dp)
            ) {

                OutlinedTextField(
                    value = nama,
                    onValueChange = {
                        nama = it
                        nameError = false
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text("Nama lengkap")
                    },
                    singleLine = true,
                    isError = nameError,
                    supportingText = if (nameError) {
                        {
                            Text("Nama tidak boleh kosong")
                        }
                    } else {
                        null
                    },
                    shape = RoundedCornerShape(14.dp)
                )

                OutlinedTextField(
                    value = username,
                    onValueChange = {
                        username = it.removePrefix("@")
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text("Username")
                    },
                    prefix = {
                        Text("@")
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp)
                )

                OutlinedTextField(
                    value = email,
                    onValueChange = {
                        email = it
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text("Email")
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp)
                )

                OutlinedTextField(
                    value = phone,
                    onValueChange = {
                        phone = it
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text("Nomor telepon")
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp)
                )

                OutlinedTextField(
                    value = bio,
                    onValueChange = {
                        bio = it
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text("Bio")
                    },
                    minLines = 3,
                    maxLines = 4,
                    shape = RoundedCornerShape(14.dp)
                )
            }

            Button(
                onClick = {
                    nameError = nama.isBlank()

                    if (!nameError) {
                        onSave(
                            nama.trim(),
                            username.trim().removePrefix("@"),
                            email.trim(),
                            phone.trim(),
                            bio.trim(),
                            avatarUri
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Sage
                )
            ) {
                Text(
                    text = "Simpan Perubahan",
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Text(
                text = "Informasi profil disimpan secara lokal di perangkat.",
                color = Muted,
                style = MaterialTheme.typography.labelSmall
            )

            Spacer(
                modifier = Modifier.height(18.dp)
            )
        }
    }
}
