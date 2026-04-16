package com.example.myhouse

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.EditText

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        //Pour le teste
        findViewById<EditText>(R.id.txtMail).setText("mon@g.com")
        findViewById<EditText>(R.id.txtPassword).setText("12345678")
    }

    //Création d'un nouveau compte
    public fun registerNewAccount(view: View)
    {
        val intent = Intent(this, RegisterActivity::class.java);
        startActivity(intent);
    }

    fun login(view: View) {

        val mail = findViewById<EditText>(R.id.txtMail).text.toString()
        val password = findViewById<EditText>(R.id.txtPassword).text.toString()


        val loginData = LoginData(
            login = mail,
            password = password
        )
        Api().post<LoginData, TokenData>(
            "https://polyhome.lesmoulinsdudev.com/api/users/auth",
            loginData,
            ::loginSuccess // la fonction qui récupère le retour du serveur
        )

    }

    public fun loginSuccess(responseCode:Int,tokenData: TokenData?)
    {

        if (responseCode == 200 ) {
            val token = tokenData?.token

            //stockage du token localement
            val sharedPref = getSharedPreferences("APP_PREF", MODE_PRIVATE)
            sharedPref.edit().putString("TOKEN", token).apply()

            val intent = Intent(this, HousesActivity::class.java)

            startActivity(intent)
        }else if(responseCode === 400) {
            Log.d("Response serveur : ", "Les données fournies sont incorrectes")
        }else if(responseCode == 404) {

            Log.d("Response serveur : ", "Aucun utilisateur ne correspond aux identifiants donnés ")
        }else if(responseCode == 500) {

            Log.d("Response serveur : ", "Une erreur s’est produite au niveau du serveur ")
        }
    }

}