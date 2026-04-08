package com.example.recyclerexample
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
class UserAdapter(private val userList:List<User>) :
    RecyclerView.Adapter<UserAdapter.UserViewHolder>(){
    class UserViewHolder(itemView:android.view.View):
        RecyclerView.ViewHolder(itemView){
        val name:TextView=itemView.findViewById(R.id.tvName)
        val age:TextView=itemView.findViewById(R.id.tvAge)
        val city:TextView=itemView.findViewById(R.id.tvCity)
        val occupation:TextView=itemView.findViewById(R.id.tvOccupation)
    }
    override fun onCreateViewHolder(parent:ViewGroup,viewType:Int):UserViewHolder{
        val view=LayoutInflater.from(parent.context)
            .inflate(R.layout.item_user,parent,false)
        return UserViewHolder(view)
    }
    override fun onBindViewHolder(holder:UserViewHolder,position:Int){
        val user=userList[position]
        holder.name.text="Name:${user.name}"
        holder.age.text="Age:${user.age}"
        holder.city.text="City:${user.city}"
        holder.occupation.text="Occupation:${user.occupation}"
    }
    override fun getItemCount():Int{
        return userList.size
    }
}