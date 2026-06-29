package ui;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import Dao.EmployeeDao;
import model.Employee;

public class AddEmployeeframe extends JFrame {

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

    JButton saveBtn;
    JButton backBtn;

    public AddEmployeeframe() {

        // Window Properties
        setTitle("Add Employee");
        setSize(500, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Heading
        heading = new JLabel("Add Employee");
        heading.setBounds(150, 20, 250, 30);
        heading.setFont(new Font("Arial", Font.BOLD, 22));

        // Labels
        idLabel = new JLabel("Employee ID");
        nameLabel = new JLabel("Name");
        genderLabel = new JLabel("Gender");
        ageLabel = new JLabel("Age");
        departmentLabel = new JLabel("Department");
        salaryLabel = new JLabel("Salary");

        // Label Positions
        idLabel.setBounds(50, 80, 100, 25);
        nameLabel.setBounds(50, 120, 100, 25);
        genderLabel.setBounds(50, 160, 100, 25);
        ageLabel.setBounds(50, 200, 100, 25);
        departmentLabel.setBounds(50, 240, 100, 25);
        salaryLabel.setBounds(50, 280, 100, 25);

        // TextFields
        idField = new JTextField();
        nameField = new JTextField();
        genderField = new JTextField();
        ageField = new JTextField();
        departmentField = new JTextField();
        salaryField = new JTextField();

        // TextField Positions
        idField.setBounds(170, 80, 220, 25);
        nameField.setBounds(170, 120, 220, 25);
        genderField.setBounds(170, 160, 220, 25);
        ageField.setBounds(170, 200, 220, 25);
        departmentField.setBounds(170, 240, 220, 25);
        salaryField.setBounds(170, 280, 220, 25);

        // Buttons
        saveBtn = new JButton("Save");
        backBtn = new JButton("Back");

        saveBtn.setBounds(110, 360, 100, 35);
        backBtn.setBounds(260, 360, 100, 35);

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

        add(saveBtn);
        add(backBtn);

        
        // SAVE BUTTON
        
        saveBtn.addActionListener(e -> {

            try {

                Employee emp = new Employee();

                emp.setId(Integer.parseInt(idField.getText()));
                emp.setName(nameField.getText());
                emp.setGender(genderField.getText());
                emp.setAge(Integer.parseInt(ageField.getText()));
                emp.setDepartment(departmentField.getText());
                emp.setSalary(Double.parseDouble(salaryField.getText()));

                EmployeeDao dao = new EmployeeDao();

                boolean status = dao.addEmployee(emp);

                if (status) {

                    JOptionPane.showMessageDialog(this,
                            "Employee Added Successfully!");

                    idField.setText("");
                    nameField.setText("");
                    genderField.setText("");
                    ageField.setText("");
                    departmentField.setText("");
                    salaryField.setText("");

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Failed to Add Employee!");

                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                        "Please enter valid numeric values.");

            } catch (Exception ex) {

                ex.printStackTrace();

                JOptionPane.showMessageDialog(this,
                        "Something went wrong.");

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