package com.example.daisy_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // code comes here

        MobileAds.initialize(applicationContext)

        val adView: AdView = findViewById(R.id.adView)
        val adRequest = AdRequest.Builder().build()
        adView.loadAd(adRequest)

        //signup btn

        val signUpBtn: Button = findViewById(R.id.signup)
        signUpBtn.setOnClickListener {
            val intent = Intent(applicationContext, SignUpActivity::class.java)
            startActivity(intent)
        }
        // signin btn
        val signInBtn: Button = findViewById(R.id.signin)
        signInBtn.setOnClickListener {
            val intent = Intent(applicationContext, SignInActivity::class.java)
            startActivity(intent)
        }
        //contact btn
        val contactBtn: Button = findViewById(R.id.contact)
        contactBtn.setOnClickListener {
            val intent = Intent(applicationContext, ContactUsActivity::class.java)
            startActivity(intent)

        }
        // about btn
        val aboutBtn: Button = findViewById(R.id.about)
        aboutBtn.setOnClickListener {
            val intent = Intent(applicationContext, AboutUsActivity::class.java)
            startActivity(intent)

        }
        // log out
        val logoutBtn : Button = findViewById(R.id.logout)
        logoutBtn.setOnClickListener {
            getSharedPreferences("user_session", MODE_PRIVATE).edit().clear().apply()
            recreate()
        }
        // end of log out

        val usernameTxt : TextView = findViewById(R.id.username_txt)

        // check user is logged in
        val prefs = getSharedPreferences("user_session", MODE_PRIVATE)
        val username = prefs.getString("username", "")

        if(username== ""){
            logoutBtn.visibility= View.GONE
            usernameTxt.visibility = View.GONE

        } else {
            signInBtn.visibility = View.GONE
            signUpBtn.visibility = View.GONE
            logoutBtn.visibility = View.VISIBLE
            usernameTxt.visibility = View.VISIBLE
            usernameTxt.text = "Welcome $username"

        }

        // get the view
        val progressbar : ProgressBar = findViewById(R.id.progress_bar)
        val recyclerview : RecyclerView = findViewById(R.id.recycler_view)

        // api endpoint for get products
        val api = "https://kmuturi.alwaysdata.net/api/get_products"

        // get helper to fetch products
        val helper = ApiHelper(applicationContext)
        helper.loadProducts(api,recyclerview,progressbar)
    }
}