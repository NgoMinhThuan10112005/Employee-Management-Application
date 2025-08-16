package employees_manager;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class loginFrame extends JFrame implements ActionListener {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private String role;

    public loginFrame(){
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Login");
        this.setSize(300,200);
        this.setLayout(null);
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(50, 30, 80, 25);
        usernameField = new JTextField();
        usernameField.setBounds(150, 30, 100, 25);
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 70, 80, 25);
        passwordField = new JPasswordField();
        passwordField.setBounds(150, 70, 100, 25);
        loginButton = new JButton("Login");
        loginButton.setBounds(100, 110, 80, 25);
        loginButton.addActionListener(this);
        this.add(usernameLabel);
        this.add(usernameField);
        this.add(passwordLabel);
        this.add(passwordField);
        this.add(loginButton);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==loginButton){
            Connection conn = (new DBConnection().getconn());
            String getAdminSQL = "SELECT * FROM admin WHERE username = ? AND employee_password = ?";
            try (PreparedStatement ps = conn.prepareStatement(getAdminSQL)) {
                ps.setString(1, usernameField.getText());
                ps.setString(2, new String(passwordField.getPassword()));
                ResultSet rs = ps.executeQuery();
                if (rs.next()){
                    role = rs.getString("employee_role");
                    if (role.equals("admin")) {
                        JOptionPane.showMessageDialog(this, "Login successful as Admin");
                        this.dispose();
                        new myFrame(role);
                    } else if (role.equals("user")) {
                        JOptionPane.showMessageDialog(this, "Login successful as User");
                        this.dispose();
                        new myFrame(role);
                    }
                }
                else {
                    JOptionPane.showMessageDialog(this, "Login failed. please check your username and password.");
                }
            }
            catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }
}
