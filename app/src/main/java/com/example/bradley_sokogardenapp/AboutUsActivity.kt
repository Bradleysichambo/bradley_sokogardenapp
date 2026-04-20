package com.example.bradley_sokogardenapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

class AboutUsActivity : AppCompatActivity() {
    lateinit var tts : TextToSpeech
    lateinit var speechTxt : TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_about_us)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//   code comes here

//        create variables for our views

        var  aboutTxt : TextView = findViewById(R.id.aboutTxt)
        val listenBtn : Button =findViewById(R.id.listenBtn)

//        create the tts object
        tts  = TextToSpeech(this){
            if(it== TextToSpeech.SUCCESS){
                tts.language = Locale.US


            }
        }
//        end of tts initialization
//        on click listerner for listenbtn



        listenBtn.setOnClickListener {
            val text = aboutTxt.text.toString()
            tts.speak(text, TextToSpeech.QUEUE_FLUSH,null, null)
        }
//        end of listen Btn lister

        val speakBtn : Button =findViewById(R.id.speakBtn)
        speechTxt = findViewById(R.id.speechTxt)

        speakBtn.setOnClickListener {
            speakNow()
        }


    }

//    clean up function for tts

    override fun onDestroy() {
        tts.stop()
        tts.shutdown()
        super.onDestroy()
    }
//    end of clean up function for tts

//    speak now function

    private fun speakNow(){
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault())
        intent.putExtra(RecognizerIntent.EXTRA_PROMPT,"Speak now...")

        try {
            startActivityForResult(intent,100)
        } catch (e : Exception){
            Toast.makeText(applicationContext,"Speech to text is not supported", Toast.LENGTH_LONG).show()

        }
    }

//    end of speak now function

    // capture intent result after speak now

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode== 100 && resultCode == Activity.RESULT_OK && data !=null){
            val result = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            speechTxt.text = result?.get(0) ?: "Could not understand what you said"
        }
    }


}