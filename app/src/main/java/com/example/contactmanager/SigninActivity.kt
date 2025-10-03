package com.example.contactmanager

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri
import com.example.contactmanager.databinding.ActivitySigninBinding
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class SigninActivity : AppCompatActivity() {
    companion object{
        const val KEY1 = "com.example.contactmanager.name"
    }
    lateinit var databaseReference: DatabaseReference
    private lateinit var binding : ActivitySigninBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySigninBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val userNameEditText = findViewById<TextInputEditText>(R.id.UniqueIdEditText)
      binding.SUClick.setOnClickListener {
          val intent = Intent(this, SignUpActivity::class.java)
          startActivity(intent)
      }
        binding.CUBtn.setOnClickListener {
            try {
                val email = "sandeepmehra2259@gmail.com"
                val intent = Intent(Intent.ACTION_SENDTO).apply {
                    data = "mailto:$email".toUri()
                    putExtra(Intent.EXTRA_SUBJECT, "Subject Here")
                    putExtra(Intent.EXTRA_TEXT, "Your message here.")
                }
                startActivity(intent)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        binding.UniqueIdBtn.setOnClickListener {
            val uniqueId = userNameEditText.text.toString()
            if(uniqueId.isNotEmpty()){
                readData(uniqueId)
            }
            else{
                Toast.makeText(this, "please enter user name", Toast.LENGTH_SHORT).show()
            }
        }
    }
    private fun readData(uniqueId: String) {
        databaseReference = FirebaseDatabase.getInstance().getReference("NewContacts")
        databaseReference.child(uniqueId).get().addOnSuccessListener {
            if(it.exists()){
                //intent or info
                val uniqueId = it.child("uniqueId").value
                val name = it.child("name").value
                val intent = Intent(this, HomeActivity::class.java)
                intent.putExtra(KEY1,name.toString())
                startActivity(intent)
            }else{
                Toast.makeText(this, "User not found", Toast.LENGTH_SHORT).show()
            }
        }.addOnFailureListener {
            Toast.makeText(this, "Failed", Toast.LENGTH_SHORT).show()
        }

    }
}