package com.littlelemon.app
import android.content.Context
import androidx.room.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.URL
import javax.net.ssl.HttpsURLConnection

@Entity(tableName="menu") data class Dish(@PrimaryKey val id:Int,val title:String,val description:String,val price:Double,val image:String,val category:String)
@Dao interface MenuDao {
 @Query("SELECT * FROM menu ORDER BY id") fun observe():Flow<List<Dish>>
 @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun insert(items:List<Dish>)
 @Query("DELETE FROM menu") suspend fun clear()
}
@Database(entities=[Dish::class],version=1,exportSchema=false) abstract class MenuDatabase:RoomDatabase(){
 abstract fun menu():MenuDao
 companion object { fun open(context:Context)=Room.databaseBuilder(context,MenuDatabase::class.java,"little-lemon.db").build() }
}
object MenuRepository {
 const val endpoint="https://raw.githubusercontent.com/Meta-Mobile-Developer-PC/Working-With-Data-API/main/menu.json"
 suspend fun refresh(db:MenuDatabase)=withContext(Dispatchers.IO){
  val connection=URL(endpoint).openConnection() as HttpsURLConnection
  connection.connectTimeout=10000; connection.readTimeout=10000
  val body=try { connection.inputStream.bufferedReader().use { it.readText() } } finally { connection.disconnect() }
  val array=JSONObject(body).getJSONArray("menu")
  val dishes=(0 until array.length()).map { i -> val o=array.getJSONObject(i); Dish(o.getInt("id"),o.getString("title"),o.getString("description"),o.getDouble("price"),o.getString("image"),o.getString("category")) }
  require(dishes.isNotEmpty())
  db.withTransaction { db.menu().clear(); db.menu().insert(dishes) }
 }
}
