package com.example.daisy_sokogardenapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // code comes here

        //create variables for all views
        val productNameTxt : TextView = findViewById(R.id.product_name)
        val productDescTxt : TextView = findViewById(R.id.product_description)
        val productCostTxt : TextView = findViewById(R.id.product_cost)
        val productImgView : ImageView = findViewById(R.id.product_photo)

        //retrieve product info from intent

        val productName = intent.getStringExtra("product_name")
        val productCost = intent.getIntExtra("product_cost",0)
        val productDescription = intent.getStringExtra("product_description")
        val productImage = intent.getStringExtra("product_image")

        // put product info to corresponding view
        productNameTxt.text= productName
        productCostTxt.text= "Ksh $productCost"
        productDescTxt.text= productDescription

        //for the image-we define url
        val imageUrl= "https://kmuturi.alwaysdata.net/static/images/ $productImage"

//        use glide to load image
        Glide.with(applicationContext)
            .load(imageUrl)
            .placeholder(R.mipmap.ic_launcher)
            .into(productImgView)

        //end


        val phoneEditText : EditText = findViewById(R.id.phoneTxt)
        val payBtn : Button = findViewById(R.id.payBtn)

        payBtn.setOnClickListener {
            val data = RequestParams()

            val phone = phoneEditText.text.toString()

            if(phone.length != 12){
                Toast.makeText(applicationContext, "Enter valid number", Toast.LENGTH_SHORT)

            }else{
                data.put("phone",phone)
                data.put("amount",productCost)

                val api ="https://kmuturi.alwaysdata.net/api/make_payment"

                val helper = ApiHelper(applicationContext)
                helper.post(api, data)


            }

        }
    }
}