package com.example.promedio;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {


    EditText cajaPorcentajeTareas, cajaPorcentajeExamen, cajaPorcentajeProyecto;
    EditText cajaFirmasTotales, cajaFirmasObtenidas;
    EditText cajaCalifExamen, cajaCalifProyecto;
    TextView textoResultado;
    Button botonCalcular;


    Evaluacion evaluador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        evaluador = new Evaluacion();


        cajaPorcentajeTareas = findViewById(R.id.cajaPorcentajeTareas);
        cajaPorcentajeExamen = findViewById(R.id.cajaPorcentajeExamen);
        cajaPorcentajeProyecto = findViewById(R.id.cajaPorcentajeProyecto);

        cajaFirmasTotales = findViewById(R.id.cajaFirmasTotales);
        cajaFirmasObtenidas = findViewById(R.id.cajaFirmasObtenidas);
        cajaCalifExamen = findViewById(R.id.cajaCalifExamen);
        cajaCalifProyecto = findViewById(R.id.cajaCalifProyecto);

        textoResultado = findViewById(R.id.textoResultado);
        botonCalcular = findViewById(R.id.botonCalcular);


        botonCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String strPTareas = cajaPorcentajeTareas.getText().toString();
                String strPExamen = cajaPorcentajeExamen.getText().toString();
                String strPProyecto = cajaPorcentajeProyecto.getText().toString();


                if (!strPTareas.isEmpty() && !strPExamen.isEmpty() && !strPProyecto.isEmpty()) {
                    double pTareas = Double.parseDouble(strPTareas);
                    double pExamen = Double.parseDouble(strPExamen);
                    double pProyecto = Double.parseDouble(strPProyecto);
                    evaluador.cambiarPorcentajes(pTareas, pExamen, pProyecto);
                }


                int firmasTot = cajaFirmasTotales.getText().toString().isEmpty() ? 0 : Integer.parseInt(cajaFirmasTotales.getText().toString());
                int firmasObt = cajaFirmasObtenidas.getText().toString().isEmpty() ? 0 : Integer.parseInt(cajaFirmasObtenidas.getText().toString());
                double califEx = cajaCalifExamen.getText().toString().isEmpty() ? 0 : Double.parseDouble(cajaCalifExamen.getText().toString());
                double califProy = cajaCalifProyecto.getText().toString().isEmpty() ? 0 : Double.parseDouble(cajaCalifProyecto.getText().toString());


                double pTareasFinal = evaluador.calcularPuntosTareas(firmasObt, firmasTot);
                double pExamenFinal = evaluador.calcularPuntosExamen(califEx);
                double pProyectoFinal = evaluador.calcularPuntosProyecto(califProy);

                double promedioFinal = pTareasFinal + pExamenFinal + pProyectoFinal;

                // 4. Mostrar el resultado en la pantalla
                String mensaje = "Tareas: " + String.format("%.2f", pTareasFinal) + "\n" +
                        "Examen: " + String.format("%.2f", pExamenFinal) + "\n" +
                        "Proyecto: " + String.format("%.2f", pProyectoFinal) + "\n\n" +
                        "PROMEDIO FINAL: " + String.format("%.2f", promedioFinal);

                textoResultado.setText(mensaje);
            }
        });
    }


    class Evaluacion {
        double porcentajeTareas = 3.0;
        double porcentajeExamen = 5.0;
        double porcentajeProyecto = 2.0;

        public void cambiarPorcentajes(double nuevoTareas, double nuevoExamen, double nuevoProyecto) {
            this.porcentajeTareas = nuevoTareas / 10.0;
            this.porcentajeExamen = nuevoExamen / 10.0;
            this.porcentajeProyecto = nuevoProyecto / 10.0;
        }

        public double calcularPuntosTareas(int firmasObtenidas, int firmasTotales) {
            if (firmasTotales == 0) return 0;
            return (firmasObtenidas * porcentajeTareas) / firmasTotales;
        }

        public double calcularPuntosExamen(double calificacionObtenida) {
            return (calificacionObtenida * porcentajeExamen) / 10.0;
        }

        public double calcularPuntosProyecto(double calificacionObtenida) {
            return (calificacionObtenida * porcentajeProyecto) / 10.0;
        }
    }
}