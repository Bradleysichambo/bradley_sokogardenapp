package com.example.bradley_sokogardenapp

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
import com.google.android.gms.common.api.Api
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
//        code does here
        val productNameTxt : TextView = findViewById(R.id.product_name)
        val productDescTxt : TextView = findViewById(R.id.product_description)
        val  productCostTxt : TextView = findViewById(R.id.product_cost)
        val  productImageView : ImageView = findViewById(R.id.product_photo)

//        retrieve product information passed inside intent

        val productName = intent.getStringExtra("product_name")
        val productDesc = intent.getStringExtra("product_description")
        val productImage =intent.getStringExtra("product_image")
        val productCost = intent.getIntExtra("product_cost",0)
        val productId  = intent.getIntExtra("product_id",0)

//        put he data inside the corresponding views

        productNameTxt.text =productName
        productDescTxt.text = productDesc
        productCostTxt.text="ksh $productCost"
         val imgUrl =" https://kmuturi.alwaysdata.net/static/image/$productImage"

        Glide.with(applicationContext)
            .load(imgUrl)
            .placeholder(R.mipmap.ic_launcher)
            .into(productImageView)

//        find the views fast
        val phonEditText : EditText = findViewById(R.id.mpesa_txt)
        val payNowBtn : Button = findViewById(R.id.pay_btn)


        payNowBtn.setOnClickListener {
            val data = RequestParams()

            val phone =phonEditText.text.toString()

            if(phone==""|| phone.length < 10){
                Toast.makeText(applicationContext, "Enter valid number", Toast.LENGTH_SHORT).show()
            }else{
//                 add data i.e phone and amount to data variable

                data.put("phone", phone)
                data.put("amount", productCost)

                val api ="https://kmuturi.alwaysdata.net/api/mpesa_payment"

                val helper = ApiHelper(applicationContext)
                helper.post(api,data)
            }
        }

    }
}