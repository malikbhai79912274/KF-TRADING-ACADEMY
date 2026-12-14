package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.SkillLevel
import com.example.model.ThemePreference
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "kf_academy_prefs")

data class UserPrefsState(
    val skillLevel: SkillLevel = SkillLevel.BOTH,
    val themePreference: ThemePreference = ThemePreference.DARK,
    val completedLessons: Set<String> = emptySet(),
    val bestQuizScore: Int = 0
)

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val SKILL_LEVEL = stringPreferencesKey("skill_level")
        val THEME_PREF = stringPreferencesKey("theme_pref")
        val COMPLETED_LESSONS = stringSetPreferencesKey("completed_lessons")
        val BEST_QUIZ_SCORE = intPreferencesKey("best_quiz_score")
    }

    val userPrefs: Flow<UserPrefsState> = context.dataStore.data.map { prefs ->
        val skill = prefs[Keys.SKILL_LEVEL]?.let { name ->
            SkillLevel.entries.firstOrNull { it.name == name }
        } ?: SkillLevel.BOTH

        val theme = prefs[Keys.THEME_PREF]?.let { name ->
            ThemePreference.entries.firstOrNull { it.name == name }
        } ?: ThemePreference.DARK

        UserPrefsState(
            skillLevel = skill,
            themePreference = theme,
            completedLessons = prefs[Keys.COMPLETED_LESSONS] ?: emptySet(),
            bestQuizScore = prefs[Keys.BEST_QUIZ_SCORE] ?: 0
        )
    }

    suspend fun setSkillLevel(level: SkillLevel) {
        context.dataStore.edit { it[Keys.SKILL_LEVEL] = level.name }
    }

    suspend fun setThemePreference(theme: ThemePreference) {
        context.dataStore.edit { it[Keys.THEME_PREF] = theme.name }
    }

    suspend fun toggleLessonCompleted(lessonId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_LESSONS]?.toMutableSet() ?: mutableSetOf()
            if (current.contains(lessonId)) {
                current.remove(lessonId)
            } else {
                current.add(lessonId)
            }
            prefs[Keys.COMPLETED_LESSONS] = current
        }
    }

    suspend fun markLessonCompleted(lessonId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_LESSONS]?.toMutableSet() ?: mutableSetOf()
            current.add(lessonId)
            prefs[Keys.COMPLETED_LESSONS] = current
        }
    }

    suspend fun updateBestQuizScore(scorePercent: Int) {
        context.dataStore.edit { prefs ->
            val prev = prefs[Keys.BEST_QUIZ_SCORE] ?: 0
            if (scorePercent > prev) {
                prefs[Keys.BEST_QUIZ_SCORE] = scorePercent
            }
        }
    }
}
