package com.example.myfirstroom

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myfirstroom.database.NoteRoomDatabase
import com.example.myfirstroom.databinding.ActivityMainBinding
import com.example.myfirstroom.databinding.ActivityTambahDataBinding

class MainActivity : AppCompatActivity() {
    private lateinit var DB : NoteRoomDatabase
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        DB= NoteRoomDatabase.getDatabase(this)
        binding.fabAdd.setOnClickListener {
            startActivity(Intent(this, TambahData::class.java))
        }
    }
}