package com.example.recyclerexample
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity:AppCompatActivity() {
    override fun onCreate(savedInstanceState:Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val recyclerView=findViewById<RecyclerView>(R.id.recyclerView)
        val userList = listOf(
            User("John", 25, "New York", "Engineer"),
            User("Alice", 30, "London", "Designer"),
            User("Bob", 22, "Toronto", "Student"),
            User("Emma", 28, "Sydney", "Developer"),
            User("David", 35, "Dubai", "Manager"),
            User("Sophia", 27, "Paris", "Analyst"),
            User("Liam", 24, "Berlin", "Intern")
        )
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = UserAdapter(userList)
    }
}