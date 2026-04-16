package com.example.myhouse

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView


class DeviceAdapter(
    val context: Context,
    val devices: DevicesData
) : BaseAdapter() {

    override fun getCount(): Int = devices.devices.size

    override fun getItem(position: Int): Any = devices.devices[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {

        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.activity_item_device, parent, false)

        val device = devices.devices[position]

        when (device.id) {

            "Shutter 1.1"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "Chambre 1 volet 1"
            "Shutter 1.2" ->
                view.findViewById<TextView>(R.id.deviceIdText).text = "Chambre 1 volet 2"

            "Shutter 1.3"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "Bureau volet 1"
            "Shutter 1.4" ->
                view.findViewById<TextView>(R.id.deviceIdText).text = "Bureau volet 2"

            "Shutter 1.5"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "Toilette volet 1"
            "Shutter 1.6"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "Chambre 2 volet 1"
            "Shutter 1.7"->
                view.findViewById<TextView>(R.id.deviceIdText).text = "Chambre 2 volet 2"
            "Shutter 1.8" ->
                view.findViewById<TextView>(R.id.deviceIdText).text = "Chambre 2 volet 3"

            "Shutter 1.9" ->
                view.findViewById<TextView>(R.id.deviceIdText).text = "Entrée 1"

            "Shutter 1.10"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "Entrée 2"
            "Shutter 1.11"
                 ->view.findViewById<TextView>(R.id.deviceIdText).text = "Entrée 3"

            "Shutter 2.1"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "Chambre 3 volet 1"
            "Shutter 2.2"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "Chambre 4 volet 1"
            "Shutter 2.3"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "Chambre 4 volet 2"
            "Shutter 2.4"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "Chambre 5 Entrée 1"
            "Shutter 2.5"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "Chambre 5 Entrée 2"
            "Shutter 2.6"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "Chambre 5 Entrée 3"
            "Shutter 2.7"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "Chambre 6 volet 1"
            "Shutter 2.8"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "Chambre 6 volet 2"
            "Shutter 2.9"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "Chambre 7 Entrée 1"
            "Shutter 2.10"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "Chambre 3 Entrée 1"

            "Light 1.1"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "chambre 1"

            "Light 1.2"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "Bureau"
            "Light 1.3"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "Toilette"
            "Light 1.4"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "chambre 2"
            "Light 1.5"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "Garage"
            "Light 1.6"
            ->view.findViewById<TextView>(R.id.deviceIdText).text = "Entrée 2"
            "Light 2.1"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "chambre 3"
            "Light 2.2"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "chambre 4"
            "Light 2.3"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "chambre 5"
            "Light 2.4"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "chambre 6"
            "Light 2.5"
                ->view.findViewById<TextView>(R.id.deviceIdText).text = "chambre 7"



            else -> {
                view.findViewById<TextView>(R.id.deviceIdText).text = "Garage"
            }
        }

        view.findViewById<TextView>(R.id.deviceValueText).text =  " "

        val commandsLayout = view.findViewById<LinearLayout>(R.id.commandsLayout)

        commandsLayout.removeAllViews()

        for(command in device.availableCommands){

            val button = Button(context)
            if(command == "OPEN") {
                button.text = "OUVRIR"
            } else if(command == "CLOSE") {
                button.text = "FERMER"
            } else if(command == "STOP") {
                button.text = "ARRÊTER"
            } else if(command == "TURN ON") {
                button.text = "ALLUMER"
            } else {
                button.text = "ETEINDRE"
            }

            button.setOnClickListener {
                (context as DevicesActivity).sendCommande(device.id, command)
            }

            commandsLayout.addView(button)
        }
        return view
    }
}