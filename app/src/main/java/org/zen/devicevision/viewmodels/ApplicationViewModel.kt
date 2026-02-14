package org.zen.devicevision.viewmodels

import android.content.Context
import android.graphics.drawable.Drawable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.zen.devicevision.models.Application
import org.zen.devicevision.repository.ApplicationRepository

class ApplicationViewModel(
    private val repository: ApplicationRepository
) : ViewModel() {
    private val _userApps = MutableStateFlow<List<Application>>(emptyList())
    val userApps = _userApps.asStateFlow()

    private val _systemApps = MutableStateFlow<List<Application>>(emptyList())
    val systemApps = _systemApps.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private fun loadApps() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val userApps = repository.getUserApps()
                val systemApps = repository.getSystemApps()

                _userApps.value = userApps
                _systemApps.value = systemApps
            } catch (e: Exception) {
                _error.value = "Error fetching applications"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun refresh() {
        loadApps()
    }

    fun listenForApplicationChanges() {
        viewModelScope.launch {
            repository.observeApplicationChanges().collect {
                loadApps()
            }
        }
    }

    fun getAllApps(): List<Application> {
        val allApps = mutableListOf<Application>().apply {
            addAll(_userApps.value)
            addAll(_systemApps.value)
        }

        return allApps
    }

    fun getUserApps(): List<Application> {
        return _userApps.value
    }

    fun getSystemApps(): List<Application> {
        return _systemApps.value
    }

    fun searchApps(applicationName: String): List<Application> {
        val foundItems = mutableListOf<Application>()

        if (applicationName.isEmpty()) return _userApps.value.toMutableList().apply {
            addAll(_systemApps.value)
        }

        _userApps.value.forEach { app ->
            if (app.name.contains(applicationName, ignoreCase = true)) {
                foundItems.add(app)
            }
        }

        _systemApps.value.forEach { app ->
            if (app.name.contains(applicationName, ignoreCase = true)) {
                foundItems.add(app)
            }
        }

        return foundItems
    }

    fun getIcon(packageName: String): Drawable? {
        return repository.getIcon(packageName = packageName)
    }

    fun unistallApp(context: Context, packageName: String) {
        repository.uninstall(context = context, packageName = packageName)
    }
}