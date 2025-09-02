import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FinanceManager extends JFrame {

    private JTextField descricaoField;
    private JTextField valorField;
    private JComboBox<String> tipoBox;
    private JLabel saldoLabel;
    private JTable tabela;
    private DefaultTableModel tableModel;

    private double saldo = 0.0;

    public FinanceManager() {
        setTitle("Gerenciador de Finanças Pessoais");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // centraliza a janela
        setLayout(new BorderLayout());

        // Painel superior para inputs
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new FlowLayout());

        descricaoField = new JTextField(10);
        valorField = new JTextField(7);
        tipoBox = new JComboBox<>(new String[]{"Entrada", "Saída"});
        JButton lancarButton = new JButton("Lançar");

        inputPanel.add(new JLabel("Descrição:"));
        inputPanel.add(descricaoField);
        inputPanel.add(new JLabel("Valor:"));
        inputPanel.add(valorField);
        inputPanel.add(new JLabel("Tipo:"));
        inputPanel.add(tipoBox);
        inputPanel.add(lancarButton);

        // Painel inferior para saldo
        JPanel saldoPanel = new JPanel();
        saldoLabel = new JLabel("Saldo: R$ 0.00");
        saldoLabel.setFont(new Font("Arial", Font.BOLD, 16));
        saldoPanel.add(saldoLabel);

        // Tabela de lançamentos
        tableModel = new DefaultTableModel(new Object[]{"Descrição", "Valor", "Tipo"}, 0);
        tabela = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tabela);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(saldoPanel, BorderLayout.SOUTH);

        // Ação do botão lançar
        lancarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String descricao = descricaoField.getText();
                String valorText = valorField.getText();

                if (descricao.isEmpty() || valorText.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Preencha todos os campos!");
                    return;
                }

                try {
                    double valor = Double.parseDouble(valorText);
                    String tipo = (String) tipoBox.getSelectedItem();

                    // Atualiza saldo
                    if ("Entrada".equals(tipo)) {
                        saldo += valor;
                    } else {
                        saldo -= valor;
                    }

                    // Atualiza tabela
                    tableModel.addRow(new Object[]{descricao, String.format("R$ %.2f", valor), tipo});
                    saldoLabel.setText("Saldo: R$ " + String.format("%.2f", saldo));

                    // Limpa campos
                    descricaoField.setText("");
                    valorField.setText("");

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Digite um valor numérico válido!");
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FinanceManager().setVisible(true);
        });
    }
}
