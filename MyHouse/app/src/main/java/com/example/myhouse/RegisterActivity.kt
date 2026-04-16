package com.example.myhouse

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.EditText

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)
    }

    public fun goToLogin(view: View)
    {
        finish();
    }


    public fun register(view: View)
    {

        val login = findViewById<EditText>(R.id.txtRegisterMail).text.toString()
        val password = findViewById<EditText>(R.id.txtRegisterPassword).text.toString()

        val registerData = RegisterData(
            login = login,
            password = password
        )
        Api().post<RegisterData>(
            "https://polyhome.lesmoulinsdudev.com/api/users/register",
            registerData,
            ::registerSuccess
        )
    }
    public fun registerSuccess(responseCode: Int)
    {
        if (responseCode == 200) {
                finish() // Retour à l'écran précédent

        }else if(responseCode === 400) {
            Log.d("Response serveur : ", "Les données fournies sont incorrectes")
        }else if(responseCode == 409) {

            Log.d("Response serveur : ", "Le login est déjà utilisé par un autre compte ")
        }else if(responseCode == 500) {

            Log.d("Response serveur : ", "Une erreur s’est produite au niveau du serveur ")
        }


    }
}