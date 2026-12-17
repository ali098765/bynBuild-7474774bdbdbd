package com.alad.app.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "fayrooz_settings")

data class VoiceOption(val id: String, val label: String, val tag: String, val isFemale: Boolean)
data class VoiceStyleOption(val id: String, val label: String, val promptInstruction: String)

class UserPreferencesRepository(private val context: Context) {

    companion object {
        val WS_URL = stringPreferencesKey("ws_url")
        val API_KEY = stringPreferencesKey("api_key")
        val SOURCE_LANG = stringPreferencesKey("source_lang")
        val TARGET_LANG = stringPreferencesKey("target_lang")
        val TARGET_DIALECT = stringPreferencesKey("target_dialect")
        val VOLUME_RATIO = floatPreferencesKey("volume_ratio") // Dubbing volume
        val IS_DUBBING_MUTED = booleanPreferencesKey("is_dubbing_muted")
        val ORIGINAL_VOLUME = floatPreferencesKey("original_volume")
        val IS_ORIGINAL_MUTED = booleanPreferencesKey("is_original_muted")
        val VOICE_PERSONA = stringPreferencesKey("voice_persona")
        val VOICE_MODE = stringPreferencesKey("voice_mode") // FEMALE_ONLY or DUAL
        val VOICE_STYLE = stringPreferencesKey("voice_style") // natural, calm, energetic, flirtatious, etc.
        val DUBBING_MODE = stringPreferencesKey("dubbing_mode")
        val SHOW_DUAL_SUBTITLES = booleanPreferencesKey("show_dual_subtitles")

        const val MODE_HYBRID = "HYBRID"               // Voice dubbing + Live subtitles
        const val MODE_AUDIO_ONLY = "AUDIO_ONLY"       // Voice dubbing only
        const val MODE_SUBTITLE_ONLY = "SUBTITLE_ONLY" // Live subtitles only (silent mode)

        const val VOICE_MODE_FEMALE = "FEMALE_ONLY"
        const val VOICE_MODE_DUAL = "DUAL"

        val FEMALE_VOICES = listOf(
            VoiceOption("Aoede", "Aoede — هادئ ودافئ", "نسائي", true),
            VoiceOption("Kore", "Kore — ناعم ورقيق", "نسائي", true),
            VoiceOption("Leda", "Leda — شاب وحيوي", "نسائي", true),
            VoiceOption("Zephyr", "Zephyr — مشرق ولطيف", "نسائي", true),
            VoiceOption("Callirrhoe", "Callirrhoe — سلس ومريح", "نسائي", true),
            VoiceOption("Despina", "Despina — جذاب وانسيابي", "نسائي", true),
            VoiceOption("Erinome", "Erinome — واضح وأنيق", "نسائي", true),
            VoiceOption("Laomedeia", "Laomedeia — حماسي ومبهج", "نسائي", true)
        )

        val MALE_VOICES = listOf(
            VoiceOption("Puck", "Puck — مرح وحيوي", "رجالي", false),
            VoiceOption("Charon", "Charon — عميق ورخيم", "رجالي", false),
            VoiceOption("Fenrir", "Fenrir — حازم وواضح", "رجالي", false),
            VoiceOption("Orus", "Orus — هادئ ومتزن", "رجالي", false)
        )

        val AVAILABLE_VOICES = (FEMALE_VOICES + MALE_VOICES).map { it.id }

        val VOICE_STYLES = listOf(
            VoiceStyleOption("natural", "طبيعي", "Speak in a natural, clear, conversational tone."),
            VoiceStyleOption("calm", "هادئ وناعم", "Speak softly, calmly, gently, and soothingly with relaxed pacing."),
            VoiceStyleOption("energetic", "حماسي ومشوق", "Speak with high energy, enthusiasm, excitement, and lively expression."),
            VoiceStyleOption("flirtatious", "غنج ومدلل", "Speak in a playful, charming, sweet, slightly coquettish and affectionate tone."),
            VoiceStyleOption("warm", "دافئ ورومانسي", "Speak warmly, tenderly, intimately, and emotionally."),
            VoiceStyleOption("whisper", "همس لطيف", "Speak in a very soft, intimate, gentle whisper-like tone."),
            VoiceStyleOption("playful", "مرح وخفيف", "Speak playfully, cheerfully, with a light smiling tone."),
            VoiceStyleOption("dramatic", "درامي ومؤثر", "Speak dramatically with strong emotion and expressive emphasis."),
            VoiceStyleOption("news", "رسمي وإخباري", "Speak in a formal, crisp, authoritative news-anchor style."),
            VoiceStyleOption("storyteller", "راوي قصص", "Speak like an engaging, captivating storyteller with rich intonation.")
        )
    }

    val wsUrlFlow: Flow<String> = context.dataStore.data.map { it[WS_URL] ?: "ws://192.168.1.100:8000/ws/dub" }.distinctUntilChanged()
    val apiKeyFlow: Flow<String> = context.dataStore.data.map { it[API_KEY] ?: "" }.distinctUntilChanged()
    val sourceLangFlow: Flow<String> = context.dataStore.data.map { it[SOURCE_LANG] ?: "en" }.distinctUntilChanged()
    val targetLangFlow: Flow<String> = context.dataStore.data.map { it[TARGET_LANG] ?: "ar" }.distinctUntilChanged()
    val targetDialectFlow: Flow<String> = context.dataStore.data.map { it[TARGET_DIALECT] ?: "" }.distinctUntilChanged()
    val volumeRatioFlow: Flow<Float> = context.dataStore.data.map { it[VOLUME_RATIO] ?: 1.0f }.distinctUntilChanged()
    val isDubbingMutedFlow: Flow<Boolean> = context.dataStore.data.map { it[IS_DUBBING_MUTED] ?: false }.distinctUntilChanged()
    val originalVolumeFlow: Flow<Float> = context.dataStore.data.map { it[ORIGINAL_VOLUME] ?: 0.30f }.distinctUntilChanged()
    val isOriginalMutedFlow: Flow<Boolean> = context.dataStore.data.map { it[IS_ORIGINAL_MUTED] ?: false }.distinctUntilChanged()
    val voicePersonaFlow: Flow<String> = context.dataStore.data.map { it[VOICE_PERSONA] ?: "Aoede" }.distinctUntilChanged()
    val voiceModeFlow: Flow<String> = context.dataStore.data.map { it[VOICE_MODE] ?: VOICE_MODE_FEMALE }.distinctUntilChanged()
    val voiceStyleFlow: Flow<String> = context.dataStore.data.map { it[VOICE_STYLE] ?: "natural" }.distinctUntilChanged()
    val dubbingModeFlow: Flow<String> = context.dataStore.data.map { it[DUBBING_MODE] ?: MODE_HYBRID }.distinctUntilChanged()
    val showDualSubtitlesFlow: Flow<Boolean> = context.dataStore.data.map { it[SHOW_DUAL_SUBTITLES] ?: true }.distinctUntilChanged()

    suspend fun updateWsUrl(url: String) { context.dataStore.edit { it[WS_URL] = url } }
    suspend fun updateApiKey(key: String) { context.dataStore.edit { it[API_KEY] = key } }
    suspend fun updateSourceLang(lang: String) { context.dataStore.edit { it[SOURCE_LANG] = lang } }
    suspend fun updateTargetLang(lang: String) { context.dataStore.edit { it[TARGET_LANG] = lang } }
    suspend fun updateTargetDialect(dialect: String) { context.dataStore.edit { it[TARGET_DIALECT] = dialect } }
    suspend fun updateVolumeRatio(ratio: Float) { context.dataStore.edit { it[VOLUME_RATIO] = ratio } }
    suspend fun updateDubbingMuted(muted: Boolean) { context.dataStore.edit { it[IS_DUBBING_MUTED] = muted } }
    suspend fun updateOriginalVolume(volume: Float) { context.dataStore.edit { it[ORIGINAL_VOLUME] = volume } }
    suspend fun updateOriginalMuted(muted: Boolean) { context.dataStore.edit { it[IS_ORIGINAL_MUTED] = muted } }
    suspend fun updateVoicePersona(voice: String) { context.dataStore.edit { it[VOICE_PERSONA] = voice } }
    suspend fun updateVoiceMode(mode: String) { context.dataStore.edit { it[VOICE_MODE] = mode } }
    suspend fun updateVoiceStyle(style: String) { context.dataStore.edit { it[VOICE_STYLE] = style } }
    suspend fun updateDubbingMode(mode: String) { context.dataStore.edit { it[DUBBING_MODE] = mode } }
    suspend fun updateShowDualSubtitles(show: Boolean) { context.dataStore.edit { it[SHOW_DUAL_SUBTITLES] = show } }
}
