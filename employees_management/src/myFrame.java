package employees_manager;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.ResultSet;
import java.sql.SQLException;

public class myFrame extends JFrame implements ActionListener {
    JButton addButton;
    JButton deleteButton;
    JButton editButton;
    JButton searchButton;
    JButton exportButton;
//    JButton showEmployeeButton;
    DB myDB = new DB();
    DefaultTableModel model;
    JScrollPane scrollPane;
    JTable table;
    JFileChooser fileChooser;
    myFrame(){}
    myFrame(String role){
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Employee Management");
        this.setSize(700, 500);
        this.setLayout(new BorderLayout());
        JPanel buttonPanel = new JPanel();
        addButton = new JButton("Add Employee");
        addButton.addActionListener(this);
        deleteButton = new JButton("Delete Employee");
        deleteButton.addActionListener(this);
        editButton = new JButton("Edit Employee");
        editButton.addActionListener(this);
        searchButton = new JButton("Search Employee");
        searchButton.addActionListener(this);
        exportButton = new JButton("Export to CSV");
        exportButton.addActionListener(this);
//        showEmployeeButton = new JButton("Show Employees");
//        showEmployeeButton.addActionListener(this);
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(editButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(exportButton);
//        buttonPanel.add(showEmployeeButton);
        this.add(buttonPanel, BorderLayout.NORTH);
        model = new DefaultTableModel();
        table = new JTable(model);
        scrollPane = new JScrollPane(table);
        this.add(scrollPane, BorderLayout.CENTER);
        this.setVisible(true);
        ViewEmployee();
        if (role.equals("user")) {
            addButton.setEnabled(false);
            deleteButton.setEnabled(false);
            editButton.setEnabled(false);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==addButton) {
//            String id = JOptionPane.showInputDialog("Enter Employee ID:");
//            if (id.isEmpty()) {
//                JOptionPane.showMessageDialog(this, "Employee ID cannot be empty.");
//                return;
//            }
//            String name = JOptionPane.showInputDialog("Enter Employee Name:");
//            String Hourly_pay = JOptionPane.showInputDialog("Enter Employee Hourly Pay:");
//            String age = JOptionPane.showInputDialog("Enter Employee age:");
//
            new EmployeeFrame(this, myDB, "add");
        }
        else if (e.getSource()==deleteButton){
            String id = JOptionPane.showInputDialog("Enter Employee ID to Delete:");
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Employee ID cannot be empty.");
                return;
            }
            myDB.deleteEmployee(new employee(Integer.parseInt(id), "", 0,0));
            JOptionPane.showMessageDialog(this, "Employee Deleted Successfully!");
            ViewEmployee();
        }
        else if (e.getSource()==editButton) {
//            String id = JOptionPane.showInputDialog("Enter Employee ID to Edit:");
//            String name = JOptionPane.showInputDialog("Enter New Employee Name:");
//            String Hourly_pay = JOptionPane.showInputDialog("Enter New Employee Hourly Pay:");
//            String age = JOptionPane.showInputDialog("Enter New Employee Age:");
//            myDB.editEmployee(new employee(Integer.parseInt(id), name, Integer.parseInt(Hourly_pay), Integer.parseInt(age)));
//            JOptionPane.showMessageDialog(this, "Employee Edited Successfully!");
//            ViewEmployee();
              new EmployeeFrame(this, myDB, "edit");
        }
        else if (e.getSource()==searchButton) {
            String name = JOptionPane.showInputDialog("Enter Employee Name to Search:");
            SearchEmployee(name);
        }
        else if (e.getSource()==exportButton) {
            fileChooser = new JFileChooser();
            int fileChoice= fileChooser.showSaveDialog(this);
            if (fileChoice == JFileChooser.APPROVE_OPTION){
                File file = fileChooser.getSelectedFile();
                try (PrintWriter pw = new PrintWriter(new FileWriter(file+ ".csv"))) {
                    int columnCount= model.getColumnCount();
                    int rowCount = model.getRowCount();
                    for (int i=0;i<columnCount;i++){
                        pw.print(model.getColumnName(i));
                        if (i<columnCount-1) pw.print(",");
                    }
                    pw.println();
                    for (int row=0;row<rowCount;row++){
                        for (int col=0;col<columnCount;col++){
                            pw.print(model.getValueAt(row, col));
                            if (col<columnCount-1) pw.print(",");
                        }
                        pw.println();
                    }
                    JOptionPane.showMessageDialog(this, "Data exported successfully to " + file.getAbsolutePath());
                }
                catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Lỗi khi lưu file: " + ex.getMessage());
                }
            }
            else JOptionPane.showMessageDialog(this, "You have not chosen a file.");
        }
    }
    public void ViewEmployee() {
        model.setRowCount(0);
        ResultSet rs = myDB.setEmployee();
        if (rs == null) {
            JOptionPane.showMessageDialog(this, "No data found.");
            return;
        }
        if (model.getColumnCount() == 0) {
            model.addColumn("Employee ID");
            model.addColumn("Employee Name");
            model.addColumn("Hourly Pay");
            model.addColumn("Age");
        }
        try {
            while (rs.next()) {
                int id = rs.getInt("employee_id");
                String name = rs.getString("employee_name");
                int hourly_pay = rs.getInt("hourly_pay");
                int age = rs.getInt("age");
                model.addRow(new Object[]{id, name, hourly_pay, age});
            }
            rs.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading data: " + ex.getMessage());
        }
    }
    public void SearchEmployee(String name) {
        model.setRowCount(0);
        if (name == null || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a name to search.");
            ViewEmployee();
            return;
        }
        ResultSet rs;
        try {rs = myDB.searchEmployee(name);}
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error searching data: " + ex.getMessage());
            return;
        }
        if (rs == null) {
            JOptionPane.showMessageDialog(this, "No data found.");
            return;
        }
        try {
            while (rs.next()) {
                int id = rs.getInt("employee_id");
                String employee_name = rs.getString("employee_name");
                int hourly_pay = rs.getInt("hourly_pay");
                int age = rs.getInt("age");
                model.addRow(new Object[]{id, employee_name, hourly_pay, age});
            }
            rs.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading data: " + ex.getMessage());
        }
    }
    public boolean checkID(String id) {
        ResultSet rs = myDB.setEmployee();
        try  {
            while (rs.next()) {
                if (rs.getInt("employee_id") == Integer.parseInt(id)) {
                    JOptionPane.showMessageDialog(null, "Employee ID already exists.");
                    return true;
                }
            }
        }
        catch(SQLException ex){
            System.out.println("Error: " + ex.getMessage());
            return false;
        }
        return false;
    }
}
class EmployeeFrame extends JFrame implements ActionListener {
    JTextField idField;
    JTextField nameField;
    JTextField hourlyPayField;
    JTextField ageField;
    JButton addButton;
    JButton editButton;
    JButton cancelButton;
    myFrame myFrame;
    DB myDB;
    public EmployeeFrame(myFrame myFrame, DB myDB, String task) {
        this.myFrame = myFrame;
        this.myDB = myDB;
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setTitle("Login");
        this.setSize(400,400);
        this.setLayout(null);
        JLabel idLabel = new JLabel("Employee ID:");
        JLabel nameLabel = new JLabel("Employee Name:");
        JLabel hourlyPayLabel = new JLabel("Hourly Pay:");
        JLabel ageLabel = new JLabel("Age:");
        idField = new JTextField();
        nameField = new JTextField();
        hourlyPayField = new JTextField();
        ageField = new JTextField();
        idLabel.setBounds(50, 30, 150, 25);
        idField.setBounds(200, 30, 100, 25);
        nameLabel.setBounds(50, 70, 150, 25);
        nameField.setBounds(200, 70, 100, 25);
        hourlyPayLabel.setBounds(50, 110, 150, 25);
        hourlyPayField.setBounds(200, 110, 100, 25);
        ageLabel.setBounds(50, 150, 150, 25);
        ageField.setBounds(200, 150, 100, 25);
        addButton = new JButton("Add");
        addButton.setBounds(50, 200, 80, 25);
        editButton = new JButton("Edit");
        editButton.setBounds(50, 200, 80, 25);
        addButton.addActionListener(this);
        editButton.addActionListener(this);
        cancelButton = new JButton("Cancel");
        cancelButton.setBounds(200, 200, 80, 25);
        cancelButton.addActionListener(e -> dispose());
//        this.add(addButton);
        this.add(cancelButton);
        this.add(idLabel);
        this.add(idField);
        this.add(nameLabel);
        this.add(nameField);
        this.add(hourlyPayLabel);
        this.add(hourlyPayField);
        this.add(ageLabel);
        this.add(ageField);
        this.setVisible(true);
        if(task.equals("edit")){
            this.setTitle("Edit Employee");
            this.add(editButton);
        }
        else {
            this.setTitle("Add Employee");
            this.add(addButton);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String id = idField.getText();
        String name = nameField.getText();
        String hourlyPay = hourlyPayField.getText();
        String age = ageField.getText();

        boolean checkFields = id.isEmpty() || name.isEmpty() || hourlyPay.isEmpty() || age.isEmpty();
        if (e.getSource()==addButton) {
            if (checkFields) {
                JOptionPane.showMessageDialog(this, "All fields must be filled out.");
                return;
            }
            if (myFrame.checkID(id)) return;
            myDB.addEmployee(new employee(Integer.parseInt(id), name, Integer.parseInt(hourlyPay), Integer.parseInt(age)));
            JOptionPane.showMessageDialog(this, "Employee Added Successfully!");
            myFrame.ViewEmployee();
            this.dispose();
        }
        else if (e.getSource()==editButton) {
            if (checkFields) {
                JOptionPane.showMessageDialog(this, "All fields must be filled out.");
                return;
            }
            myDB.editEmployee(new employee(Integer.parseInt(id), name, Integer.parseInt(hourlyPay), Integer.parseInt(age)));
            JOptionPane.showMessageDialog(this, "Employee Edited Successfully!");
            myFrame.ViewEmployee();
            this.dispose();
        }
    }
}