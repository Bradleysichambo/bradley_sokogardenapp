package com.example.bradley_sokogardenapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ContactUsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contact_us)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        code comes here
//        call btn
        val callBtn : Button = findViewById(R.id.call_btn)
        callBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:0759874520"))
            startActivity(intent)
        }

//        end of call btn

        val textBtn : Button = findViewById(R.id.text_btn)
        textBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("smsto:0759874520")
                putExtra("sms_body", "hello this is a text message")
            }
            startActivity(intent)
        }

            val  whatsappBtn : Button =findViewById(R.id.whatsapp_btn)
            whatsappBtn.setOnClickListener {
              val  intent = Intent (Intent.ACTION_VIEW, Uri.parse("https://wa.me/254716730804"))
                startActivity(intent)
            }

    }
}