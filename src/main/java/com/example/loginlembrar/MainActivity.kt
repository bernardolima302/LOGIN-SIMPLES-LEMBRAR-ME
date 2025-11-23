package com.example.loginlembrar

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Switch
import android.content.SharedPreferences

class MainActivity : AppCompatActivity() {

    private lateinit var prefs: SharedPreferences

    private lateinit var editUsername: EditText
    private lateinit var editPassword: EditText
    private lateinit var switchLembrar: Switch
    private lateinit var buttonEntrar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editUsername = findViewById(R.id.editUsername)
        editPassword = findViewById(R.id.editPassword)
        switchLembrar = findViewById(R.id.switchLembrar)
        buttonEntrar = findViewById(R.id.buttonEntrar)

        prefs = getSharedPreferences("prefs_login", MODE_PRIVATE)

        // Recupera o estado do switch
        val lembrar = prefs.getBoolean("lembrar", false)
        switchLembrar.isChecked = lembrar

        // Se lembrar for true, preencher o username
        if (lembrar) {
            val nomeSalvo = prefs.getString("username", "")
            editUsername.setText(nomeSalvo)
        }

        buttonEntrar.setOnClickListener {
            if (switchLembrar.isChecked) {
                prefs.edit().apply {
                    putString("username", editUsername.text.toString())
                    putBoolean("lembrar", true)
                    apply()
                }
            } else {
                prefs.edit().apply {
                    remove("username")
                    putBoolean("lembrar", false)
                    apply()
                }
            }
        }
    }
}
