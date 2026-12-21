package com.prestapp.app.data.firebase

import com.prestapp.app.core.resultado.ErrorDominio
import com.prestapp.app.core.resultado.Resultado
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.tasks.await

class AuthDataSource {
    private val firebaseAuth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }

    suspend fun registrar(correo: String, contrasena: String): Resultado<String> = try {
        val resultado = firebaseAuth.createUserWithEmailAndPassword(correo, contrasena).await()
        val uid = resultado.user?.uid
        if (uid != null) {
            Resultado.Exito(uid)
        } else {
            Resultado.Error(ErrorDominio.ErrorDesconocido)
        }
    } catch (excepcion: FirebaseNetworkException) {
        Resultado.Error(ErrorDominio.SinConexion)
    } catch (excepcion: FirebaseAuthException) {
        Resultado.Error(errorDeRegistro(excepcion.errorCode))
    } catch (excepcion: CancellationException) {
        throw excepcion
    } catch (excepcion: Exception) {
        Resultado.Error(ErrorDominio.ErrorDesconocido)
    }

    suspend fun iniciarSesion(correo: String, contrasena: String): Resultado<String> = try {
        val resultado = firebaseAuth.signInWithEmailAndPassword(correo, contrasena).await()
        val uid = resultado.user?.uid
        if (uid != null) {
            Resultado.Exito(uid)
        } else {
            Resultado.Error(ErrorDominio.CredencialesInvalidas)
        }
    } catch (excepcion: FirebaseNetworkException) {
        Resultado.Error(ErrorDominio.SinConexion)
    } catch (excepcion: FirebaseAuthException) {
        Resultado.Error(errorDeInicioSesion(excepcion.errorCode))
    } catch (excepcion: CancellationException) {
        throw excepcion
    } catch (excepcion: Exception) {
        Resultado.Error(ErrorDominio.ErrorDesconocido)
    }

    suspend fun eliminarCuentaActual(): Resultado<Unit> = try {
        val usuario = firebaseAuth.currentUser
        if (usuario == null) {
            Resultado.Error(ErrorDominio.ErrorDesconocido)
        } else {
            usuario.delete().await()
            Resultado.Exito(Unit)
        }
    } catch (excepcion: FirebaseNetworkException) {
        Resultado.Error(ErrorDominio.SinConexion)
    } catch (excepcion: CancellationException) {
        throw excepcion
    } catch (excepcion: Exception) {
        Resultado.Error(ErrorDominio.ErrorDesconocido)
    }

    fun uidActual(): String? = firebaseAuth.currentUser?.uid

    private fun errorDeRegistro(codigo: String?): ErrorDominio = when (codigo) {
        "ERROR_EMAIL_ALREADY_IN_USE" -> ErrorDominio.CorreoYaRegistrado
        "ERROR_NETWORK_REQUEST_FAILED",
        "auth/network-request-failed",
        -> ErrorDominio.SinConexion
        else -> ErrorDominio.ErrorDesconocido
    }

    private fun errorDeInicioSesion(codigo: String?): ErrorDominio = when (codigo) {
        "ERROR_NETWORK_REQUEST_FAILED",
        "auth/network-request-failed",
        -> ErrorDominio.SinConexion
        "ERROR_INVALID_LOGIN_CREDENTIALS",
        "ERROR_INVALID_CREDENTIAL",
        "ERROR_WRONG_PASSWORD",
        "ERROR_USER_NOT_FOUND",
        "ERROR_INVALID_EMAIL",
        -> ErrorDominio.CredencialesInvalidas
        else -> ErrorDominio.ErrorDesconocido
    }
}
