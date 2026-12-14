package com.wow.app.ui

import android.app.Application
import androidx.compose.runtime.*
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.wow.app.data.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class WowViewModel(app: Application) : AndroidViewModel(app) {
    private val dao = Room.databaseBuilder(app, Db::class.java, "wow.db").build().msgs()
    private val identity = Identity(app)
    val messages = dao.all()
    val wowId = identity.wowId
    var name by mutableStateOf(identity.name); private set
    var typing by mutableStateOf(false); private set

    fun rename(v: String) { if (v.isNotBlank()) { identity.name = v; name = identity.name } }
    fun delete(m: Msg) = viewModelScope.launch { dao.delete(m) }
    fun send(text: String, onSaved: (Long) -> Unit) = viewModelScope.launch {
        onSaved(dao.add(Msg(text = text, mine = true)))
        delay(700); typing = true; delay((900L..2200L).random())
        dao.add(Msg(text = replies.random(), mine = false)); typing = false
    }
    private val replies = listOf("¡Señal recibida! 📡", "Wow! 👀", "Te leo fuerte y claro.", "Interesante… cuéntame más ✨",
        "En 1977 un radiotelescopio captó una señal tan llamativa que alguien anotó «Wow!» al margen. Todavía se debate qué la produjo. 🔭", "Soy un bot de prueba 🤖, pero escucho con gusto.")
}
