package com.josephnyongesa.joesfirstapp.ui.theme.screens.intent

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.MediaStore
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.core.app.ActivityCompat.startActivityForResult
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.josephnyongesa.joesfirstapp.navigation.ROUTE_DASHBOARD
import com.josephnyongesa.joesfirstapp.navigation.ROUTE_HOME

@SuppressLint("UseKtx")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IntentScreen(navController: NavHostController) {
    val context = LocalContext.current
    val colorScheme = MaterialTheme.colorScheme

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("System Intents", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.navigate(ROUTE_HOME) }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorScheme.primary,
                    titleContentColor = colorScheme.onPrimary,
                    navigationIconContentColor = colorScheme.onPrimary
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Device Integration",
                style = MaterialTheme.typography.headlineSmall,
                color = colorScheme.onBackground,
                fontWeight = FontWeight.Bold
            )
            
            Text(
                text = "Use these buttons to interact with system features.",
                style = MaterialTheme.typography.bodyMedium,
                color = colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(8.dp))

            IntentButton(
                text = "CAMERA",
                icon = Icons.Default.PlayArrow,
                onClick = {
                    val takePicture = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                    startActivityForResult(context as Activity, takePicture, 1, null)
                }
            )

            IntentButton(
                text = "SMS",
                icon = Icons.Default.MailOutline,
                onClick = {
                    val uri = Uri.parse("smsto:07456789")
                    val intent = Intent(Intent.ACTION_SENDTO, uri)
                    intent.putExtra("Hello", "How is today's weather")
                    context.startActivity(intent)
                }
            )

            IntentButton(
                text = "CALL",
                icon = Icons.Default.Call,
                onClick = {
                    val intent = Intent(Intent.ACTION_CALL, Uri.parse("tel:+254700000000"))
                    if (ContextCompat.checkSelfPermission(context, android.Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(context as Activity, arrayOf(android.Manifest.permission.CALL_PHONE), 1)
                    } else {
                        context.startActivity(intent)
                    }
                }
            )

            IntentButton(
                text = "STK",
                icon = Icons.Default.List,
                onClick = {
                    val simToolKitLaunchIntent = context.packageManager.getLaunchIntentForPackage("com.android.stk")
                    simToolKitLaunchIntent?.let { context.startActivity(it) }
                }
            )

            IntentButton(
                text = "DIAL",
                icon = Icons.Default.Phone,
                onClick = {
                    val phone = "+254700000000"
                    val intent = Intent(Intent.ACTION_DIAL, Uri.fromParts("tel", phone, null))
                    context.startActivity(intent)
                }
            )

            IntentButton(
                text = "SHARE",
                icon = Icons.Default.Share,
                onClick = {
                    val shareIntent = Intent(Intent.ACTION_SEND)
                    shareIntent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
                    shareIntent.type = "text/plain"
                    shareIntent.putExtra(Intent.EXTRA_TEXT, "Hey, download this app!")
                    context.startActivity(shareIntent)
                }
            )
            IntentButton(
                text = "DASHBOARD",
                icon = Icons.Default.Menu,
                onClick = {navController.navigate(ROUTE_DASHBOARD)}
            )

            IntentButton(
                text = "GO BACK",
                icon = Icons.Default.ArrowBack,
                onClick = { navController.navigate(ROUTE_HOME) }
            )
        }
    }
}

@Composable
fun IntentButton(text: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().height(56.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
        )
    ) {
        Icon(imageVector = icon, contentDescription = null)
        Spacer(modifier = Modifier.width(12.dp))
        Text(text, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Preview(showBackground = true)
@Composable
private fun IntentPrev() {
    IntentScreen(rememberNavController())
}
