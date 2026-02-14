package org.zen.devicevision.viewmodels

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import org.zen.devicevision.repository.ApplicationRepositoryImpl

class ApplicationViewModelFactory(
    private val application: Application
) : ViewModelProvider.Factory {
    
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ApplicationViewModel::class.java)) {
            return ApplicationViewModel(
                repository = ApplicationRepositoryImpl(application.applicationContext)
            ) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}