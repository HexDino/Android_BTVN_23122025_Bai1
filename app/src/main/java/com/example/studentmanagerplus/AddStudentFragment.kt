package com.example.studentmanagerplus

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.google.android.material.textfield.TextInputEditText

class AddStudentFragment : Fragment() {

    // Sử dụng ViewModel được chia sẻ
    private val viewModel: StudentViewModel by activityViewModels()
    
    private lateinit var etStudentId: TextInputEditText
    private lateinit var etStudentName: TextInputEditText
    private lateinit var etStudentPhone: TextInputEditText
    private lateinit var etStudentAddress: TextInputEditText
    private lateinit var btnSave: Button
    private lateinit var btnCancel: Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_add_student, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        initViews(view)
        setupListeners()
    }

    private fun initViews(view: View) {
        etStudentId = view.findViewById(R.id.etStudentId)
        etStudentName = view.findViewById(R.id.etStudentName)
        etStudentPhone = view.findViewById(R.id.etStudentPhone)
        etStudentAddress = view.findViewById(R.id.etStudentAddress)
        btnSave = view.findViewById(R.id.btnSave)
        btnCancel = view.findViewById(R.id.btnCancel)
    }

    private fun setupListeners() {
        btnSave.setOnClickListener {
            saveStudent()
        }

        btnCancel.setOnClickListener {
            findNavController().navigateUp()
        }
    }

    private fun saveStudent() {
        val id = etStudentId.text.toString().trim()
        val name = etStudentName.text.toString().trim()
        val phone = etStudentPhone.text.toString().trim()
        val address = etStudentAddress.text.toString().trim()

        // Validation
        if (id.isEmpty()) {
            Toast.makeText(requireContext(), "Vui lòng nhập MSSV", Toast.LENGTH_SHORT).show()
            etStudentId.requestFocus()
            return
        }

        // Kiểm tra MSSV đã tồn tại
        if (viewModel.isStudentIdExists(id)) {
            Toast.makeText(requireContext(), "MSSV đã tồn tại!", Toast.LENGTH_SHORT).show()
            etStudentId.requestFocus()
            return
        }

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

        // Tạo sinh viên mới và thêm vào ViewModel
        val newStudent = Student(id, name, phone, address)
        viewModel.addStudent(newStudent)

        Toast.makeText(requireContext(), "Đã thêm sinh viên mới", Toast.LENGTH_SHORT).show()
        
        // Quay lại trang danh sách
        findNavController().navigate(R.id.action_add_to_list)
    }
}
