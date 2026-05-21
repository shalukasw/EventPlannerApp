package com.example.eventplannerapp.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.eventplannerapp.R
import com.example.eventplannerapp.data.Event
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class EventAdapter(
    private val onEditClick: (Event) -> Unit,
    private val onDeleteClick: (Event) -> Unit
) : RecyclerView.Adapter<EventAdapter.EventViewHolder>() {

    private var events: List<Event> = emptyList()

    class EventViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.tv_event_title)
        val category: TextView = itemView.findViewById(R.id.tv_event_category)
        val location: TextView = itemView.findViewById(R.id.tv_event_location)
        val dateTime: TextView = itemView.findViewById(R.id.tv_event_datetime)
        val editButton: ImageButton = itemView.findViewById(R.id.btn_edit)
        val deleteButton: ImageButton = itemView.findViewById(R.id.btn_delete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_event, parent, false)

        return EventViewHolder(view)
    }

    override fun getItemCount(): Int = events.size

    override fun onBindViewHolder(holder: EventViewHolder, position: Int) {
        val event = events[position]
        val formatter = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())

        holder.title.text = event.title
        holder.category.text = event.category
        holder.location.text = event.location.ifBlank { "No location added" }
        holder.dateTime.text = formatter.format(Date(event.dateTime))

        holder.editButton.setOnClickListener {
            onEditClick(event)
        }

        holder.deleteButton.setOnClickListener {
            onDeleteClick(event)
        }
    }

    fun submitList(newEvents: List<Event>) {
        events = newEvents
        notifyDataSetChanged()
    }
}
