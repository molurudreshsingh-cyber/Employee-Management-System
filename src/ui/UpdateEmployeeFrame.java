package ui;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import Dao.EmployeeDao;
import model.Employee;

public class UpdateEmployeeFrame extends JFrame {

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
    JButton updateBtn;
    JButton backBtn;

    public UpdateEmployeeFrame() {

        setTitle("Update Employee");
        setSize(500, 550);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Heading
        heading = new JLabel("Update Employee");
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBounds(130, 20, 250, 30);

        // Labels
        idLabel = new JLabel("Employee ID");
        nameLabel = new JLabel("Name");
        genderLabel = new JLabel("Gender");
        ageLabel = new JLabel("Age");
        departmentLabel = new JLabel("Department");
        salaryLabel = new JLabel("Salary");

        idLabel.setBounds(50, 80, 100, 25);
        nameLabel.setBounds(50, 140, 100, 25);
        genderLabel.setBounds(50, 180, 100, 25);
        ageLabel.setBounds(50, 220, 100, 25);
        departmentLabel.setBounds(50, 260, 100, 25);
        salaryLabel.setBounds(50, 300, 100, 25);

        // TextFields
        idField = new JTextField();
        nameField = new JTextField();
        genderField = new JTextField();
        ageField = new JTextField();
        departmentField = new JTextField();
        salaryField = new JTextField();

        idField.setBounds(170, 80, 140, 25);
        nameField.setBounds(170, 140, 220, 25);
        genderField.setBounds(170, 180, 220, 25);
        ageField.setBounds(170, 220, 220, 25);
        departmentField.setBounds(170, 260, 220, 25);
        salaryField.setBounds(170, 300, 220, 25);

        // Buttons
        searchBtn = new JButton("Search");
        updateBtn = new JButton("Update");
        backBtn = new JButton("Back");

        searchBtn.setBounds(320, 80, 90, 25);
        updateBtn.setBounds(90, 390, 120, 35);
        backBtn.setBounds(260, 390, 120, 35);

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
        add(updateBtn);
        add(backBtn);

        // SEARCH BUTTON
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

                }

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Invalid Employee ID");

            }

        });

        // UPDATE BUTTON
        updateBtn.addActionListener(e -> {

            try {

                Employee emp = new Employee();

                emp.setId(Integer.parseInt(idField.getText()));
                emp.setName(nameField.getText());
                emp.setGender(genderField.getText());
                emp.setAge(Integer.parseInt(ageField.getText()));
                emp.setDepartment(departmentField.getText());
                emp.setSalary(Double.parseDouble(salaryField.getText()));

                EmployeeDao dao = new EmployeeDao();

                boolean status = dao.updateEmployee(emp);

                if (status) {

                    JOptionPane.showMessageDialog(this,
                            "Employee Updated Successfully");

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Update Failed");

                }

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Please enter valid details.");

            }

        });

        // BACK BUTTON
        backBtn.addActionListener(e -> {

            new HomeFrame();

            dispose();

        });

        setVisible(true);
    }
}