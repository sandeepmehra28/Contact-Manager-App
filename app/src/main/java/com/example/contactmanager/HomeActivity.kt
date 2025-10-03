package com.example.contactmanager

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.contactmanager.databinding.ActivityHomeBinding
import com.google.firebase.database.*

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private lateinit var database: DatabaseReference
    private lateinit var userId: String
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        // Get userId
        userId = intent.getStringExtra("USER_ID") ?: ""
        // Database path -> NewContacts
        database = FirebaseDatabase.getInstance().getReference("NewContacts").child(userId)
        // Floating button -> Add new contact
        binding.fabAdd.setOnClickListener {
            val intent = Intent(this, AddNewContactsActivity::class.java)
            intent.putExtra("USER_ID", userId)
            startActivity(intent)
        }
        loadContacts()
    }
    private fun loadContacts() {
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                binding.containerContacts.removeAllViews()
                if (!snapshot.exists()) {
                    binding.tvMessage.text = "No contacts found."
                    return
                }
                binding.tvMessage.text = ""
                for (child in snapshot.children) {
                    val mobile = child.key ?: ""
                    val name = child.child("name").getValue(String::class.java) ?: ""
                    val email = child.child("email").getValue(String::class.java) ?: ""
                    val itemView = LayoutInflater.from(this@HomeActivity)
                        .inflate(R.layout.item_contact, binding.containerContacts, false)
                    itemView.findViewById<TextView>(R.id.tvMobile).text = "Mobile: $mobile"
                    itemView.findViewById<TextView>(R.id.tvName).text = "Name: $name"
                    itemView.findViewById<TextView>(R.id.tvEmail).text = "Email: $email"
                    binding.containerContacts.addView(itemView)
                }
            }
            override fun onCancelled(error: DatabaseError) {
                binding.tvMessage.text = "Error: ${error.message}"
            }
        })
    }
}
