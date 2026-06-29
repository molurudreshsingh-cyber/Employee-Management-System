package ui;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import Dao.EmployeeDao;

public class DeleteEmployeeFrame extends JFrame {

    JLabel heading;
    JLabel idLabel;

    JTextField idField;

    JButton deleteBtn;
    JButton backBtn;

    public DeleteEmployeeFrame() {

        setTitle("Delete Employee");
        setSize(450, 300);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Heading
        heading = new JLabel("Delete Employee");
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBounds(120, 20, 250, 30);

        // Label
        idLabel = new JLabel("Employee ID");
        idLabel.setBounds(50, 90, 100, 25);

        // TextField
        idField = new JTextField();
        idField.setBounds(170, 90, 180, 25);

        // Buttons
        deleteBtn = new JButton("Delete");
        backBtn = new JButton("Back");

        deleteBtn.setBounds(80, 170, 100, 35);
        backBtn.setBounds(220, 170, 100, 35);

        // Add Components
        add(heading);
        add(idLabel);
        add(idField);
        add(deleteBtn);
        add(backBtn);

        // Delete Button
        deleteBtn.addActionListener(e -> {

            try {

                int id = Integer.parseInt(idField.getText());

                EmployeeDao dao = new EmployeeDao();

                boolean status = dao.deleteEmployee(id);

                if(status) {

                    JOptionPane.showMessageDialog(this,
                            "Employee Deleted Successfully");

                    idField.setText("");

                }
                else {

                    JOptionPane.showMessageDialog(this,
                            "Employee Not Found");

                }

            } catch(Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Enter Valid Employee ID");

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