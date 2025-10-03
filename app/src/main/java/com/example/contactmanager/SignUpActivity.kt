package com.example.contactmanager

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.contactmanager.databinding.ActivitySignUpBinding
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class SignUpActivity : AppCompatActivity() {
    private lateinit var database: DatabaseReference
    private lateinit var binding: ActivitySignUpBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignUpBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val etName = findViewById<TextInputEditText>(R.id.etName)
        val etMail = findViewById<TextInputEditText>(R.id.etMail)
        val etPass = findViewById<TextInputEditText>(R.id.etPass)
        val etUserId = findViewById<TextInputEditText>(R.id.etUserId)

        binding.RegBtn.setOnClickListener {
            val intent = Intent(this, SigninActivity::class.java)
            startActivity(intent)
        }
        binding.SignBtn.setOnClickListener {
            val name = etName.text.toString().trim()
            val mail = etMail.text.toString().trim()
            val pass = etPass.text.toString().trim()
            val userId = etUserId.text.toString().trim()

            //Validation
            if (name.isEmpty() || mail.isEmpty() || pass.isEmpty() || userId.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val user = Contacts(name, mail, pass, userId)
            database = FirebaseDatabase.getInstance().getReference("NewContacts")
            database.child(userId).setValue(user)
                .addOnSuccessListener {
                    Toast.makeText(this, "User Registered Successfully, please sign in.", Toast.LENGTH_SHORT).show()
                    // Redirect to SigninActivity after signup
                    val intent = Intent(this, SigninActivity::class.java)
                    intent.putExtra("USER_ID", userId)
                    startActivity(intent)
                    finish() // close signup
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Registration Failed", Toast.LENGTH_SHORT).show()
                }
        }
    }
}
