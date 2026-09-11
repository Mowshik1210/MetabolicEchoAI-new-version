package com.metabolicecho.ai.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.metabolicecho.ai.data.model.*
import com.metabolicecho.ai.data.repository.EdgeAIRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class MetabolicEchoViewModel(
    private val repository: EdgeAIRepository = EdgeAIRepository()
) : ViewModel() {

    private val _biomarkers = MutableStateFlow(repository.getBiomarkerScores())
    val biomarkers: StateFlow<List<BiomarkerScore>> = _biomarkers.asStateFlow()

    private val _organs = MutableStateFlow(repository.getMetabolicOrgans())
    val organs: StateFlow<List<MetabolicOrgan>> = _organs.asStateFlow()

    private val _selectedOrgan = MutableStateFlow(repository.getMetabolicOrgans().first())
    val selectedOrgan: StateFlow<MetabolicOrgan> = _selectedOrgan.asStateFlow()

    private val _timelineEvents = MutableStateFlow(repository.getTimelineEvents())
    val timelineEvents: StateFlow<List<TimelineEvent>> = _timelineEvents.asStateFlow()

    private val _dailyTrends = MutableStateFlow(repository.getDailyTrends())
    val dailyTrends: StateFlow<List<DailyTrend>> = _dailyTrends.asStateFlow()

    private val _chatMessages = MutableStateFlow(repository.getInitialAIConversation())
    val chatMessages: StateFlow<List<AIChatMessage>> = _chatMessages.asStateFlow()

    private val _comparisonMetrics = MutableStateFlow(repository.getComparisonMetrics())
    val comparisonMetrics: StateFlow<List<ComparisonMetric>> = _comparisonMetrics.asStateFlow()

    private val _doctorReport = MutableStateFlow(repository.getDoctorReport())
    val doctorReport: StateFlow<DoctorReportData> = _doctorReport.asStateFlow()

    private val _calibrationProgress = MutableStateFlow(0f)
    val calibrationProgress: StateFlow<Float> = _calibrationProgress.asStateFlow()

    private val _calibrationSensors = MutableStateFlow<List<CalibrationSensorMetric>>(emptyList())
    val calibrationSensors: StateFlow<List<CalibrationSensorMetric>> = _calibrationSensors.asStateFlow()

    private val _isCalibrated = MutableStateFlow(true) // Defaults true for hackathon quick showcase
    val isCalibrated: StateFlow<Boolean> = _isCalibrated.asStateFlow()

    private val _exportStatus = MutableStateFlow<String?>(null)
    val exportStatus: StateFlow<String?> = _exportStatus.asStateFlow()

    init {
        startCalibrationSimulation()
    }

    fun selectOrgan(organ: MetabolicOrgan) {
        _selectedOrgan.value = organ
    }

    fun startCalibrationSimulation() {
        viewModelScope.launch {
            _calibrationProgress.value = 0f
            _isCalibrated.value = false
            repository.streamSensorCalibration().collect { metrics ->
                _calibrationSensors.value = metrics
                _calibrationProgress.value = metrics.firstOrNull()?.progress ?: 0f
            }
            _isCalibrated.value = true
        }
    }

    fun sendUserMessage(text: String) {
        if (text.isBlank()) return
        val currentList = _chatMessages.value.toMutableList()
        val timestamp = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())

        val userMsg = AIChatMessage(
            id = UUID.randomUUID().toString(),
            sender = "User",
            text = text,
            timestamp = timestamp,
            isAI = false
        )
        currentList.add(userMsg)
        _chatMessages.value = currentList

        // Simulate immediate AI response from Edge-AI Framework
        viewModelScope.launch {
            val replyText = generateEdgeAIResponse(text)
            val aiMsg = AIChatMessage(
                id = UUID.randomUUID().toString(),
                sender = "Metabolic Echo AI",
                text = replyText,
                timestamp = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date()),
                isAI = true
            )
            val updated = _chatMessages.value.toMutableList()
            updated.add(aiMsg)
            _chatMessages.value = updated
        }
    }

    private fun generateEdgeAIResponse(userPrompt: String): String {
        val lower = userPrompt.lowercase()
        return when {
            "score" in lower || "biomarker" in lower -> {
                "Your Digital Biomarker Score is currently 87 (Behaviour Stable). Your motor consistency is in the top 92% of your baseline."
            }
            "walk" in lower || "exercise" in lower -> {
                "Your evening walking activity increased your recovery speed by +14%. Kinetic accelerometer symmetry is optimal."
            }
            "lunch" in lower || "meal" in lower || "food" in lower -> {
                "After lunch, we observed a temporary +14ms swipe latency drift, which is a normal postprandial glycemic recovery curve. You returned to stable within 75 minutes."
            }
            "privacy" in lower || "cloud" in lower -> {
                "All typing rhythm, touch patterns, and motion sensor inferences are computed strictly on-device using our Edge-AI chip framework. Zero data ever leaves your smartphone."
            }
            else -> {
                "I am actively monitoring your typing cadence, swipe behaviour, and motion sensors. Your metabolic wellness score remains strong at 87."
            }
        }
    }

    fun exportDoctorReportPDF() {
        viewModelScope.launch {
            _exportStatus.value = "Generating encrypted PDF report..."
            kotlinx.coroutines.delay(1200)
            _exportStatus.value = "Exported to /Documents/MetabolicEcho_Report_ME8842.pdf"
        }
    }

    fun clearExportStatus() {
        _exportStatus.value = null
    }
}
