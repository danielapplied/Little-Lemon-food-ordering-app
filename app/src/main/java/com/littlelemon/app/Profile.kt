package com.littlelemon.app
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable fun Profile(first:String,last:String,email:String,back:()->Unit,logout:()->Unit) {
 Column(Modifier.fillMaxSize()) {
  Header(back=back)
  Column(Modifier.weight(1f).padding(24.dp),verticalArrangement=Arrangement.spacedBy(22.dp)) {
   Text("Profile information:",style=MaterialTheme.typography.headlineSmall)
   for((label,value) in listOf("First name" to first,"Last name" to last,"Email" to email)) {
    Column { Text(label,style=MaterialTheme.typography.labelMedium); Surface(Modifier.fillMaxWidth(),shape=MaterialTheme.shapes.small, border=androidx.compose.foundation.BorderStroke(1.dp,androidx.compose.ui.graphics.Color.LightGray)) { Text(value,Modifier.padding(14.dp)) } }
   }
  }
  Box(Modifier.padding(24.dp)) { YellowButton("Log out",logout) }
 }
}
@Preview(showBackground=true) @Composable fun ProfilePreview(){ MaterialTheme { Profile("Tilly","Doe","tilly@example.com",{}, {}) } }
