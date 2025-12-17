package com.example.daftarmahasiswa.model

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.daftarmahasiswa.R

class StudentAdapter(
    private val studentList: ArrayList<Student>,
    private val onDelete: (Student) -> Unit,
    private val onUpdate: (Student) -> Unit
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val view = inflater.inflate(R.layout.item_student, parent, false)
        return StudentViewHolder(view)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val student = studentList[position]
        holder.bind(student)
    }

    override fun getItemCount(): Int {
        return studentList.size
    }

    inner class StudentViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val itemNama: TextView = view.findViewById(R.id.itemNama)
        private val itemNim: TextView = view.findViewById(R.id.itemNim)
        private val ivDelete: ImageView = view.findViewById(R.id.ivDelete)

        fun bind(student: Student) {
            itemNama.text = student.nama
            itemNim.text = student.nim
            ivDelete.setOnClickListener {
                onDelete(student)
            }
            itemView.setOnClickListener {
                onUpdate(student)
            }
        }
    }

    fun setData(students: List<Student>) {
        studentList.clear()
        studentList.addAll(students)
        notifyDataSetChanged()
    }
}
