package com.example.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.plannerPrefsDataStore by preferencesDataStore(name = "plano_mensal_prefs")

data class SavedTeacherPrefs(
    val unidadeEscolar: String = "",
    val professor: String = "",
    val customGeneros: Set<String> = emptySet(),
    val customRecursos: Set<String> = emptySet(),
    val customAvaliacoes: Set<String> = emptySet()
)

class UserPrefsRepository(private val context: Context) {

    private object Keys {
        val UNIDADE_ESCOLAR = stringPreferencesKey("unidade_escolar")
        val PROFESSOR = stringPreferencesKey("professor")
        val CUSTOM_GENEROS = stringSetPreferencesKey("custom_generos")
        val CUSTOM_RECURSOS = stringSetPreferencesKey("custom_recursos")
        val CUSTOM_AVALIACOES = stringSetPreferencesKey("custom_avaliacoes")
    }

    val prefsFlow: Flow<SavedTeacherPrefs> = context.plannerPrefsDataStore.data.map { prefs ->
        SavedTeacherPrefs(
            unidadeEscolar = prefs[Keys.UNIDADE_ESCOLAR] ?: "",
            professor = prefs[Keys.PROFESSOR] ?: "",
            customGeneros = prefs[Keys.CUSTOM_GENEROS] ?: emptySet(),
            customRecursos = prefs[Keys.CUSTOM_RECURSOS] ?: emptySet(),
            customAvaliacoes = prefs[Keys.CUSTOM_AVALIACOES] ?: emptySet()
        )
    }

    suspend fun saveTeacherInfo(unidadeEscolar: String, professor: String) {
        context.plannerPrefsDataStore.edit { prefs ->
            prefs[Keys.UNIDADE_ESCOLAR] = unidadeEscolar
            prefs[Keys.PROFESSOR] = professor
        }
    }

    suspend fun addCustomGenero(genero: String) {
        context.plannerPrefsDataStore.edit { prefs ->
            val current = prefs[Keys.CUSTOM_GENEROS] ?: emptySet()
            prefs[Keys.CUSTOM_GENEROS] = current + genero.trim()
        }
    }

    suspend fun addCustomRecurso(recurso: String) {
        context.plannerPrefsDataStore.edit { prefs ->
            val current = prefs[Keys.CUSTOM_RECURSOS] ?: emptySet()
            prefs[Keys.CUSTOM_RECURSOS] = current + recurso.trim()
        }
    }

    suspend fun addCustomAvaliacao(avaliacao: String) {
        context.plannerPrefsDataStore.edit { prefs ->
            val current = prefs[Keys.CUSTOM_AVALIACOES] ?: emptySet()
            prefs[Keys.CUSTOM_AVALIACOES] = current + avaliacao.trim()
        }
    }
}
