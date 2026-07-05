package com.candela.hirovia

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class AddTaskActivity : Activity() {

    private lateinit var inputTaskTitle: EditText
    private lateinit var inputTaskPriority: EditText
    private lateinit var btnSaveTask: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_task)

        inputTaskTitle = findViewById(R.id.inputTaskTitle)
        inputTaskPriority = findViewById(R.id.inputTaskPriority)
        btnSaveTask = findViewById(R.id.btnSaveTask)

        btnSaveTask.setOnClickListener {
            val title = inputTaskTitle.text.toString().trim()
            val priority = inputTaskPriority.text.toString().trim()

            if (title.isEmpty()) {
                Toast.makeText(this, "Completá la tarea", Toast.LENGTH_SHORT).show()
            } else {
                val finalTitle = if (priority.isEmpty()) title else "$title · Prioridad $priority"
                HiroviaStore.tasks.add(TaskItem(finalTitle))
                Toast.makeText(this, "Tarea agregada", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}
