package me.trabalho.poo.app.gui;

import me.trabalho.poo.modelo.Arquivo;
import me.trabalho.poo.modelo.Hospede;
import me.trabalho.poo.modelo.Reserva;
import me.trabalho.poo.modelo.acomodacao.Chale;
import me.trabalho.poo.modelo.acomodacao.QuartoStandard;
import me.trabalho.poo.modelo.acomodacao.Suite;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Objects;

public class GUIControladora {

    private static JFrame mainFrame = new JFrame("Pousada - Serra Azul");
    private static JPanel mainPanel;

    public static void init() {
        mainFrame.setSize(480, 640);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GUIControladora.mainMenu();

        mainFrame.setLocationRelativeTo(null);
        mainFrame.setVisible(true);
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

        btn_gerenciar.addActionListener(GUIControladora::gerenciar);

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
        JButton btn_voltar = new JButton("Voltar");
        btn_voltar.setPreferredSize(size);
        btn_voltar.setMaximumSize(size);

        btn_addreg.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn_remreg.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn_listreg.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn_voltar.setAlignmentX(Component.CENTER_ALIGNMENT);

        btn_addreg.addActionListener(GUIControladora::adicionar_reserva);
        btn_remreg.addActionListener(GUIControladora::remover_reserva);
        btn_listreg.addActionListener(GUIControladora::listar_reservas);
        btn_voltar.addActionListener(e -> {
            mainPanel.removeAll();
            mainMenu();
            mainFrame.setContentPane(mainPanel);
            mainFrame.revalidate();
            mainFrame.repaint();
        });

        buttons.add(btn_addreg);
        buttons.add(Box.createVerticalStrut(15));
        buttons.add(btn_remreg);
        buttons.add(Box.createVerticalStrut(15));
        buttons.add(btn_listreg);
        buttons.add(Box.createVerticalStrut(15));
        buttons.add(btn_voltar);

        mainPanel.add(titlePanel);
        mainPanel.add(buttons);

        mainFrame.setContentPane(mainPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
    }


    private static void adicionar_reserva(ActionEvent evt) {
        mainPanel.removeAll();
        System.out.println("Adicionar reserva!");

        JPanel painelI = new JPanel(new FlowLayout(FlowLayout.CENTER));
        painelI.setBorder(new EmptyBorder(10, 0, 10, 0));

        JPanel painelForm = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.gridx = 0;

        Dimension size = new Dimension(230, 50);

        JLabel lnome = new JLabel("Digite o nome do reservista:");
        gbc.gridy = 0;
        painelForm.add(lnome, gbc);


        JTextField inome = new JTextField();
        inome.setPreferredSize(size);
        inome.setMaximumSize(size);
        gbc.gridy = 1;
        painelForm.add(inome, gbc);

        JLabel lacomo = new JLabel("Selecione a acomodacao:");
        gbc.gridy = 2;
        painelForm.add(lacomo, gbc);

        String[] opcoes = {"Selecione...", "Chale", "QuartoStandard", "Suite"};
        JComboBox<String> comboBox = new JComboBox<>(opcoes);
        gbc.gridy = 3;
        painelForm.add(comboBox, gbc);


        size = new Dimension(200, 50);

        JPanel buttons = new JPanel();
        buttons.setLayout(new BoxLayout(buttons, BoxLayout.Y_AXIS));

        JButton btn_confirmar = new JButton("Confirmar");
        btn_confirmar.setPreferredSize(size);
        btn_confirmar.setMaximumSize(size);

        JButton btn_voltar = new JButton("Voltar");
        btn_voltar.setPreferredSize(size);
        btn_voltar.setMaximumSize(size);

        btn_confirmar.addActionListener(e -> {
            String nome = inome.getText().trim();

            if (nome.isEmpty()) {
                JOptionPane.showMessageDialog(mainFrame, "Por favor, digite um nome.", "Aviso", JOptionPane.WARNING_MESSAGE);
            } else {
                int codigo = Reserva.Reservas.size();
                for (int i = 0; i < Reserva.Reservas.size(); i++) {
                    if (!Reserva.Reservas.containsKey(i)) {
                        codigo = i;
                    }
                }

                Reserva res = switch (Objects.requireNonNull(comboBox.getSelectedItem()).toString()) {
                    case "Chale" -> new Reserva(codigo, new Hospede(nome), new Chale(codigo));
                    case "QuartoStandard" -> new Reserva(codigo, new Hospede(nome), new QuartoStandard(codigo));
                    case "Suite" -> new Reserva(codigo, new Hospede(nome), new Suite(codigo));
                    default -> null;
                };

                if (res == null) {
                    JOptionPane.showMessageDialog(mainFrame, "Selecione um tipo de acomodacao!", "Erro", JOptionPane.ERROR_MESSAGE);
                } else {
                    Arquivo.salvarReservas();
                    JOptionPane.showMessageDialog(mainFrame, "Reserva criada! Codigo da Reserva: " + codigo);
                }

            }
        });
        btn_voltar.addActionListener(GUIControladora::gerenciar);

        buttons.add(btn_confirmar);
        buttons.add(Box.createVerticalStrut(15));
        buttons.add(btn_voltar);

        painelI.add(buttons);

        mainFrame.add(painelForm);
        mainFrame.add(painelI);

        mainFrame.setContentPane(mainPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

    private static void remover_reserva(ActionEvent evt) {
        mainPanel.removeAll();
        System.out.println("Remover reserva!");

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 0;

        JLabel label = new JLabel("Digite o codigo da reserva:");
        gbc.gridy = 1;
        panel.add(label, gbc);

        Dimension size = new Dimension(100, 25);

        JTextField entrada = new JTextField();
        entrada.setPreferredSize(size);
        entrada.setMaximumSize(size);
        gbc.gridy = 0;
        panel.add(entrada, gbc);

        JPanel painelI = new JPanel(new FlowLayout(FlowLayout.CENTER));
        painelI.setBorder(new EmptyBorder(10, 0, 10, 0));

        size = new Dimension(200, 50);

        JPanel buttons = new JPanel();
        buttons.setLayout(new BoxLayout(buttons, BoxLayout.Y_AXIS));

        JButton btn_remover = new JButton("Remover");
        btn_remover.setPreferredSize(size);
        btn_remover.setMaximumSize(size);
        JButton btn_voltar = new JButton("Voltar");
        btn_voltar.setPreferredSize(size);
        btn_voltar.setMaximumSize(size);

        buttons.add(btn_remover);
        buttons.add(Box.createVerticalStrut(15));
        buttons.add(btn_voltar);

        btn_remover.addActionListener(e -> {
            String valor = entrada.getText().trim();

            if (valor.isEmpty()) {
                JOptionPane.showMessageDialog(mainFrame, "Por favor, um codigo valido!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (Reserva.Reservas.containsKey(Integer.parseInt(entrada.getText().trim()))) {
                Reserva.Reservas.remove(Integer.parseInt(entrada.getText().trim()));
                JOptionPane.showMessageDialog(mainFrame, "Reserva removida", "Aviso", JOptionPane.INFORMATION_MESSAGE);
                Arquivo.salvarReservas();
            } else {
                JOptionPane.showMessageDialog(mainFrame, "Codigo invalido!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        btn_voltar.addActionListener(GUIControladora::gerenciar);

        painelI.add(buttons);

        mainFrame.add(panel, BorderLayout.CENTER);
        mainFrame.add(painelI);

        mainFrame.setContentPane(mainPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

    private static void listar_reservas(ActionEvent evt) {
        mainPanel.removeAll();
        System.out.println("Listando reservas");

        DefaultTableModel modelo = new DefaultTableModel(
                new String[]{"Codigo", "Nome", "Status", "Valor Total", "Acomodacao", "Capacidade", "CheckIn", "CheckOut"},
                0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Reserva res : Reserva.Reservas.values()) {
            modelo.addRow(res.getDadosFormatados());
        }

        JTable tabela = new JTable(modelo);
        tabela.setFont(new Font("Arial", Font.PLAIN, 16));
        tabela.setRowHeight(30);
        tabela.getTableHeader().setReorderingAllowed(false);
        tabela.getTableHeader().setResizingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(tabela);

        JPanel painelI = new JPanel(new FlowLayout(FlowLayout.CENTER));
        painelI.setBorder(new EmptyBorder(10, 0, 10, 0));

        Dimension size = new Dimension(200, 50);

        JButton btn_voltar = new JButton("Voltar");
        btn_voltar.setPreferredSize(size);
        btn_voltar.setMaximumSize(size);

        btn_voltar.addActionListener(GUIControladora::gerenciar);

        painelI.add(btn_voltar);

        mainFrame.add(scrollPane);
        mainFrame.add(painelI);

        mainFrame.setContentPane(mainPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

}
