package com.example.daftarmahasiswa

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.daftarmahasiswa.model.AppDatabase
import com.example.daftarmahasiswa.model.Student
import com.example.daftarmahasiswa.model.StudentAdapter
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var studentAdapter: StudentAdapter
    private lateinit var etNama: EditText
    private lateinit var etNim: EditText
    private lateinit var btnSave: Button
    private var studentToUpdate: Student? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNama = findViewById(R.id.etNama)
        etNim = findViewById(R.id.etNim)
        btnSave = findViewById(R.id.btnSave)
        val rvStudent: RecyclerView = findViewById(R.id.rvStudent)

        db = AppDatabase.getDatabase(this)

        studentAdapter = StudentAdapter(arrayListOf(),
            onDelete = {
                deleteStudent(it)
            },
            onUpdate = {
                prepareUpdate(it)
            }
        )

        rvStudent.adapter = studentAdapter
        rvStudent.layoutManager = LinearLayoutManager(this)

        loadData()

        btnSave.setOnClickListener {
            if (studentToUpdate == null) {
                saveStudent()
            } else {
                updateStudent()
            }
        }
    }

    private fun saveStudent() {
        val nama = etNama.text.toString()
        val nim = etNim.text.toString()

        if (nama.isNotEmpty() && nim.isNotEmpty()) {
            val newStudent = Student(nama = nama, nim = nim)
            lifecycleScope.launch {
                db.studentDao().insertStudent(newStudent)
                loadData()
                clearForm()
            }
        }
    }

    private fun updateStudent() {
        studentToUpdate?.let {
            it.nama = etNama.text.toString()
            it.nim = etNim.text.toString()

            lifecycleScope.launch {
                db.studentDao().updateStudent(it)
                loadData()
                clearForm()
                studentToUpdate = null
                btnSave.text = getString(R.string.simpan)
            }
        }
    }

    private fun deleteStudent(student: Student) {
        lifecycleScope.launch {
            db.studentDao().deleteStudent(student)
            loadData()
        }
    }

    private fun prepareUpdate(student: Student) {
        studentToUpdate = student
        etNama.setText(student.nama)
        etNim.setText(student.nim)
        btnSave.text = getString(R.string.update)
    }

    private fun loadData() {
        lifecycleScope.launch {
            val students = db.studentDao().getAllStudents()
            studentAdapter.setData(students)
        }
    }

    private fun clearForm() {
        etNama.text.clear()
        etNim.text.clear()
    }
}
