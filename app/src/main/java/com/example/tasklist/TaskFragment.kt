package com.example.tasklist

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TaskFragment : Fragment(R.layout.fragment_task) {

    private val viewModel: TaskViewModel by viewModels()

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView =
            view.findViewById<RecyclerView>(R.id.recyclerView)

        val addButton =
            view.findViewById<Button>(R.id.addButton)

        val loadingLayout =
            view.findViewById<LinearLayout>(R.id.loadingLayout)

        val adapter = TaskAdapter()

        recyclerView.layoutManager =
            LinearLayoutManager(requireContext())

        recyclerView.adapter = adapter

        viewModel.state.observe(viewLifecycleOwner) { state ->

            adapter.setTasks(state.tasks)

            if (state.isLoading) {
                loadingLayout.visibility = View.VISIBLE
                recyclerView.visibility = View.GONE
                addButton.isEnabled = false
            } else {
                loadingLayout.visibility = View.GONE
                recyclerView.visibility = View.VISIBLE
                addButton.isEnabled = true
            }
        }

        addButton.setOnClickListener {
            viewModel.addTask()
        }
    }
}