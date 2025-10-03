package com.example.contactmanager

import android.app.Dialog
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.example.contactmanager.databinding.ActivityAddNewContactsBinding
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class AddNewContactsActivity : AppCompatActivity() {

    lateinit var dialog: Dialog
    lateinit var database: DatabaseReference
    private lateinit var binding: ActivityAddNewContactsBinding
    private lateinit var userId: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddNewContactsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        userId = intent.getStringExtra("USER_ID") ?: ""

        val etName = findViewById<TextInputEditText>(R.id.NameEditText)
        val etMail = findViewById<TextInputEditText>(R.id.EmailEditText)
        val etMobile = findViewById<TextInputEditText>(R.id.MobileNumberEditText)

        binding.AddBtn.setOnClickListener {
            val name = etName.text.toString().trim()
            val mail = etMail.text.toString().trim()
            val num = etMobile.text.toString().trim()

            if (name.isEmpty() || mail.isEmpty() || num.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val contact = AddingContact(name, mail)
            database = FirebaseDatabase.getInstance().getReference("NewContacts").child(userId)

            database.child(num).setValue(contact)
                .addOnSuccessListener { showSuccessDialog() }
                .addOnFailureListener {
                    Toast.makeText(this, "Failed", Toast.LENGTH_SHORT).show()
                }
        }
    }
    private fun showSuccessDialog() {
        dialog = Dialog(this)
        dialog.setContentView(R.layout.custom_dialog)
        dialog.window?.setBackgroundDrawable(getDrawable(R.drawable.dialog_bg))
        val window = dialog.window
        window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.90).toInt(),
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        val okBtn = dialog.findViewById<Button>(R.id.OKbtn)
        okBtn.setOnClickListener { dialog.dismiss() }

        dialog.show()
    }
}
