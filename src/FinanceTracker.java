import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class FinanceTracker extends JFrame {

    private JTextField descField, amountField;
    private JComboBox<String> typeCombo;
    private JTable table;
    private DefaultTableModel tableModel;
    private JLabel balanceLabel;
    private double balance = 0;

    public FinanceTracker() {
        setTitle("Finance Tracker");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ── Input Form (Top) ──────────────────────────────────────────────
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Transaction"));

        inputPanel.add(new JLabel("Description:"));
        descField = new JTextField();
        inputPanel.add(descField);

        inputPanel.add(new JLabel("Amount:"));
        amountField = new JTextField();
        inputPanel.add(amountField);

        inputPanel.add(new JLabel("Type:"));
        typeCombo = new JComboBox<>(new String[]{"Income", "Expense"});
        inputPanel.add(typeCombo);

        JButton addBtn   = new JButton("Add Transaction");
        JButton clearBtn = new JButton("Clear All");
        inputPanel.add(addBtn);
        inputPanel.add(clearBtn);

        // ── Transaction Table (Middle) ────────────────────────────────────
        String[] columns = {"Description", "Amount", "Type"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setEnabled(false);                    // read-only table
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Transactions"));

        // ── Balance Display (Bottom) ──────────────────────────────────────
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        balanceLabel = new JLabel("Balance: 0.00");
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 16));
        bottomPanel.add(balanceLabel);

        // ── Add panels to frame ───────────────────────────────────────────
        add(inputPanel,  BorderLayout.NORTH);
        add(scrollPane,  BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // ── Event Handling ────────────────────────────────────────────────
        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addTransaction();
            }
        });

        clearBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearAll();
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addTransaction() {
        String desc       = descField.getText().trim();
        String amountText = amountField.getText().trim();
        String type       = (String) typeCombo.getSelectedItem();

        // Validation
        if (desc.isEmpty() || amountText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double amount = Double.parseDouble(amountText);

            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Amount must be greater than zero!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Add row to table
            tableModel.addRow(new Object[]{desc, String.format("%.2f", amount), type});

            // Update balance
            if (type.equals("Income")) {
                balance += amount;
            } else {
                balance -= amount;
            }

            // Update balance label color: green if positive, red if negative
            balanceLabel.setText("Balance: " + String.format("%.2f", balance));
            balanceLabel.setForeground(balance >= 0 ? new Color(0, 128, 0) : Color.RED);

            // Clear input fields
            descField.setText("");
            amountField.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid number for amount!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearAll() {
        int choice = JOptionPane.showConfirmDialog(this, "Clear all transactions?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            tableModel.setRowCount(0);
            balance = 0;
            balanceLabel.setText("Balance: 0.00");
            balanceLabel.setForeground(Color.BLACK);
        }
    }

    public static void main(String[] args) {
        new FinanceTracker();
    }
}
