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

class SignUpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        code comes here

//        create variable for our views

        val usernameEditText : EditText =findViewById(R.id.username)
        val emailEditText : EditText =findViewById(R.id.email)
        val phoneEditText : EditText = findViewById(R.id.phone)
        val  passwordEditText : EditText = findViewById(R.id.password)


        val signUpBtn : Button = findViewById(R.id.signup_btn)
        val signInTxt : TextView = findViewById(R.id.signin_txt)

        signInTxt.setOnClickListener {
            val intent = Intent(applicationContext, SignInActivity::class.java)
            startActivity(intent)
        }

//        end of  intent to signin activity

//        handle sign up

        signUpBtn.setOnClickListener {
//            create user data
            val userData = RequestParams()


            val email =emailEditText.text.toString()
            val username = usernameEditText.text.toString()
            val phone = phoneEditText.text.toString()
            val password = passwordEditText.text.toString()

            if(email!=""&& username!=""&& phone!="" && password !=""){
//                add the data to the user data container
                userData.put("email", email)
                userData.put("username",username)
                userData.put("phone",phone)
                userData.put("password", password)

//            api endpoint for sign up
                val api = "https://kmuturi.alwaysdata.net/api/signup"
//            use the api helper to send data to the server
                val helper = ApiHelper(applicationContext)
                helper.post(api,userData)

            }else{
                Toast.makeText(applicationContext,"Please fill in the form competely", Toast.LENGTH_SHORT).show()
            }

        }

    }
}