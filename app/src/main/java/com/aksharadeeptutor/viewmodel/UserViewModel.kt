// FILE: app/src/main/java/com/aksharadeeptutor/viewmodel/UserViewModel.kt
// PURPOSE: ViewModel for login profile persistence.
package com.aksharadeeptutor.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.aksharadeeptutor.data.entity.User
import com.aksharadeeptutor.repository.UserRepository
import kotlinx.coroutines.launch

class UserViewModel(private val repository: UserRepository) : ViewModel() {
    fun saveProfile(user: User, selectedSubjects: Set<String>, hour: Int, minute: Int, onSaved: () -> Unit) {
        viewModelScope.launch {
            try {
                repository.upsertUser(user)
                repository.saveSelectedSubjects(selectedSubjects)
                repository.setLoggedIn(true)
                repository.saveReminder(hour, minute)
                onSaved()
            } catch (exception: Exception) {
                Log.e("UserViewModel", "Save profile failed", exception)
            }
        }
    }

    class Factory(private val repository: UserRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T = UserViewModel(repository) as T
    }
}
