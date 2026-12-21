package com.prestapp.app.data.firebase

import com.prestapp.app.core.resultado.ErrorDominio
import com.prestapp.app.core.resultado.Resultado
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.tasks.await

class FirestoreDataSource {
    private val firestore: FirebaseFirestore by lazy { FirebaseFirestore.getInstance() }

    suspend fun crearUsuario(uid: String, datos: Map<String, Any>): Resultado<Unit> = try {
        firestore.collection(COLECCION_USUARIOS).document(uid).set(datos).await()
        Resultado.Exito(Unit)
    } catch (excepcion: FirebaseFirestoreException) {
        val error = if (excepcion.code == FirebaseFirestoreException.Code.UNAVAILABLE) {
            ErrorDominio.SinConexion
        } else {
            ErrorDominio.ErrorDesconocido
        }
        Resultado.Error(error)
    } catch (excepcion: CancellationException) {
        throw excepcion
    } catch (excepcion: Exception) {
        Resultado.Error(ErrorDominio.ErrorDesconocido)
    }

    private companion object {
        const val COLECCION_USUARIOS = "usuarios"
    }
}
