package com.littlelemon.app
import android.util.Patterns
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable fun Onboarding(register:(String,String,String)->Unit) {
 var first by rememberSaveable { mutableStateOf("") }; var last by rememberSaveable { mutableStateOf("") }; var email by rememberSaveable { mutableStateOf("") }; var error by rememberSaveable { mutableStateOf(false) }
 Column(Modifier.fillMaxSize().imePadding().verticalScroll(rememberScrollState())) {
  Header()
  Text("Let's get to know you", Modifier.fillMaxWidth().background(Green).padding(32.dp), color=Color.White, style=MaterialTheme.typography.headlineSmall)
  Column(Modifier.padding(24.dp), verticalArrangement=Arrangement.spacedBy(18.dp)) {
   Text("Personal information", style=MaterialTheme.typography.titleLarge)
   OutlinedTextField(first,{first=it},label={Text("First name")},singleLine=true,modifier=Modifier.fillMaxWidth())
   OutlinedTextField(last,{last=it},label={Text("Last name")},singleLine=true,modifier=Modifier.fillMaxWidth())
   OutlinedTextField(email,{email=it},label={Text("Email")},singleLine=true,keyboardOptions=KeyboardOptions(keyboardType=KeyboardType.Email),modifier=Modifier.fillMaxWidth())
   if(error) Text("Enter both names and a valid email address.",color=MaterialTheme.colorScheme.error)
   Spacer(Modifier.height(32.dp))
   YellowButton("Register") { error=first.isBlank() || last.isBlank() || !Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches(); if(!error) register(first.trim(),last.trim(),email.trim()) }
  }
 }
}
@Preview(showBackground=true) @Composable fun OnboardingPreview(){ MaterialTheme { Onboarding { _,_,_-> } } }
