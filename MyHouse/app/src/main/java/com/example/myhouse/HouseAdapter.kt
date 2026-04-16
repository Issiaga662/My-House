package com.example.myhouse

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.TextView


class HouseAdapter(
    val context: Context,
    val houses: List<HouseData>
) : BaseAdapter() {

    override fun getCount(): Int = houses.size

    override fun getItem(position: Int): Any = houses[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {

        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.activity_item_house, parent, false)

        val house = houses[position]

        val text = "Maison ${house.houseId}"

        view.findViewById<TextView>(R.id.textView6).text = text

        val button = view.findViewById<Button>(R.id.btnAcceder)

        button.setOnClickListener {
            (context as HousesActivity).goToHouse(house)
        }
        return view
    }
}