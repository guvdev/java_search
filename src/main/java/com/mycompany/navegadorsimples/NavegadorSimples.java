/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.navegadorsimples;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;

public class NavegadorSimples extends JFrame {

    private JTextField enderecoTxt;
    private JEditorPane editorPagina;

    public NavegadorSimples() {
        super("Navegador Simples");

        enderecoTxt = new JTextField("https://google.com", 30);

        JButton btnAbrir = new JButton("Abrir");
        JButton btnFechar = new JButton("Fechar");

        JPanel painelSuperior = new JPanel();
        painelSuperior.setLayout(new FlowLayout());
        painelSuperior.add(enderecoTxt);
        painelSuperior.add(btnAbrir);
        painelSuperior.add(btnFechar);

        editorPagina = new JEditorPane();
        editorPagina.setEditable(false); 
        JScrollPane scroll = new JScrollPane(editorPagina);

        btnAbrir.addActionListener((ActionEvent e) -> {
            try {
                editorPagina.setPage(new URL(enderecoTxt.getText()));
            } catch (MalformedURLException ex) {
                JOptionPane.showMessageDialog(this, "URL inválida!", "Erro", JOptionPane.ERROR_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao carregar a página!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnFechar.addActionListener(e -> System.exit(0));

        this.setLayout(new BorderLayout());
        this.add(painelSuperior, BorderLayout.NORTH);
        this.add(scroll, BorderLayout.CENTER);

        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(NavegadorSimples::new);
    }
}
