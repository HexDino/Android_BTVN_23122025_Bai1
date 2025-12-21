package com.example.studentmanagerplus

import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.core.view.MenuProvider
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class StudentListFragment : Fragment() {

    private lateinit var rvStudents: RecyclerView
    private lateinit var studentAdapter: StudentAdapter
    
    // Sử dụng ViewModel được chia sẻ
    private val viewModel: StudentViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_student_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView(view)
        setupMenu()
        observeData()
    }

    private fun setupRecyclerView(view: View) {
        rvStudents = view.findViewById(R.id.rvStudents)
        
        studentAdapter = StudentAdapter(mutableListOf()) { student ->
            // Chọn sinh viên và chuyển đến trang cập nhật
            viewModel.selectStudent(student)
            findNavController().navigate(R.id.action_list_to_update)
        }

        rvStudents.layoutManager = LinearLayoutManager(requireContext())
        rvStudents.adapter = studentAdapter
    }

    private fun setupMenu() {
        requireActivity().addMenuProvider(object : MenuProvider {
            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
                menuInflater.inflate(R.menu.menu_main, menu)
            }

            override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
                return when (menuItem.itemId) {
                    R.id.menu_add_student -> {
                        // Chuyển đến trang thêm sinh viên
                        findNavController().navigate(R.id.action_list_to_add)
                        true
                    }
                    else -> false
                }
            }
        }, viewLifecycleOwner, Lifecycle.State.RESUMED)
    }

    private fun observeData() {
        // Quan sát danh sách sinh viên từ ViewModel
        viewModel.students.observe(viewLifecycleOwner) { students ->
            studentAdapter = StudentAdapter(students.toMutableList()) { student ->
                viewModel.selectStudent(student)
                findNavController().navigate(R.id.action_list_to_update)
            }
            rvStudents.adapter = studentAdapter
        }
    }
}

