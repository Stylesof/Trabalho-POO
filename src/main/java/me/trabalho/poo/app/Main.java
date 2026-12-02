package me.trabalho.poo.app;

import me.trabalho.poo.app.gerenciar.Gerenciamento;
import me.trabalho.poo.modelo.Arquivo;
import me.trabalho.poo.modelo.Reserva;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Main {

    private static JFrame mainFrame = new JFrame("Pousada - Serra Azul");
    private static JPanel mainPanel;

    public static void main(String[] args) {
        mainFrame.setSize(480, 640);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        mainMenu();

        mainFrame.setLocationRelativeTo(null);
        mainFrame.setVisible(true);

        Arquivo.lerArquivo();

        for (Reserva res : Reserva.Reservas.values()) {
            System.out.println(res.getCodigo());
        }

    }

    private static void mainMenu() {
         mainPanel = new JPanel(new GridLayout(2, 1));

        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(40, 0, 0, 0));

        JLabel title = new JLabel("Pousada Serra Azul");
        title.setFont(new Font("Arial", Font.BOLD, 32));

        titlePanel.add(title);

        JPanel buttons = new JPanel();
        JButton btn_gerenciar = new JButton("Gerenciar");
        btn_gerenciar.setPreferredSize(new Dimension(200, 50));

        btn_gerenciar.addActionListener(Main::gerenciar);

        buttons.add(btn_gerenciar);

        mainPanel.add(titlePanel);
        mainPanel.add(buttons);

        mainFrame.add(mainPanel);
    }

    private static void gerenciar(ActionEvent evt) {
        mainPanel.removeAll();

        mainPanel = new JPanel(new GridLayout(2, 1));

        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(40, 0, 0, 0));

        JLabel title = new JLabel("Gerenciar");
        title.setFont(new Font("Arial", Font.BOLD, 32));

        titlePanel.add(title);

        JPanel buttons = new JPanel();
        buttons.setLayout(new BoxLayout(buttons, BoxLayout.Y_AXIS));

        Dimension size = new Dimension(200, 50);

        JButton btn_addreg = new JButton("Adicionar Reserva");
        btn_addreg.setPreferredSize(size);
        btn_addreg.setMaximumSize(size);
        JButton btn_remreg = new JButton("Remover Reserva");
        btn_remreg.setPreferredSize(size);
        btn_remreg.setMaximumSize(size);
        JButton btn_listreg = new JButton("Listar Reservas");
        btn_listreg.setPreferredSize(size);
        btn_listreg.setMaximumSize(size);

        btn_addreg.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn_remreg.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn_listreg.setAlignmentX(Component.CENTER_ALIGNMENT);

        btn_addreg.addActionListener(e -> Gerenciamento.adicionar_reserva(e, mainFrame, mainPanel));
        btn_remreg.addActionListener(e -> Gerenciamento.remover_reserva(e, mainFrame, mainPanel));
        btn_listreg.addActionListener(e -> Gerenciamento.listar_reservas(e, mainFrame, mainPanel));

        buttons.add(btn_addreg);
        buttons.add(Box.createVerticalStrut(15));
        buttons.add(btn_remreg);
        buttons.add(Box.createVerticalStrut(15));
        buttons.add(btn_listreg);

        mainPanel.add(titlePanel);
        mainPanel.add(buttons);

        mainFrame.setContentPane(mainPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
    }
}
