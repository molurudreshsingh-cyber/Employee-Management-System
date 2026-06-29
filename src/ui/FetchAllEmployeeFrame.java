package ui;

import java.awt.BorderLayout;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import Dao.EmployeeDao;
import model.Employee;

public class FetchAllEmployeeFrame extends JFrame {

    JTable table;

    DefaultTableModel model;

    JButton refreshBtn;
    JButton backBtn;

    public FetchAllEmployeeFrame() {

        setTitle("All Employees");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Column Names
        String[] columns = {
                "ID",
                "Name",
                "Gender",
                "Age",
                "Department",
                "Salary"
        };

        // Table Model
        model = new DefaultTableModel(columns, 0);

        // JTable
        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        // Buttons
        refreshBtn = new JButton("Refresh");
        backBtn = new JButton("Back");

        JPanel panel = new JPanel();

        panel.add(refreshBtn);
        panel.add(backBtn);

        add(panel, BorderLayout.SOUTH);

        // Load Data First Time
        loadEmployees();

        // Refresh Button
        refreshBtn.addActionListener(e -> {

            loadEmployees();

        });

        // Back Button
        backBtn.addActionListener(e -> {

            new HomeFrame();

            dispose();

        });

        setVisible(true);
    }

    private void loadEmployees() {

        // Remove old rows
        model.setRowCount(0);

        EmployeeDao dao = new EmployeeDao();

        List<Employee> employees = dao.fetchAllEmployees();

        for (Employee emp : employees) {

            Object[] row = {

                    emp.getId(),
                    emp.getName(),
                    emp.getGender(),
                    emp.getAge(),
                    emp.getDepartment(),
                    emp.getSalary()

            };

            model.addRow(row);
        }
    }

}