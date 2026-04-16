package com.example.myhouse

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ListView
import android.widget.TextView

class HousesActivity : AppCompatActivity() {
    private var token: String? = null
    private lateinit var myhouse: HouseData
    private lateinit var adapter: HouseAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_houses)
        getToken()
        getHouses()
        val btnBack = findViewById<Button>(R.id.btnDisconnect)
        val btnAcc = findViewById<Button>(R.id.button)
        btnBack.setOnClickListener {
            finish()
        }
        btnAcc.setOnClickListener {
            goToHouse(myhouse)
        }


    }

    public fun getToken()
    {
        val sharedPref = getSharedPreferences("APP_PREF", MODE_PRIVATE)
        token = sharedPref.getString("TOKEN", null)
    }

    public fun getHouses() {


        Api().get<List<HouseData>>(
            "https://polyhome.lesmoulinsdudev.com/api/houses",
            ::getHousesSuccess,
            token
        )
    }

    fun getHousesSuccess(responseCode:Int, houseDatas: List<HouseData>?) {

        //vu qu'on modifie l'UI, il faut exécuter ce code dans le thread principal
        runOnUiThread {
            if(responseCode == 200 && houseDatas != null) {

                val lstHouses = findViewById<ListView>(R.id.lstHouses)

                //Les autres maisons
                val filtered = houseDatas.filter { it.owner == false }
                adapter = HouseAdapter(this, filtered)
                lstHouses.adapter = adapter

                //Ma maison
                myhouse = (houseDatas.filter { it.owner == true }).get(0)
                findViewById<TextView>(R.id.textView9).setText("Maison "+myhouse.houseId)
            }
            else if(responseCode === 403) {
                Log.d("Response serveur : ", "Accès interdit (token invalide)")
            }else if(responseCode == 500) {
                Log.d("Response serveur : ", "Une erreur s’est produite au niveau du serveur ")
            }
        }
    }

    public fun goToHouse(house: HouseData) {
        val intent = Intent(this, HouseActivity::class.java);
        intent.putExtra("HOUSE_ID", house.houseId)
        intent.putExtra("STATUS", house.owner)
        startActivity(intent);
    }
}