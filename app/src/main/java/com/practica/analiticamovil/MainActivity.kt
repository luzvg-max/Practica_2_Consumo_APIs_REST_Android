package com.practica.analiticamovil

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.practica.analiticamovil.network.RetrofitClient
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referenciar los componentes de la interfaz
        val tvEstadoModelo =
            findViewById<TextView>(R.id.tvEstadoModelo)

        val btnSincronizar =
            findViewById<Button>(R.id.btnSincronizar)

        val progressBar =
            findViewById<ProgressBar>(R.id.progressBar)

        val tvResultadosApi =
            findViewById<TextView>(R.id.tvResultadosApi)

        // Evento del botón Sincronizar Datos
        btnSincronizar.setOnClickListener {

            // Mostrar estado de carga
            progressBar.visibility = View.VISIBLE
            btnSincronizar.isEnabled = false

            tvEstadoModelo.text = "Estado: Consultando API REST..."
            tvResultadosApi.text = "Obteniendo información meteorológica..."

            // Ejecutar solicitud mediante una corrutina
            lifecycleScope.launch {

                try {

                    val respuesta =
                        RetrofitClient.apiService.obtenerTelemetriaClima()

                    if (respuesta.isSuccessful && respuesta.body() != null) {

                        val datos = respuesta.body()!!.climaActual

                        tvEstadoModelo.text =
                            "Estado: Datos sincronizados (HTTP ${respuesta.code()})"

                        tvResultadosApi.text = """
                            Temperatura actual: ${datos.temperatura} °C

                            Velocidad del viento: ${datos.velocidadViento} km/h

                            Última medición: ${datos.horaMedicion}
                        """.trimIndent()

                        Toast.makeText(
                            this@MainActivity,
                            "Datos descargados correctamente",
                            Toast.LENGTH_SHORT
                        ).show()

                    } else {

                        tvEstadoModelo.text =
                            "Error del servidor: Código ${respuesta.code()}"

                        tvResultadosApi.text =
                            "No fue posible obtener los datos meteorológicos."

                    }

                } catch (e: Exception) {

                    Log.e("API_CLIMA", "Error al consultar la API", e)

                    tvEstadoModelo.text = "Estado: Error de conexión"

                    tvResultadosApi.text =
                        "No se pudo conectar con la API: ${e.localizedMessage}"

                    Toast.makeText(
                        this@MainActivity,
                        "Error al conectar con el servidor",
                        Toast.LENGTH_LONG
                    ).show()

                } finally {

                    // Restaurar los controles de la interfaz
                    progressBar.visibility = View.GONE
                    btnSincronizar.isEnabled = true

                }
            }
        }
    }

    override fun onStart() {
        super.onStart()

        Log.d(
            "CICLO_VIDA",
            "La aplicación entró en primer plano (onStart)"
        )
    }

    override fun onPause() {
        super.onPause()

        Log.d(
            "CICLO_VIDA",
            "La aplicación pasó a segundo plano (onPause)"
        )
    }
}
