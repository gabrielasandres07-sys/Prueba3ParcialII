/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba3parcial2;

import java.util.Random;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;

/**
 *
 * @author USER
 */

public class Descarga implements Runnable {

    private String nombre;
    private JProgressBar barra;
    private int velocidad;
    private Ventana ventana;

    public Descarga(String nombre, JProgressBar barra, Ventana ventana) {
        this.nombre = nombre;
        this.barra = barra;
        this.ventana = ventana;

        Random rand = new Random();
        this.velocidad = 20 + rand.nextInt(100); 
    }

    @Override
    public void run() {
        long inicio = System.currentTimeMillis();
        ventana.escribir(nombre + ": inicia descarga");

        for (int i = 1; i <= 100; i++) {

            if (ventana.isCancelado()) {
                ventana.escribir(nombre + ": cancelado al " + (i - 1) + "%");
                return;
            }

            try {
                Thread.sleep(velocidad);
            } catch (InterruptedException e) {
                ventana.escribir(nombre + ": cancelado al " + (i - 1) + "%");
                return;
            }

            int progreso = i;
            SwingUtilities.invokeLater(() -> barra.setValue(progreso));

            if (i % 10 == 0 && i < 100) {
                ventana.escribir(nombre + ": descarga al " + i + "%");
            }
        }

        if (!ventana.isCancelado()) {
            long fin = System.currentTimeMillis();
            double segundos = (fin - inicio) / 1000.0;
            ventana.escribir(nombre + ": descarga completada en " + segundos + " segundos");
            ventana.descargaTerminada();
        }
    }
}