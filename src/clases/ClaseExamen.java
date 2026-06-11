/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package clases;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.WindowConstants;

/**
 *
 * @author profesor
 */
public class ClaseExamen extends JFrame implements ActionListener {

    JTextField num = new JTextField(10);
    JTextField nombre = new JTextField(25);
    JTextField loc = new JTextField(25);
    JLabel mensaje = new JLabel(" ----------------------------- ");
    JLabel titulo = new JLabel("GESTIÓN DE DEPARTAMENTOS.");
    JLabel lnum = new JLabel("NUMERO DEPARTAMENTO:");
    JLabel lnom = new JLabel("NOMBRE:");
    JLabel lloc = new JLabel("LOCALIDAD:");
    JButton balta = new JButton("Insertar Departamento");
    JButton consu = new JButton("Consultar Departamento.");
    JButton fin = new JButton("CERRAR");
    Color c;

    public ClaseExamen() {
        JPanel p0 = new JPanel();
        c = Color.MAGENTA;
        p0.add(titulo);
        p0.setBackground(c);
        JPanel p1 = new JPanel();
        p1.setLayout(new FlowLayout());
        p1.add(lnum);
        p1.add(num);
        p1.add(balta);
        p1.add(consu);
        JPanel p2 = new JPanel();
        p2.setLayout(new FlowLayout());
        p2.add(lnom);
        p2.add(nombre);
        JPanel p3 = new JPanel();
        p3.setLayout(new FlowLayout());
        p3.add(lloc);
        p3.add(loc);

        JPanel p4 = new JPanel();
        p4.setLayout(new FlowLayout());
        p4.add(mensaje);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        add(p0);
        add(p1);
        add(p2);
        add(p3);
        add(p4);
        pack();

        balta.addActionListener(this);
        fin.addActionListener(this);
        consu.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int dep;
        if (e.getSource() == balta) {
            try {
                dep = Integer.parseInt(num.getText());
                if (dep > 0) {
                    if (consultar(dep)) {
                        mensaje.setText("DEPARTAMENTO EXISTE.");
                    } else {
                        mensaje.setText("NUEVO DEPARTAMENTO.");
                        grabar(dep, nombre.getText(), loc.getText());
                        mensaje.setText("NUEVO DEPARTAMENTO GRABADO.");
                    }
                } else {
                    mensaje.setText("DEPARTAMENTO DEBE SER MAYOR QUE 0");
                }
            } catch (java.lang.NumberFormatException ex) {
                mensaje.setText("DEPARTAMENTO ERRÓNEO.");
            } catch (IOException ex2) {
                mensaje.setText("EROR EN EL FICHERO. Fichero no existe. (ALTA)");
            }
        }
        if (e.getSource() == consu) {
            try {
                dep = Integer.parseInt(num.getText());
                if (dep > 0) {
                    if (consultar(dep)) {
                        mensaje.setText("DEPARTAMENTO EXISTE.");
                        visualiza(dep);
                    } else {
                        mensaje.setText("DEPARTAMENTO NO EXISTE.");
                        nombre.setText(" ");
                        loc.setText(" ");
                    }
                } else {
                    mensaje.setText("DEPARTAMENTO DEBE SER MAYOR QUE 0");
                }

            } catch (java.lang.NumberFormatException ex) //controlar el error del Integer.parseInt
            {
                mensaje.setText("DEPARTAMENTO ERRÓNEO.");
            } catch (IOException ex2) {
                mensaje.setText(" ERROR EN EL FICHERO. Fichero no existe. (ALTA)");
            }
        }
        if (e.getSource() == fin) {
            System.exit(0);
        }
    }

    boolean consultar(int dep) throws IOException {
        long pos;
        int depa;
        boolean resultado;
        File fichero = new File("AleatorioDep.dat");
        RandomAccessFile file = new RandomAccessFile(fichero, "rw");
        try {

            if (file.length() == 0) {
                resultado = false;
            } else {
                pos = 64 * (dep - 1);
                file.seek(pos);
                depa = file.readInt();
                file.close();
                resultado = depa > 0;
            }
        } catch (IOException ex2) {
            System.out.println(" ERROR al leer..");
            resultado = false;
        }
        return resultado;
    }

    void visualiza(int dep) {
        String nom, loca;
        long pos;
        int depa;
        File fichero = new File("AleatorioDep.dat");
        try {
            try (
                    RandomAccessFile file = new RandomAccessFile(fichero, "r")) {
                pos = 64 * (dep - 1);
                file.seek(pos);
                depa = file.readInt();
                char nom1[] = new char[15], aux, loc1[] = new char[15];
                for (int i = 0; i < 15; i++) {
                    aux = file.readChar();
                    nom1[i] = aux;
                }
                for (int i = 0; i < 15; i++) {
                    aux = file.readChar();
                    loc1[i] = aux;
                }
                nom = new String(nom1);
                loca = new String(loc1);
                nombre.setText(nom);
                loc.setText(loca);
            }
        } catch (IOException e1) {
            System.out.println("ERROR AL LEER AleatorioDep.dat");
        }
    }

    void grabar(int dep, String nom, String loc) {
        long pos;
        StringBuffer buffer;
        File fichero = new File("AleatorioDep.dat");
        try {
            try (RandomAccessFile file = new RandomAccessFile(fichero, "rw")) {
                pos = 64 * (dep - 1);
                file.seek(pos);
                file.writeInt(dep);
                buffer = new StringBuffer(nom);
                buffer.setLength(15);
                file.writeChars(buffer.toString());
                buffer = new StringBuffer(loc);
                buffer.setLength(15);
                file.writeChars(buffer.toString());
            }
            System.out.println(" GRABADO el " + dep);
        } catch (IOException e1) {
            System.out.println("ERROR AL grabar AleatorioDep.dat");

        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("GESTIÓN DE DEPARTAMENTOS");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ClaseExamen().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
