package com.example.trysomething.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.trysomething.R
import java.text.SimpleDateFormat
import java.util.*

data class ChatMessage(val text: String, val from: String, val time: Long)

class ChatAdapter(private val messages: MutableList<ChatMessage>) :
    RecyclerView.Adapter<ChatAdapter.ChatViewHolder>() {

    inner class ChatViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tv: TextView = itemView.findViewById(R.id.tvChatMessage)
        private val tvTime: TextView = itemView.findViewById(R.id.tvTime)
        private val messageContainer: View = itemView.findViewById(R.id.messageContainer)
        
        fun bind(message: ChatMessage) {
            tv.text = message.text
            
            // Format time
            val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
            tvTime.text = sdf.format(Date(message.time))
            
            // Style based on sender
            if (message.from == "user") {
                tv.setBackgroundResource(R.drawable.user_message_background)
                tv.setTextColor(itemView.context.getColor(android.R.color.white))
                messageContainer.layoutDirection = View.LAYOUT_DIRECTION_RTL
            } else {
                tv.setBackgroundResource(R.drawable.admin_message_background)
                tv.setTextColor(itemView.context.getColor(android.R.color.black))
                messageContainer.layoutDirection = View.LAYOUT_DIRECTION_LTR
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_chat_message, parent, false)
        return ChatViewHolder(v)
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) = holder.bind(messages[position])

    override fun getItemCount(): Int = messages.size
}


