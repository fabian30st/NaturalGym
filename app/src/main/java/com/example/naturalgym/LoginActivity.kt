package com.example.naturalgym

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.sql.Connection
import kotlin.jvm.java

class LoginActivity : AppCompatActivity() {

    private lateinit var usuario: EditText
    private lateinit var clave: EditText
    private lateinit var lblregistrar: TextView
    private lateinit var btnIngresar: Button



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.login)
        usuario = findViewById(R.id.txtusuario)
        clave = findViewById(R.id.txtclave)
        lblregistrar = findViewById(R.id.lblregistrar)
        btnIngresar = findViewById<Button>(R.id.btnIngresar)

        btnIngresar.setOnClickListener{

            val intent: Intent = Intent(this, Pantalla2Activity::class.java)
            startActivity(intent)
        }




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}