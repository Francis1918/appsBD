package com.example.roomdb

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.roomdb.data.AppDatabase
import com.example.roomdb.data.Tarea
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var db: AppDatabase
    private lateinit var edtTitulo: EditText
    private lateinit var edtDescription: EditText
    private lateinit var btnGuardar: Button
    private lateinit var btnConsultar: Button
    private lateinit var txtResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        // Recuperar los elementos del diseño y la base de datos.
        edtTitulo = findViewById(R.id.edt_title)
        edtDescription = findViewById(R.id.edt_description)
        btnGuardar = findViewById(R.id.btn_save)
        btnConsultar = findViewById(R.id.btn_get)
        txtResultado = findViewById(R.id.txt_resultado)
        db = AppDatabase.obtenerBaseDatos(applicationContext)

    }
    //funcion para guardar la tarea
    private fun guardarTarea(){
        val titulo =edtTitulo.text.toString()
        val description = edtDescription.text.toString()
        if(titulo.isBlank()||description.isBlank()){
            Toast.makeText(this,"Complete todos los campos!",
                Toast.LENGTH_SHORT).show()
            return
        }
        lifecycleScope.launch {
            val tarea = Tarea(titulo=titulo, descripcion = description)
            //insertar datos
            db.tareaDao().insertar(tarea)
            Toast.makeText(this@MainActivity,
                "Tarea registrada correctamente",
                Toast.LENGTH_SHORT).show()
            //limpio los campos
            edtTitulo.text.clear()
            edtDescription.text.clear()

        }

    }
    //funcion para consultar la tarea
    private fun consultarTarea(){
        lifecycleScope.launch{
            val tareas = db.tareaDao().obtenerTodas()
            val texto = if (tareas.isEmpty()) {
                "No existen tareas registradas"
            } else {
                tareas.joinToString(separator = "\n\n") { tarea ->
                    "ID ${tarea.id}\nTitulo:${tarea.titulo}\nDescripcion:${tarea.descripcion}"
                }
            }
            txtResultado.text ="TAREAS REGISTRADAS: \n\n$texto"
        }

    }
    //funcion para eliminar la tarea
    private fun eleminarTarea(){

    }
}