package com.example.bradley_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignInActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        code come here
        val emailEditText :EditText= findViewById(R.id.email)
        val passwordEditText : EditText =findViewById(R.id.password)
        val loginBtn  : Button = findViewById(R.id.login)
        val signupTxt : TextView = findViewById(R.id.signup)

        signupTxt.setOnClickListener {
            startActivity(Intent(applicationContext, SignUpActivity::class.java))
        }

//        handle login

        loginBtn.setOnClickListener {
//            api sign in end point
            val api="https://kmuturi.alwaysdata.net/api/signin"



//            create user form data

            val  user_data = RequestParams()

//            retrieve text ie email and password from the views
            val email =emailEditText.text.toString()
            val password =passwordEditText.text.toString()


//            add the email and password to user data
            if (email!=""&& password!=""){
                user_data.put("email",email)
                user_data.put("password",password)

//            send data to server

                val helper= ApiHelper(applicationContext)

//            call the login function
                helper.post_login(api,user_data)
            }else{
                Toast.makeText(applicationContext,"Please fill the form completely", Toast.LENGTH_SHORT).show()
            }

        }
    }
}