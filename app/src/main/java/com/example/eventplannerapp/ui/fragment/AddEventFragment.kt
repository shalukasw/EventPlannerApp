package com.example.eventplannerapp.ui.fragment

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.eventplannerapp.R
import com.example.eventplannerapp.data.Event
import com.example.eventplannerapp.ui.viewmodel.EventViewModel
import com.google.android.material.snackbar.Snackbar
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class AddEventFragment : Fragment() {

    private val viewModel: EventViewModel by activityViewModels()
    private val selectedCalendar: Calendar = Calendar.getInstance()

    private var selectedDateTime: Long = 0L
    private var editingEventId: Int = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_add_event, container, false)

        val etTitle = view.findViewById<EditText>(R.id.et_title)
        val etLocation = view.findViewById<EditText>(R.id.et_location)
        val spinnerCategory = view.findViewById<Spinner>(R.id.spinner_category)
        val tvSelectedDate = view.findViewById<TextView>(R.id.tv_selected_date)
        val btnPickDate = view.findViewById<Button>(R.id.btn_pick_date)
        val btnSave = view.findViewById<Button>(R.id.btn_save_event)

        val categories = arrayOf("Work", "Social", "Travel", "Study", "Personal", "Appointment")

        spinnerCategory.adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            categories
        )

        editingEventId = arguments?.getInt("eventId", 0) ?: 0

        if (editingEventId != 0) {
            etTitle.setText(arguments?.getString("title") ?: "")
            etLocation.setText(arguments?.getString("location") ?: "")

            val category = arguments?.getString("category") ?: "Work"
            val categoryIndex = categories.indexOf(category)
            if (categoryIndex >= 0) {
                spinnerCategory.setSelection(categoryIndex)
            }

            selectedDateTime = arguments?.getLong("dateTime", 0L) ?: 0L
            if (selectedDateTime > 0L) {
                selectedCalendar.timeInMillis = selectedDateTime
                tvSelectedDate.text = formatDate(selectedDateTime)
            }

            btnSave.text = "Update Event"
        }

        btnPickDate.setOnClickListener {
            showDateTimePicker(tvSelectedDate)
        }

        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val location = etLocation.text.toString().trim()
            val category = spinnerCategory.selectedItem.toString()

            if (title.isEmpty()) {
                etTitle.error = "Title is required"
                return@setOnClickListener
            }

            if (selectedDateTime == 0L) {
                Snackbar.make(view, "Please select a date and time", Snackbar.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (selectedDateTime < System.currentTimeMillis()) {
                Snackbar.make(view, "Past dates are not allowed", Snackbar.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val event = Event(
                id = editingEventId,
                title = title,
                category = category,
                location = location,
                dateTime = selectedDateTime
            )

            if (editingEventId == 0) {
                viewModel.insert(event)
                Snackbar.make(view, "Event added successfully", Snackbar.LENGTH_SHORT).show()
            } else {
                viewModel.update(event)
                Snackbar.make(view, "Event updated successfully", Snackbar.LENGTH_SHORT).show()
            }

            findNavController().navigate(R.id.eventListFragment)
        }

        return view
    }

    private fun showDateTimePicker(tvSelectedDate: TextView) {
        val now = Calendar.getInstance()

        DatePickerDialog(
            requireContext(),
            { _, year, month, dayOfMonth ->
                selectedCalendar.set(Calendar.YEAR, year)
                selectedCalendar.set(Calendar.MONTH, month)
                selectedCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                TimePickerDialog(
                    requireContext(),
                    { _, hourOfDay, minute ->
                        selectedCalendar.set(Calendar.HOUR_OF_DAY, hourOfDay)
                        selectedCalendar.set(Calendar.MINUTE, minute)
                        selectedCalendar.set(Calendar.SECOND, 0)
                        selectedCalendar.set(Calendar.MILLISECOND, 0)

                        selectedDateTime = selectedCalendar.timeInMillis
                        tvSelectedDate.text = formatDate(selectedDateTime)
                    },
                    now.get(Calendar.HOUR_OF_DAY),
                    now.get(Calendar.MINUTE),
                    false
                ).show()
            },
            now.get(Calendar.YEAR),
            now.get(Calendar.MONTH),
            now.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun formatDate(timeInMillis: Long): String {
        val formatter = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
        return formatter.format(timeInMillis)
    }
}
