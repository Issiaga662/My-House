package com.example.myhouse

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HouseActivity : AppCompatActivity() {
    private var token: String? = null
    private var houseId: Int = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_house)
        getToken()

        initializeHouse()
        val btnBack = findViewById<Button>(R.id.btnBackBottom) // bouton retour
        btnBack.setOnClickListener {
            finish()
        }
    }

    public fun getToken()
    {
        val sharedPref = getSharedPreferences("APP_PREF", MODE_PRIVATE)
        token = sharedPref.getString("TOKEN", null)
    }

    public fun initializeHouse() {
        houseId = intent.getIntExtra("HOUSE_ID",0)
        findViewById<TextView>(R.id.textView13).setText("Maison "+ houseId)
        val status = intent.getBooleanExtra("STATUS", true)

        if(status){
            findViewById<TextView>(R.id.textView14).setText(": PROPRIAITAIRE")
        } else {
            findViewById<TextView>(R.id.textView14).setText(": INVITE")
        }
    }
    public fun goToAccess(view: View){
        val intent = Intent(this, AccessActivity::class.java)
        intent.putExtra("HOUSE_ID", houseId)
        startActivity(intent)
    }

    public fun goToDevices(view: View){
        val intent = Intent(this, DevicesActivity::class.java)
        intent.putExtra("HOUSE_ID", houseId)
        startActivity(intent)
    }
}