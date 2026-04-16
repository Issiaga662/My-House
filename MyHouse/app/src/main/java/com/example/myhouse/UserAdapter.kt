package com.example.myhouse

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.TextView

class UserAdapter(
    val context: Context,
    val users: List<UserData>
) : BaseAdapter() {

    override fun getCount(): Int = users.size

    override fun getItem(position: Int): Any = users[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {

        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.activity_item_user, parent, false)

        val user = users[position]



        view.findViewById<TextView>(R.id.tvUserLogin).text = user.userLogin

        val button = view.findViewById<Button>(R.id.btnRemoveAccess)

        button.setOnClickListener {
            (context as AccessActivity).removeUser(user)
        }
        return view
    }
}