/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba3parcial2;


/**
 *
 * @author USER
 */

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
public class Ventana extends JFrame {

    private JProgressBar barra1, barra2, barra3;
    private JButton btnIniciar, btnCancelar;
    private JTextArea bitacora;

    private Thread hilo1, hilo2, hilo3;

    private volatile boolean cancelado = false;
    private int completadas = 0;

    public Ventana() {
        super("Descarga Multiple");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        barra1 = new JProgressBar(0, 100);
        barra2 = new JProgressBar(0, 100);
        barra3 = new JProgressBar(0, 100);
        barra1.setStringPainted(true);
        barra2.setStringPainted(true);
        barra3.setStringPainted(true);

        JPanel panelBarras = new JPanel(new GridLayout(3, 2, 5, 5));
        panelBarras.add(new JLabel("Archivo 1"));
        panelBarras.add(barra1);
        panelBarras.add(new JLabel("Archivo 2"));
        panelBarras.add(barra2);
        panelBarras.add(new JLabel("Archivo 3"));
        panelBarras.add(barra3);
        btnIniciar = new JButton("Iniciar descargas");
        btnCancelar = new JButton("Cancelar");
        btnCancelar.setEnabled(false);

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnIniciar);
        panelBotones.add(btnCancelar);

        bitacora = new JTextArea(12, 35);
        bitacora.setEditable(false);

        add(panelBarras, BorderLayout.NORTH);
        add(new JScrollPane(bitacora), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        btnIniciar.addActionListener(e -> iniciarDescargas());
        btnCancelar.addActionListener(e -> cancelarDescargas());

        pack();
        setLocationRelativeTo(null);
    }

    private void iniciarDescargas() {
        cancelado = false;
        reiniciarContador();

        bitacora.setText("");
        barra1.setValue(0);
        barra2.setValue(0);
        barra3.setValue(0);

        btnIniciar.setEnabled(false);
        btnCancelar.setEnabled(true);

        hilo1 = new Thread(new Descarga("Archivo 1", barra1, this));
        hilo2 = new Thread(new Descarga("Archivo 2", barra2, this));
        hilo3 = new Thread(new Descarga("Archivo 3", barra3, this));

        hilo1.start();
        hilo2.start();
        hilo3.start();
    }

    private void cancelarDescargas() {
        cancelado = true;

        hilo1.interrupt();
        hilo2.interrupt();
        hilo3.interrupt();

        escribir("Descargas canceladas");
        btnIniciar.setEnabled(true);
        btnCancelar.setEnabled(false);
    }

    private synchronized void reiniciarContador() {
        completadas = 0;
    }

    public boolean isCancelado() {
        return cancelado;
    }

    public synchronized void descargaTerminada() {
        completadas++;

        if (completadas == 3) {
            escribir("Todas las descargas han finalizado");

            SwingUtilities.invokeLater(() -> {
                btnIniciar.setEnabled(true);
                btnCancelar.setEnabled(false);
            });
        }
    }

    public void escribir(String mensaje) {
        SwingUtilities.invokeLater(() -> {
            bitacora.append(mensaje + "\n");
            bitacora.setCaretPosition(bitacora.getDocument().getLength());
        });
    }
}