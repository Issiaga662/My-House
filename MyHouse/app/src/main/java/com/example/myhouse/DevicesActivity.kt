package com.example.myhouse

import android.content.Context.MODE_PRIVATE
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ListView

class DevicesActivity : AppCompatActivity() {
    private var token: String? = null
    private var houseId: Int = 0
    private lateinit var adapter: DeviceAdapter
    private lateinit var devicesDatas: DevicesData
    private var currentFilter: String? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_devices)
        getToken()
        getDevices()
        val btnShutters = findViewById<Button>(R.id.btnShutters)
        val btnGarage = findViewById<Button>(R.id.btnGarage)
        val btnLights = findViewById<Button>(R.id.btnLights)
        val btnBack = findViewById<Button>(R.id.btnBack)

        // Listeners
        btnBack.setOnClickListener {
            finish()
        }
        btnShutters.setOnClickListener {
            showDevices("rolling shutter")
        }
        btnGarage.setOnClickListener {
            showDevices("garage door")
        }
        btnLights.setOnClickListener {
            showDevices("light")
        }
    }

    public fun getToken()
    {
        val sharedPref = getSharedPreferences("APP_PREF", MODE_PRIVATE)
        token = sharedPref.getString("TOKEN", null)
    }

    public fun getDevices() {
        houseId = intent.getIntExtra("HOUSE_ID",0)
        Api().get<DevicesData>(
            "https://polyhome.lesmoulinsdudev.com/api/houses/${houseId}/devices",
            ::getDevicesSuccess,
            token
        )
    }

    fun getDevicesSuccess(responseCode:Int, devicesDatas: DevicesData?) {

        //vu qu'on modifie l'UI
        runOnUiThread {
            if(responseCode == 200 && devicesDatas != null) {
                this.devicesDatas = devicesDatas
                showDevices("rolling shutter")   //filtre par défaut

            } else if(responseCode === 400) {
                Log.d("Response serveur : ", "Les données fournies sont incorrectes")
            } else if(responseCode == 403) {
                Log.d("Response serveur : ", "Accès interdit (token invalide ou ne correspondant pas au  \n"+
                        "propriétaire de la maison ou à un tiers ayant accès)")
            } else if(responseCode == 500) {
                Log.d("Response serveur : ", "Une erreur s’est produite au niveau du serveur ")
            }
        }
    }
    public fun sendCommande(devicesId: String, commande: String) {

        val commandeData = CommandeData(command = commande)
        Api().post<CommandeData>(
            "https://polyhome.lesmoulinsdudev.com/api/houses/${houseId}/devices/${devicesId}/command",
            commandeData,
            ::sendCommandeSuccess,
            token
        )
    }

    public fun sendCommandeSuccess(responseCode: Int) {

        if (responseCode == 200) {
            Log.d("Response serveur : ", "Requête acceptée")
        } else if(responseCode == 403) {
            Log.d("Response serveur : ", "Accès interdit (token invalide ou ne correspondant pas au  \n"+
                    "propriétaire de la maison ou à un tiers ayant accès)")
        } else if(responseCode == 500) {
            Log.d("Response serveur : ", "Une erreur s’est produite au niveau du serveur ")
        }
    }

    // filtrer l'affichage selon le type du périphérique
    fun showDevices(type: String){

        currentFilter = type

        val filtered = devicesDatas.devices.filter { it.type == type }

        val listView = findViewById<ListView>(R.id.devicesListView)

        adapter = DeviceAdapter(this, DevicesData(filtered))

        listView.adapter = adapter

        updateActionButtons(type)
    }
    //Fonction pour changer l'action des boutons
    fun updateActionButtons(type: String){

        val btn1 = findViewById<Button>(R.id.btnAction1)
        val btn2 = findViewById<Button>(R.id.btnAction2)

        if(type == "light"){

            btn1.text = "Allumer tout"
            btn2.text = "Éteindre tout"

            btn1.setOnClickListener { sendCommandToAll("TURN ON") }
            btn2.setOnClickListener { sendCommandToAll("TURN OFF") }

        }else{

            btn1.text = "Ouvrir tout"
            btn2.text = "Fermer tout"

            btn1.setOnClickListener { sendCommandToAll("OPEN") }
            btn2.setOnClickListener { sendCommandToAll("CLOSE") }
        }
    }

    fun sendCommandToAll(command: String){

        val devices = devicesDatas.devices.filter { it.type == currentFilter }

        for(device in devices){
            sendCommande(device.id, command)
        }
    }
}