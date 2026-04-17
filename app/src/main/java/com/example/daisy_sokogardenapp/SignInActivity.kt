package com.example.daisy_sokogardenapp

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

        // code comes here

        //variables of all views
        val emailEditText : EditText = findViewById(R.id.email)
        val passwordEditText : EditText = findViewById<EditText>(R.id.password)
        val loginBtn = findViewById(R.id.login) as Button
        val signupText : TextView = findViewById(R.id.signup_txt)

        // intent to go to signup
        signupText.setOnClickListener {
            val intent = Intent(applicationContext, SignUpActivity::class.java)
            startActivity(intent)
        }

        //handle login
        loginBtn.setOnClickListener {
            //create userdata
            val userData = RequestParams()

            //Retrieve data i.e email and password from views
            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()


            if(email !="" && password !=""){
                // add email and password to user data
                userData.put("email",email)
                userData.put("password", password)

                //api signIn endpoint
                val api = "https://kmuturi.alwaysdata.net/api/signin"
                // send data to api
                val helper = ApiHelper(applicationContext)
                helper.post_login(api, userData)

            }else{
                Toast.makeText(applicationContext,"please fill out the form completely", Toast.LENGTH_SHORT)
            }
        }
    }
}