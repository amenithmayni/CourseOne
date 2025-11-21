package com.example.app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.courseone.databinding.ItemTaskBinding
import com.example.courseone.models.Task


class TaskAdapter(
    private val tasks: MutableList<Task>,
    private val onCheckedChange: (Task, Int) -> Unit,
    private val onDeleteClick: (Int) -> Unit
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    inner class TaskViewHolder(private val binding: ItemTaskBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(task: Task, position: Int) {
            // Reset listener to prevent unwanted calls during recycling
            binding.cbDone.setOnCheckedChangeListener(null)

            binding.tvTitle.text = task.title
            binding.cbDone.isChecked = task.isDone

            binding.cbDone.setOnCheckedChangeListener { _, isChecked ->
                if (task.isDone != isChecked) {
                    task.isDone = isChecked
                    val pos = bindingAdapterPosition
                    if (pos != RecyclerView.NO_POSITION) {
                        onCheckedChange(task, pos)
                    }
                }
            }

            binding.btnDelete.setOnClickListener {
                val pos = bindingAdapterPosition
                if (pos != RecyclerView.NO_POSITION) {
                    onDeleteClick(pos)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val binding = ItemTaskBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return TaskViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        holder.bind(tasks[position], position)
    }

    override fun getItemCount(): Int = tasks.size
}