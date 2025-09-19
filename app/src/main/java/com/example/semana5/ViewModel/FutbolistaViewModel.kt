package com.example.semana5.ViewModel

import androidx.lifecycle.ViewModel
import com.example.semana5.Model.Futbolista
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class FutbolistaViewModel : ViewModel() {
    private val db = FirebaseFirestore.getInstance()
    private val _futbolistas = MutableStateFlow<List<Futbolista>>(emptyList())
    val futbolistas: StateFlow<List<Futbolista>> = _futbolistas

    init {
        db.collection("futbolistas")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    // aquí podrías loggear el error si quieres
                    return@addSnapshotListener
                }
                val lista = snapshot?.documents?.map { doc ->
                    Futbolista(
                        nombre = doc.getString("nombre") ?: "",
                        edad = (doc.getLong("edad") ?: 0).toInt(),
                        equipo = doc.getString("equipo") ?: "",
                        id = doc.id
                    )
                } ?: emptyList()
                _futbolistas.value = lista
            }
    }

    fun agregarFutbolista(nombre: String, edad: Int, equipo: String, onSuccess: () -> Unit) {
        val futbolista = hashMapOf(
            "nombre" to nombre,
            "edad" to edad,
            "equipo" to equipo
        )

        db.collection("futbolistas")
            .add(futbolista)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener {
                // manejar error si quieres
            }
    }
}
