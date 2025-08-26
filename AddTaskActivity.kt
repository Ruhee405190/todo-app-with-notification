package com.ruhee.todoapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddTaskActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_task)

        val addBtn = findViewById<Button>(R.id.btnAdd)
        val taskInput = findViewById<EditText>(R.id.etTask)

        addBtn.setOnClickListener {
            val task = taskInput.text.toString()
            if (task.isNotEmpty()) {
                NotificationHelper.scheduleNotification(this, task)
                Toast.makeText(this, "Task Saved!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}