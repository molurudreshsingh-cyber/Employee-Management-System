package ui;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import Dao.EmployeeDao;
import model.Employee;

public class FetchEmployeeFrame extends JFrame {

    JLabel heading;

    JLabel idLabel;
    JLabel nameLabel;
    JLabel genderLabel;
    JLabel ageLabel;
    JLabel departmentLabel;
    JLabel salaryLabel;

    JTextField idField;
    JTextField nameField;
    JTextField genderField;
    JTextField ageField;
    JTextField departmentField;
    JTextField salaryField;

    JButton searchBtn;
    JButton backBtn;

    public FetchEmployeeFrame() {

        setTitle("Fetch Employee");
        setSize(500, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Heading
        heading = new JLabel("Fetch Employee");
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBounds(140, 20, 250, 30);

        // Labels
        idLabel = new JLabel("Employee ID");
        nameLabel = new JLabel("Name");
        genderLabel = new JLabel("Gender");
        ageLabel = new JLabel("Age");
        departmentLabel = new JLabel("Department");
        salaryLabel = new JLabel("Salary");

        idLabel.setBounds(50, 80, 100, 25);
        nameLabel.setBounds(50, 130, 100, 25);
        genderLabel.setBounds(50, 170, 100, 25);
        ageLabel.setBounds(50, 210, 100, 25);
        departmentLabel.setBounds(50, 250, 100, 25);
        salaryLabel.setBounds(50, 290, 100, 25);

        // TextFields
        idField = new JTextField();
        nameField = new JTextField();
        genderField = new JTextField();
        ageField = new JTextField();
        departmentField = new JTextField();
        salaryField = new JTextField();

        idField.setBounds(170, 80, 220, 25);
        nameField.setBounds(170, 130, 220, 25);
        genderField.setBounds(170, 170, 220, 25);
        ageField.setBounds(170, 210, 220, 25);
        departmentField.setBounds(170, 250, 220, 25);
        salaryField.setBounds(170, 290, 220, 25);

        // User should not edit fetched data
        nameField.setEditable(false);
        genderField.setEditable(false);
        ageField.setEditable(false);
        departmentField.setEditable(false);
        salaryField.setEditable(false);

        // Buttons
        searchBtn = new JButton("Search");
        backBtn = new JButton("Back");

        searchBtn.setBounds(100, 360, 120, 35);
        backBtn.setBounds(250, 360, 120, 35);

        // Add Components
        add(heading);

        add(idLabel);
        add(nameLabel);
        add(genderLabel);
        add(ageLabel);
        add(departmentLabel);
        add(salaryLabel);

        add(idField);
        add(nameField);
        add(genderField);
        add(ageField);
        add(departmentField);
        add(salaryField);

        add(searchBtn);
        add(backBtn);

        // Search Button
        searchBtn.addActionListener(e -> {

            try {

                int id = Integer.parseInt(idField.getText());

                EmployeeDao dao = new EmployeeDao();

                Employee emp = dao.fetchEmployee(id);

                if (emp != null) {

                    nameField.setText(emp.getName());
                    genderField.setText(emp.getGender());
                    ageField.setText(String.valueOf(emp.getAge()));
                    departmentField.setText(emp.getDepartment());
                    salaryField.setText(String.valueOf(emp.getSalary()));

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Employee Not Found");

                    nameField.setText("");
                    genderField.setText("");
                    ageField.setText("");
                    departmentField.setText("");
                    salaryField.setText("");
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                        "Enter a valid Employee ID.");

            }

        });

        // Back Button
        backBtn.addActionListener(e -> {

            new HomeFrame();

            dispose();

        });

        setVisible(true);
    }
}