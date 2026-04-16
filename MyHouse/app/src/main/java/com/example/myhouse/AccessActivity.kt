package com.example.myhouse

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AccessActivity : AppCompatActivity() {
    var token: String? = null
    private var houseId: Int = 0
    private lateinit var adapter: UserAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_access)
        getToken()
        getUsers()

        val btnBack = findViewById<Button>(R.id.btnBackBottom)
        btnBack.setOnClickListener {
            finish()
        }
    }



    public fun getToken()
    {
        val sharedPref = getSharedPreferences("APP_PREF", MODE_PRIVATE)
        token = sharedPref.getString("TOKEN", null)
    }

    fun addAccess(view: View) {
        val userLogin = findViewById<EditText>(R.id.etLogin).text.toString()
        val userData = UserData(userLogin = userLogin)
        findViewById<EditText>(R.id.etLogin).setText("")

        Api().post<UserData, UserData>(
            "https://polyhome.lesmoulinsdudev.com/api/houses/$houseId/users",
            userData,
            ::getAccessSuccess,
            token
        )
    }

    fun getAccessSuccess(responseCode: Int, responseData: UserData?) {
        if (responseCode == 200) {
            getUsers()
        } else if(responseCode === 400) {
            Log.d("Response serveur : ", "Les données fournies sont incorrectes")
        }else if(responseCode == 403) {
            Log.d("Response serveur : ", "Accès interdit (token invalide ou ne correspondant pas au  \n" +
                    "Propriétaire ou a un invité de la maison) ")
        }else if(responseCode == 409) {
            Log.d("Response serveur : ", " L’utilisateur est déjà associé à la maison")
        }else if(responseCode == 500) {
            Log.d("Response serveur : ", "Une erreur s’est produite au niveau du serveur ")
        }
    }

    public fun getUsers() {
        houseId = intent.getIntExtra("HOUSE_ID", 0)
        Api().get<List<UserData>?>(
            "https://polyhome.lesmoulinsdudev.com/api/houses/$houseId/users",
            ::getUsersSuccess,
            token
        )
    }

    fun getUsersSuccess(responseCode:Int, userDatas: List<UserData>?) {

        //vu qu'on modifie l'UI
        runOnUiThread {
            if(responseCode == 200 && userDatas != null) {

                val lstOrder = findViewById<ListView>(R.id.lvUsers)

                adapter = UserAdapter(this, userDatas)
                lstOrder.adapter = adapter
            } else if(responseCode === 400) {
                Log.d("Response serveur : ", "Les données fournies sont incorrectes")
            }else if(responseCode == 403) {
                Log.d("Response serveur : ", "Accès interdit (token invalide ou ne correspondant pas au  \n" +
                        "Propriétaire ou a un invité de la maison) ")
            }else if(responseCode == 500) {
                Log.d("Response serveur : ", "Une erreur s’est produite au niveau du serveur ")
            }
        }
    }
    public fun removeUser(user :UserData){

        Api().delete<UserData>(
            "https://polyhome.lesmoulinsdudev.com/api/houses/$houseId/users",
            user,
            ::removeUserSuccess,
            token
        )
    }

    public fun removeUserSuccess(responseCode: Int) {
        if (responseCode == 200) {
            getUsers()
        } else if(responseCode === 400) {
            Log.d("Response serveur : ", "Les données fournies sont incorrectes")
        }else if(responseCode == 403) {
            Log.d("Response serveur : ", "Accès interdit (token invalide ou ne correspondant pas au  \n" +
                    "Propriétaire ou a un invité de la maison) ")
        }else if(responseCode == 500) {
            Log.d("Response serveur : ", "Une erreur s’est produite au niveau du serveur ")
        }
    }
}