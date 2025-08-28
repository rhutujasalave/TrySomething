package com.example.trysomething.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.trysomething.R
import com.google.firebase.auth.FirebaseAuth

class LoginFragment : Fragment() {

    private var auth: FirebaseAuth? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val email = view.findViewById<EditText>(R.id.etEmail)
        val password = view.findViewById<EditText>(R.id.etPassword)
        val btnLogin = view.findViewById<Button>(R.id.btnLogin)
        val tvRegister = view.findViewById<TextView>(R.id.tvRegister)

        try {
            auth = FirebaseAuth.getInstance()
        } catch (_: Throwable) {
            auth = null
        }

        btnLogin.setOnClickListener {
            val e = email.text.toString().trim()
            val p = password.text.toString().trim()
            if (auth == null) {
                Toast.makeText(requireContext(), "Firebase not configured", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (e.isEmpty() || p.isEmpty()) {
                Toast.makeText(requireContext(), "Enter email and password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            auth!!.signInWithEmailAndPassword(e, p).addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(requireContext(), "Logged in", Toast.LENGTH_SHORT).show()
                } else {
                    // Try register
                    auth!!.createUserWithEmailAndPassword(e, p).addOnCompleteListener { t2 ->
                        if (t2.isSuccessful) {
                            Toast.makeText(requireContext(), "Account created", Toast.LENGTH_SHORT).show()
                        } else {
                            Toast.makeText(requireContext(), t2.exception?.message ?: "Auth failed", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }
        }

        tvRegister.setOnClickListener {
            Toast.makeText(requireContext(), "Registration via email/password", Toast.LENGTH_SHORT).show()
        }
    }
}
