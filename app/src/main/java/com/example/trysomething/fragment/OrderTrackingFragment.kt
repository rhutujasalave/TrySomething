package com.example.trysomething.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.trysomething.R
import com.example.trysomething.adapters.OrderTimelineAdapter
import com.example.trysomething.adapters.TimelineStep
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class OrderTrackingFragment : Fragment() {

    private var db: FirebaseFirestore? = null
    private var auth: FirebaseAuth? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_order_tracking, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val recycler = view.findViewById<RecyclerView>(R.id.rvOrderTimeline)
        recycler.layoutManager = LinearLayoutManager(requireContext())
        val fallback = listOf(
            TimelineStep("Order confirmed", "--"),
            TimelineStep("Packed", "--"),
            TimelineStep("Shipped", "--"),
            TimelineStep("Out for delivery", "--"),
            TimelineStep("Delivered", "--")
        )
        recycler.adapter = OrderTimelineAdapter(fallback)

        try { db = FirebaseFirestore.getInstance() } catch (_: Throwable) { db = null }
        try { auth = FirebaseAuth.getInstance() } catch (_: Throwable) { auth = null }

        val uid = auth?.currentUser?.uid
        if (db != null && uid != null) {
            db!!.collection("orders")
                .whereEqualTo("userId", uid)
                .orderBy("createdAt")
                .limit(1)
                .get()
                .addOnSuccessListener { snap ->
                    if (!snap.isEmpty) {
                        val order = snap.documents.last()
                        val createdAt = order.getLong("createdAt") ?: 0L
                        val status = order.getString("status") ?: "confirmed"
                        val steps = mutableListOf<TimelineStep>()
                        steps.add(TimelineStep("Order confirmed", createdAt.toString()))
                        if (status in listOf("packed","shipped","out_for_delivery","delivered")) steps.add(TimelineStep("Packed", ""))
                        if (status in listOf("shipped","out_for_delivery","delivered")) steps.add(TimelineStep("Shipped", ""))
                        if (status in listOf("out_for_delivery","delivered")) steps.add(TimelineStep("Out for delivery", ""))
                        if (status == "delivered") steps.add(TimelineStep("Delivered", ""))
                        recycler.adapter = OrderTimelineAdapter(steps)
                    }
                }
        }
    }
}
