package com.wow.app.data

import android.content.Context
import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity data class Msg(@PrimaryKey(autoGenerate = true) val id: Long = 0, val text: String, val mine: Boolean, val time: Long = System.currentTimeMillis())

@Dao interface MsgDao {
    @Query("SELECT * FROM Msg ORDER BY id DESC") fun all(): Flow<List<Msg>>
    @Insert suspend fun add(m: Msg): Long
    @Delete suspend fun delete(m: Msg)
}
@Database(entities = [Msg::class], version = 1, exportSchema = false)
abstract class Db : RoomDatabase() { abstract fun msgs(): MsgDao }

/** Identidad local. El WOW! ID aún no se reserva en un servidor. */
class Identity(context: Context) {
    private val p = context.getSharedPreferences("identity", Context.MODE_PRIVATE)
    var name: String
        get() = p.getString("name", "") ?: ""
        set(v) = p.edit().putString("name", v.trim().take(30)).apply()
    val wowId: String = p.getString("id", null) ?: ("WOW-" + (1..8).map { "ABCDEFGHJKLMNPQRSTUVWXYZ23456789".random() }.joinToString("")).also { p.edit().putString("id", it).apply() }
}
