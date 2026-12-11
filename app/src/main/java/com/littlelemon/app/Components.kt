package com.littlelemon.app
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.clickable
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable fun Header(profile: (() -> Unit)? = null, back: (() -> Unit)? = null) {
 Box(Modifier.fillMaxWidth().height(76.dp).padding(horizontal=16.dp), contentAlignment=Alignment.Center) {
  Image(painterResource(R.drawable.logo), "Little Lemon logo", Modifier.width(170.dp).height(48.dp))
  if(profile != null) Image(painterResource(R.drawable.profile), "Open profile", Modifier.align(Alignment.CenterEnd).size(44.dp).clickable(onClick=profile))
  if(back != null) TextButton(onClick=back, modifier=Modifier.align(Alignment.CenterStart)) { Text("Back") }
 }
}
@Composable fun YellowButton(label:String, action:()->Unit) {
 Button(onClick=action, modifier=Modifier.fillMaxWidth().height(52.dp), colors=ButtonDefaults.buttonColors(containerColor=Yellow,contentColor=Color.Black)) { Text(label) }
}
