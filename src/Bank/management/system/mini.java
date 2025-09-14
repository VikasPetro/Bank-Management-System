package Bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class mini extends JFrame implements ActionListener {
    String pin;
    JButton button;

    mini(String pin){
        this.pin = pin;

        getContentPane().setBackground(new Color(255,204,204));
        setSize(400,600);
        setLocation(20,20);
        setLayout(null);

        JLabel label1 = new JLabel(); // Mini statement
        label1.setBounds(20,140,340,200); // Increased height and width
        add(label1);

        JLabel label2 = new JLabel("VIKAS SHARMA");
        label2.setFont(new Font("System",Font.BOLD,15));
        label2.setBounds(150,20,200,20);
        add(label2);

        JLabel label3 = new JLabel(); // Card number
        label3.setBounds(20,80,300,20);
        add(label3);

        JLabel label4 = new JLabel(); // Balance
        label4.setBounds(20,400,300,20);
        add(label4);

        // Fetch card number
        try {
            Con c = new Con();
            ResultSet resultSet = c.statement.executeQuery("select * from login where pin = '"+pin+"'");
            while(resultSet.next()) {
                String cardNumber = resultSet.getString("card_number");
                label3.setText("CARD Number: " + cardNumber.substring(0, 4) + "XXXXXXXX" + cardNumber.substring(12));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Fetch transactions and calculate balance
        try {
            Con c = new Con();
            ResultSet resultSet = c.statement.executeQuery("select * from bank where pin = '"+pin+"'");
            int balance = 0;
            StringBuilder statementText = new StringBuilder("<html>");

            while(resultSet.next()) {
                statementText.append(resultSet.getString("date")).append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;")
                        .append(resultSet.getString("type")).append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;")
                        .append(resultSet.getString("amount")).append("<br><br>");

                if(resultSet.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(resultSet.getString("amount"));
                } else {
                    balance -= Integer.parseInt(resultSet.getString("amount"));
                }
            }

            statementText.append("</html>");
            label1.setText(statementText.toString());
            label4.setText("Your Total balance is Rs. " + balance);
        } catch (Exception e) {
            e.printStackTrace();
        }

        button = new JButton("Exit");
        button.setBounds(20,500,100,25);
        button.addActionListener(this);
        add(button);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
    }

    public static void main(String[] args) {
        new mini("1234"); // Use a real pin here
    }
}
