package com.example.courseone

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.app.adapters.TaskAdapter
import com.example.courseone.data.TaskDatabaseHelper
import com.example.courseone.databinding.ActivityMainBinding
import com.example.courseone.models.Task
import java.util.UUID

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: TaskAdapter
    private lateinit var dbHelper: TaskDatabaseHelper
    private val tasks: MutableList<Task> = mutableListOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialisation de la base de données
        dbHelper = TaskDatabaseHelper(this)

        // Charger les tâches depuis la base
        loadTasks()

        // Configurer l’adaptateur du RecyclerView
        adapter = TaskAdapter(
            tasks,
            onCheckedChange = { _, _ -> updateTasks() },
            onDeleteClick = { pos -> deleteTask(pos) }
        )

        binding.rvTasks.layoutManager = LinearLayoutManager(this)
        binding.rvTasks.adapter = adapter

        // Bouton d’ajout
        binding.btnAdd.setOnClickListener {
            addTaskFromInput()
        }
    }

    // ✅ Ajouter une tâche
    private fun addTaskFromInput() {
        val title = binding.etTask.text.toString().trim()

        if (title.isEmpty()) {
            Toast.makeText(this, "Please enter a task", Toast.LENGTH_SHORT).show()
            return
        }

        val task = Task(
            id = UUID.randomUUID().toString(),
            title = title,
            isDone = false
        )

        dbHelper.insertTask(task)
        tasks.add(0, task)
        adapter.notifyItemInserted(0)
        binding.rvTasks.scrollToPosition(0)
        binding.etTask.setText("")
    }

    // ✅ Supprimer une tâche
    private fun deleteTask(pos: Int) {
        if (pos >= 0 && pos < tasks.size) {
            val task = tasks[pos]
            dbHelper.deleteTask(task.id)
            tasks.removeAt(pos)
            adapter.notifyItemRemoved(pos)
        }
    }

    // ✅ Mettre à jour toutes les tâches
    private fun updateTasks() {
        for (task in tasks) {
            dbHelper.updateTask(task)
        }
    }

    // ✅ Charger toutes les tâches depuis la base
    private fun loadTasks() {
        tasks.clear()
        tasks.addAll(dbHelper.getAllTasks())
    }
}
