package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.ui.AppBarConfiguration
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import com.example.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        var miNumero: EditText =findViewById(R.id.etCampoEdad)
        val miBoton: Button=findViewById(R.id.btnResultado)
        val textoResultado: TextView=findViewById(R.id.tvResultado)

        miBoton.setOnClickListener {

            val numeroResultado = miNumero.text.toString().toIntOrNull()

            actualizarMensajeSegunEdad(numeroResultado, textoResultado)
        }

        val botonDecremento: Button=findViewById(R.id.btnDecremento)
        val botonIncremento: Button=findViewById(R.id.btnIncrementar)

        botonDecremento.setOnClickListener {

            var numeroResultado = miNumero.text.toString().toIntOrNull()

            if (numeroResultado == null) {
                textoResultado.text = "Introduce algun numero"
            } else {
                numeroResultado--

                miNumero.setText(numeroResultado.toString())

                actualizarMensajeSegunEdad(numeroResultado, textoResultado)
            }
        }

        botonIncremento.setOnClickListener {

            var numeroResultado = miNumero.text.toString().toIntOrNull()

            if (numeroResultado == null){
                textoResultado.text = "Introduce algun numero"
            }else{
                numeroResultado++
                miNumero.setText(numeroResultado.toString())

                actualizarMensajeSegunEdad(numeroResultado, textoResultado)
            }
        }
    }
    private fun actualizarMensajeSegunEdad(edad: Int?, textoResultado: TextView){

        val mensaje = when {

            edad == null-> "Introduce algun numero"

            edad < 18 -> "Eres menor de edad"


            edad > 18 -> "Eres mayor de edad"

            else -> "Tienes justo 18 años"

        }

        textoResultado.text = mensaje
    }
}