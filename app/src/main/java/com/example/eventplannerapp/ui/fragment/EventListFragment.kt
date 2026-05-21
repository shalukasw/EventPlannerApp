package com.example.eventplannerapp.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.eventplannerapp.R
import com.example.eventplannerapp.ui.adapter.EventAdapter
import com.example.eventplannerapp.ui.viewmodel.EventViewModel
import com.google.android.material.snackbar.Snackbar

class EventListFragment : Fragment() {

    private val viewModel: EventViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_event_list, container, false)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recycler_events)
        val emptyText = view.findViewById<TextView>(R.id.tv_empty)

        val adapter = EventAdapter(
            onEditClick = { event ->
                val bundle = bundleOf(
                    "eventId" to event.id,
                    "title" to event.title,
                    "category" to event.category,
                    "location" to event.location,
                    "dateTime" to event.dateTime
                )
                findNavController().navigate(R.id.addEventFragment, bundle)
            },
            onDeleteClick = { event ->
                viewModel.delete(event)
                Snackbar.make(view, "Event deleted successfully", Snackbar.LENGTH_SHORT).show()
            }
        )

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        viewModel.allEvents.observe(viewLifecycleOwner) { events ->
            adapter.submitList(events)
            emptyText.visibility = if (events.isEmpty()) View.VISIBLE else View.GONE
        }

        return view
    }
}
