package com.example.trysomething.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.trysomething.R

data class TimelineStep(val title: String, val time: String)

class OrderTimelineAdapter(private val steps: List<TimelineStep>) :
    RecyclerView.Adapter<OrderTimelineAdapter.StepViewHolder>() {

    inner class StepViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val title: TextView = itemView.findViewById(R.id.tvStepTitle)
        private val time: TextView = itemView.findViewById(R.id.tvStepTime)
        fun bind(step: TimelineStep) {
            title.text = step.title
            time.text = step.time
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StepViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_timeline_step, parent, false)
        return StepViewHolder(view)
    }

    override fun onBindViewHolder(holder: StepViewHolder, position: Int) {
        holder.bind(steps[position])
    }

    override fun getItemCount(): Int = steps.size
}


