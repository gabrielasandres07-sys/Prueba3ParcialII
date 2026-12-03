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
public class Ventana extends JFrame {

    private JProgressBar barra1, barra2, barra3;
    private JButton btnIniciar, btnCancelar;
    private JTextArea bitacora;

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

        pack();
        setLocationRelativeTo(null);
    }
}
