package hotelmanagementsystem.gui;

import hotelmanagementsystem.entity.Customer;
import hotelmanagementsystem.fileio.CustomerFileIO;
import java.awt.*;
import java.io.IOException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CustomerGUI extends JFrame {

    private JTextField nidNumField;
    private JTextField customerNameField;
    private JTextField ageField;
    private JTextField roomNumField;
    private JTextField searchField;

    private JTable table;
    private DefaultTableModel tableModel;

    public CustomerGUI() {

        setTitle("Hotel Management System");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 8, 8));

        inputPanel.setBorder(BorderFactory.createTitledBorder("Customer Details"));

        inputPanel.add(new JLabel("NID (exactly 8 digits):"));
 
        nidNumField = new JTextField();
 
        inputPanel.add(nidNumField);


        inputPanel.add(new JLabel("Customer Name:"));

        customerNameField = new JTextField();

        inputPanel.add(customerNameField);

        inputPanel.add(new JLabel("Age:"));

        ageField = new JTextField();

        inputPanel.add(ageField);

        inputPanel.add(new JLabel("Room Number:"));

        roomNumField = new JTextField();

        inputPanel.add(roomNumField);

        JPanel searchPanel = new JPanel(new BorderLayout(5, 5));

        searchPanel.setBorder(
                BorderFactory.createTitledBorder("Search (by NID or Name)")
        );

        searchField = new JTextField();

        JButton searchBtn = new JButton("Search");

        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchBtn, BorderLayout.EAST);

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 10)
        );

        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        JButton viewAllBtn = new JButton("View All");
        JButton clearBtn = new JButton("Clear");

        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(viewAllBtn);
        buttonPanel.add(clearBtn);

        JPanel topPanel = new JPanel(new BorderLayout(5, 5));

        topPanel.add(inputPanel, BorderLayout.CENTER);
        topPanel.add(searchPanel, BorderLayout.NORTH);

        JPanel northPanel = new JPanel(new BorderLayout());

        northPanel.add(topPanel, BorderLayout.CENTER);
        northPanel.add(buttonPanel, BorderLayout.SOUTH);

        String[] columns = {
                "NID Number",
                "Customer Name",
                "Age",
                "Room Number"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {

                return false;
            }
        };

        table = new JTable(tableModel);

        table.setRowHeight(22);

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBorder(
                BorderFactory.createTitledBorder("Customer Records")
        );

        add(northPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        addBtn.addActionListener(e -> addCustomer());

        updateBtn.addActionListener(e -> updateCustomer());

        deleteBtn.addActionListener(e -> deleteCustomer());

        searchBtn.addActionListener(e -> searchCustomer());

        viewAllBtn.addActionListener(e -> {

            searchField.setText("");
            viewAll();
        });

        clearBtn.addActionListener(e -> clearFields());

        table.getSelectionModel().addListSelectionListener(e -> {

            int row = table.getSelectedRow();

            if (row >= 0) {

                nidNumField.setText(
                        String.valueOf(tableModel.getValueAt(row, 0))
                );

                customerNameField.setText(
                        String.valueOf(tableModel.getValueAt(row, 1))
                );

                ageField.setText(
                        String.valueOf(tableModel.getValueAt(row, 2))
                );

                roomNumField.setText(
                        String.valueOf(tableModel.getValueAt(row, 3))
                );
            }
        });

        try {

            CustomerFileIO.createFileIfNotExists();
        }

        catch (IOException ex) {

            showError("Error creating file: " + ex.getMessage());
        }

        viewAll();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private boolean isValidNid(String nidNum) {

        if (nidNum.isEmpty()) {

            showError("NID Number is required!");
            return false;
        }

        if (!nidNum.matches("\\d{8}")) {

            showError("NID Number must contain only numbers!");
            return false;
        }

        return true;
    }

    private boolean isValidAllFields(
            String nidNum,
            String customerName,
            String age,
            String roomNum
    ) {

        if (
                customerName.isEmpty() ||
                age.isEmpty() ||
                roomNum.isEmpty()
        ) {

            showError("All fields are required!");
            return false;
        }

        if (!isValidNid(nidNum)) {

            return false;
        }

        if (
                customerName.contains(",") ||
                age.contains(",") ||
                roomNum.contains(",")
        ) {

            showError("Commas are not allowed!");
            return false;
        }

        try {

            Integer.parseInt(age);
        }

        catch (NumberFormatException ex) {

            showError("Age must be a number!");
            return false;
        }

        return true;
    }

    private void addCustomer() {

        String nidNum =
                nidNumField.getText().trim();

        String customerName =
                customerNameField.getText().trim();

        String age =
                ageField.getText().trim();

        String roomNum =
                roomNumField.getText().trim();

        if (!isValidAllFields(
                nidNum,
                customerName,
                age,
                roomNum
        )) {

            return;
        }

        if (CustomerFileIO.nidExists(nidNum)) {

            showError("Duplicate NID Number!");
            return;
        }

        try {

            CustomerFileIO.addCustomer(
                    new Customer(
                            nidNum,
                            customerName,
                            age,
                            roomNum
                    )
            );

            showInfo("Customer added successfully!");

            clearFields();

            viewAll();
        }

        catch (IOException ex) {

            showError("Error: " + ex.getMessage());
        }
    }

    private void updateCustomer() {

        String nidNum =
                nidNumField.getText().trim();

        String customerName =
                customerNameField.getText().trim();

        String age =
                ageField.getText().trim();

        String roomNum =
                roomNumField.getText().trim();

        if (!isValidAllFields(
                nidNum,
                customerName,
                age,
                roomNum
        )) {

            return;
        }

        try {

            boolean updated =
                    CustomerFileIO.updateCustomer(
                            new Customer(
                                    nidNum,
                                    customerName,
                                    age,
                                    roomNum
                            )
                    );

            if (updated) {

                showInfo("Customer updated successfully!");

                clearFields();

                viewAll();
            }

            else {

                showError("Customer NID not found!");
            }
        }

        catch (IOException ex) {

            showError("Error: " + ex.getMessage());
        }
    }

    private void deleteCustomer() {

        String nidNum =
                nidNumField.getText().trim();

        if (!isValidNid(nidNum)) {

            return;
        }

        int confirm =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete customer NID: "
                                + nidNum + "?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

        if (confirm != JOptionPane.YES_OPTION) {

            return;
        }

        try {

            boolean deleted =
                    CustomerFileIO.deleteCustomer(nidNum);

            if (deleted) {

                showInfo("Customer deleted successfully!");

                clearFields();

                viewAll();
            }

            else {

                showError("Customer NID not found!");
            }
        }

        catch (IOException ex) {

            showError("Error: " + ex.getMessage());
        }
    }

    private void searchCustomer() {

        String keyword =
                searchField.getText().trim();

        if (keyword.isEmpty()) {

            showError("Enter NID or Name to search!");
            return;
        }

        Object[][] results =
                CustomerFileIO.searchCustomers(keyword);

        tableModel.setRowCount(0);

        for (int i = 0; i < results.length; i++) {

            tableModel.addRow(results[i]);
        }

        if (results.length == 0) {

            showInfo("No matching customer found.");
        }
    }

    private void viewAll() {

        Object[][] rows =
                CustomerFileIO.getAllCustomers();

        tableModel.setRowCount(0);

        for (int i = 0; i < rows.length; i++) {

            if (rows[i][0] != null) {

                tableModel.addRow(rows[i]);
            }
        }
    }

    private void clearFields() {

        nidNumField.setText("");
        customerNameField.setText("");
        ageField.setText("");
        roomNumField.setText("");
        searchField.setText("");

        table.clearSelection();
    }

    private void showInfo(String msg) {

        JOptionPane.showMessageDialog(
                this,
                msg,
                "Info",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void showError(String msg) {

        JOptionPane.showMessageDialog(
                this,
                msg,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}