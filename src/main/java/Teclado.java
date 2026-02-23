/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.awt.event.*;
import java.awt.*;
   import javax.swing.*;

/**
 *
 * @author Solecito
 */
    //YOSS
public class Teclado extends JFrame implements ActionListener {

    JTextField pantalla;

    String[] fila1 = {"1","2","3","4","5","6","7","8","9","0"};
    String[] fila2 = {"Q","W","E","R","T","Y","U","I","O","P"};
    String[] fila3 = {"A","S","D","F","G","H","J","K","L"};
    String[] fila4 = {"Z","X","C","V","B","N","M"};

    public Teclado() {
        setTitle("Teclado QWERTY");
        setSize(600, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Pantalla (no editable)
        pantalla = new JTextField();
        pantalla.setEditable(false);
        pantalla.setFont(new Font("Arial", Font.BOLD, 20));
        add(pantalla, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 1));

        panel.add(crearFila(fila1));
        panel.add(crearFila(fila2));
        panel.add(crearFila(fila3));
        panel.add(crearFila(fila4));

        add(panel, BorderLayout.CENTER);
    }

    private JPanel crearFila(String[] teclas) {
        JPanel fila = new JPanel();
        fila.setLayout(new FlowLayout());

        for (String tecla : teclas) {
            JButton boton = new JButton(tecla);
            boton.setFont(new Font("Arial", Font.BOLD, 16));
            boton.setPreferredSize(new Dimension(50, 40));
            boton.addActionListener(this);
            fila.add(boton);
            boton.setBackground(new Color(255,182,193));
        }

        return fila;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton boton = (JButton) e.getSource();
        pantalla.setText(pantalla.getText() + boton.getText());
    }

    public static void main(String[] args) {
        new Teclado().setVisible(true);
    }
} 
    