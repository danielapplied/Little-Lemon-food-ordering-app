package com.littlelemon.app
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import java.util.Locale
import kotlinx.coroutines.CancellationException

@Composable fun Home(db:MenuDatabase,profile:()->Unit) {
 val dishes by db.menu().observe().collectAsState(initial=emptyList())
 var search by rememberSaveable { mutableStateOf("") }; var category by rememberSaveable { mutableStateOf("All") }
 var loading by remember { mutableStateOf(true) }; var failed by remember { mutableStateOf(false) }; var retry by remember { mutableIntStateOf(0) }
 LaunchedEffect(retry) { loading=true; failed=false; try { MenuRepository.refresh(db) } catch(e:CancellationException){throw e} catch(e:Exception){failed=true} finally {loading=false} }
 val filtered=dishes.filter { it.title.contains(search.trim(),true) && (category=="All" || it.category.trim().lowercase().trimEnd('s')==category.lowercase().trimEnd('s')) }
 Column(Modifier.fillMaxSize()) {
  Header(profile=profile)
  LazyColumn(Modifier.fillMaxSize()) {
   item { Column(Modifier.fillMaxWidth().background(Green).padding(16.dp)) {
    Text("Little Lemon",color=Yellow,fontSize=38.sp,fontWeight=FontWeight.Bold)
    Text("Chicago",color=Color.White,fontSize=24.sp)
    Row(Modifier.padding(vertical=12.dp)) {
     Text("We are a family owned Mediterranean restaurant, focused on traditional recipes served with a modern twist.",Modifier.weight(1f).padding(end=12.dp),color=Color.White)
     Image(painterResource(R.drawable.hero),"Mediterranean food",Modifier.size(110.dp).clip(RoundedCornerShape(12.dp)),contentScale=ContentScale.Crop)
    }
    OutlinedTextField(search,{search=it},placeholder={Text("Enter search phrase")},singleLine=true,modifier=Modifier.fillMaxWidth(),colors=OutlinedTextFieldDefaults.colors(focusedContainerColor=Color.White,unfocusedContainerColor=Color.White))
   } }
   item { Column(Modifier.padding(16.dp)) {
    Text("ORDER FOR DELIVERY!",fontWeight=FontWeight.Bold,fontSize=20.sp)
    LazyRow(horizontalArrangement=Arrangement.spacedBy(8.dp)) { items(listOf("All","Starters","Mains","Desserts","Drinks")) { name -> FilterChip(selected=category==name,onClick={category=name},label={Text(name)}) } }
    if(loading) LinearProgressIndicator(Modifier.fillMaxWidth())
    if(failed) { Text(if(dishes.isEmpty()) "Menu unavailable. Check your internet connection." else "Offline: showing saved menu."); TextButton(onClick={retry++}) { Text("Retry") } }
    if(!loading && !failed && filtered.isEmpty()) Text("No matching dishes.")
   } }
   items(filtered,key={it.id}) { dish -> Column(Modifier.padding(horizontal=16.dp)) {
    HorizontalDivider()
    Row(Modifier.padding(vertical=14.dp)) {
     Column(Modifier.weight(1f).padding(end=12.dp)) { Text(dish.title,fontWeight=FontWeight.Bold,fontSize=18.sp); Text(dish.description,maxLines=3,color=Green); Text(String.format(Locale.US,"$%.2f",dish.price),Modifier.padding(top=8.dp),fontWeight=FontWeight.SemiBold) }
     AsyncImage(model=dish.image,contentDescription=dish.title,modifier=Modifier.size(90.dp).clip(RoundedCornerShape(8.dp)),contentScale=ContentScale.Crop,placeholder=painterResource(R.drawable.hero),error=painterResource(R.drawable.hero))
    }
   } }
  }
 }
}
