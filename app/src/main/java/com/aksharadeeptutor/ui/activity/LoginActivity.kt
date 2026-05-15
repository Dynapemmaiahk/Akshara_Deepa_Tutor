// FILE: app/src/main/java/com/aksharadeeptutor/ui/activity/LoginActivity.kt
// PURPOSE: Local profile creation screen and reminder scheduler entry point.
package com.aksharadeeptutor.ui.activity

import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.aksharadeeptutor.R
import com.aksharadeeptutor.data.entity.User
import com.aksharadeeptutor.databinding.ActivityLoginBinding
import com.aksharadeeptutor.util.RepositoryProvider
import com.aksharadeeptutor.viewmodel.UserViewModel
import com.aksharadeeptutor.worker.scheduleDailyReminder

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private var reminderHour = 19
    private var reminderMinute = 0
    private val viewModel: UserViewModel by viewModels {
        UserViewModel.Factory(RepositoryProvider.userRepository(this))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupGoalSpinner()
        binding.reminderButton.setOnClickListener { showTimePicker() }
        binding.startButton.setOnClickListener { saveProfile() }
    }

    private fun setupGoalSpinner() {
        ArrayAdapter.createFromResource(this, R.array.daily_goal_options, android.R.layout.simple_spinner_item).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.goalSpinner.adapter = adapter
            binding.goalSpinner.setSelection(1)
        }
    }

    private fun showTimePicker() {
        TimePickerDialog(this, { _, hour, minute ->
            reminderHour = hour
            reminderMinute = minute
            binding.reminderButton.text = getString(R.string.reminder_time_format, hour, minute)
        }, reminderHour, reminderMinute, true).show()
    }

    private fun saveProfile() {
        val name = binding.nameInput.text?.toString()?.trim().orEmpty()
        if (name.isBlank()) {
            binding.nameLayout.error = getString(R.string.name_required)
            return
        }
        binding.nameLayout.error = null
        if (binding.subjectChips.checkedChipIds.isEmpty()) {
            Toast.makeText(this, R.string.select_subject, Toast.LENGTH_SHORT).show()
            return
        }
        val goal = when (binding.goalSpinner.selectedItemPosition) {
            0 -> 15
            2 -> 45
            3 -> 60
            else -> 30
        }
        val subjects = binding.subjectChips.checkedChipIds.mapNotNull { id ->
            when (id) {
                R.id.chipScience -> getString(R.string.science)
                R.id.chipMath -> getString(R.string.mathematics)
                R.id.chipSocial -> getString(R.string.social_studies)
                else -> null
            }
        }.toSet()
        viewModel.saveProfile(User(name = name, className = getString(R.string.class_default), dailyGoalMinutes = goal), subjects, reminderHour, reminderMinute) {
            scheduleDailyReminder(this, reminderHour, reminderMinute)
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
