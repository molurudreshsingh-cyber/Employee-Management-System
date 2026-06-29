package ui;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class HomeFrame extends JFrame {

    JButton addBtn;
    JButton fetchBtn;
    JButton fetchAllBtn;
    JButton updateBtn;
    JButton deleteBtn;
    JButton exitBtn;

    JLabel title;

    public HomeFrame() {

        // Window Properties
        setTitle("Employee Management System");
        setSize(500, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Heading
        title = new JLabel("Employee Management System");
        title.setBounds(70, 20, 350, 40);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        // Buttons
        addBtn = new JButton("Add Employee");
        fetchBtn = new JButton("Fetch Employee");
        fetchAllBtn = new JButton("Fetch All Employees");
        updateBtn = new JButton("Update Employee");
        deleteBtn = new JButton("Delete Employee");
        exitBtn = new JButton("Exit");

        // Button Positions
        addBtn.setBounds(150, 90, 180, 35);
        fetchBtn.setBounds(150, 140, 180, 35);
        fetchAllBtn.setBounds(150, 190, 180, 35);
        updateBtn.setBounds(150, 240, 180, 35);
        deleteBtn.setBounds(150, 290, 180, 35);
        exitBtn.setBounds(150, 340, 180, 35);

        // Add Components
        add(title);
        add(addBtn);
        add(fetchBtn);
        add(fetchAllBtn);
        add(updateBtn);
        add(deleteBtn);
        add(exitBtn);

        // Exit Button
        exitBtn.addActionListener(e -> {
            dispose();
        });

        // Add Employee Button
        addBtn.addActionListener(e -> {

            AddEmployeeframe addFrame = new AddEmployeeframe();

            addFrame.setVisible(true);

            dispose();

        });
        // fetch button
        fetchBtn.addActionListener(e -> {

            new FetchEmployeeFrame();

            dispose();

        });
        // fetch all employee
        fetchAllBtn.addActionListener(e ->{
        	new FetchAllEmployeeFrame();
        	dispose();
        });
        
        // update employee
        
        updateBtn.addActionListener(e -> {

            new UpdateEmployeeFrame();

            dispose();

        });
        
        deleteBtn.addActionListener(e -> {

            new DeleteEmployeeFrame();

            dispose();

        });
        
        setVisible(true);
    }
    
    
}