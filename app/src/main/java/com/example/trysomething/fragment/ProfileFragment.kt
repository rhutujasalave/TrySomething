package com.example.trysomething.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.trysomething.R
import com.example.trysomething.adapters.ChatAdapter
import com.example.trysomething.adapters.ChatMessage
import com.google.firebase.firestore.FirebaseFirestore

class ProfileFragment : Fragment() {

    private var db: FirebaseFirestore? = null
    private val messages = mutableListOf<ChatMessage>()
    private lateinit var adapter: ChatAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val rv = view.findViewById<RecyclerView>(R.id.rvChat)
        val et = view.findViewById<EditText>(R.id.etMessage)
        val btn = view.findViewById<Button>(R.id.btnSend)

        rv.layoutManager = LinearLayoutManager(requireContext())
        adapter = ChatAdapter(messages)
        rv.adapter = adapter

        try { db = FirebaseFirestore.getInstance() } catch (_: Throwable) { db = null }

        btn.setOnClickListener {
            val text = et.text.toString().trim()
            if (text.isEmpty()) return@setOnClickListener
            val msg = ChatMessage(text, from = "user", time = System.currentTimeMillis())
            messages.add(msg)
            adapter.notifyItemInserted(messages.size - 1)
            et.setText("")

            db?.collection("chats")?.add(msg)
        }
    }
}
