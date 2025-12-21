package com.example.studentmanagerplus

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.google.android.material.textfield.TextInputEditText

class UpdateStudentFragment : Fragment() {

    // Sử dụng ViewModel được chia sẻ
    private val viewModel: StudentViewModel by activityViewModels()
    
    private lateinit var tvStudentId: TextView
    private lateinit var etStudentName: TextInputEditText
    private lateinit var etStudentPhone: TextInputEditText
    private lateinit var etStudentAddress: TextInputEditText
    private lateinit var btnUpdate: Button
    private lateinit var btnCancel: Button
    
    private var currentStudent: Student? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_update_student, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initViews(view)
        loadStudentData()
        setupListeners()
    }

    private fun initViews(view: View) {
        tvStudentId = view.findViewById(R.id.tvStudentId)
        etStudentName = view.findViewById(R.id.etStudentName)
        etStudentPhone = view.findViewById(R.id.etStudentPhone)
        etStudentAddress = view.findViewById(R.id.etStudentAddress)
        btnUpdate = view.findViewById(R.id.btnUpdate)
        btnCancel = view.findViewById(R.id.btnCancel)
    }

    private fun loadStudentData() {
        // Lấy sinh viên đã chọn từ ViewModel
        viewModel.selectedStudent.observe(viewLifecycleOwner) { student ->
            student?.let {
                currentStudent = it
                tvStudentId.text = "MSSV: ${it.id}"
                etStudentName.setText(it.name)
                etStudentPhone.setText(it.phone)
                etStudentAddress.setText(it.address)
            }
        }
    }

    private fun setupListeners() {
        btnUpdate.setOnClickListener {
            updateStudent()
        }

        btnCancel.setOnClickListener {
            viewModel.clearSelectedStudent()
            findNavController().navigateUp()
        }
    }

    private fun updateStudent() {
        val name = etStudentName.text.toString().trim()
        val phone = etStudentPhone.text.toString().trim()
        val address = etStudentAddress.text.toString().trim()

        // Validation
        if (name.isEmpty()) {
            Toast.makeText(requireContext(), "Vui lòng nhập họ tên", Toast.LENGTH_SHORT).show()
            etStudentName.requestFocus()
            return
        }

        if (phone.isEmpty()) {
            Toast.makeText(requireContext(), "Vui lòng nhập số điện thoại", Toast.LENGTH_SHORT).show()
            etStudentPhone.requestFocus()
            return
        }

        if (address.isEmpty()) {
            Toast.makeText(requireContext(), "Vui lòng nhập địa chỉ", Toast.LENGTH_SHORT).show()
            etStudentAddress.requestFocus()
            return
        }

        // Cập nhật thông tin sinh viên
        currentStudent?.let { student ->
            val updatedStudent = Student(
                id = student.id,
                name = name,
                phone = phone,
                address = address
            )
            viewModel.updateStudent(updatedStudent)

            Toast.makeText(requireContext(), "Đã cập nhật thông tin", Toast.LENGTH_SHORT).show()
            
            // Xóa sinh viên đã chọn và quay lại danh sách
            viewModel.clearSelectedStudent()
            findNavController().navigate(R.id.action_update_to_list)
        }
    }
}
