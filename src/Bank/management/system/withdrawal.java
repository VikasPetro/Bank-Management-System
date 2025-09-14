package Bank.management.system;

import com.mysql.cj.protocol.Resultset;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;
import java.sql.ResultSet;

public class withdrawal extends JFrame implements ActionListener {
    String pin;
    TextField textfield;
    JButton b1,b2;
    withdrawal(String pin){
        this.pin = pin;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1450,730, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0,0,1550,830);
        add(l3);

        JLabel label1 = new JLabel("Maximum withdrawal is RS.10,000");
        label1.setForeground(Color.white);
        label1.setFont(new Font("System",Font.BOLD,16));
        label1.setBounds(400,180,600,35);
        l3.add(label1);

        JLabel label2 = new JLabel("Please Enter your Amount");
        label2.setForeground(Color.white);
        label2.setFont(new Font("System",Font.BOLD,16));
        label2.setBounds(400,220,400,35);
        l3.add(label2);

        textfield = new TextField();
        textfield.setBackground(new Color(65,125,128));
        textfield.setForeground(Color.WHITE);
        textfield.setBounds(400,270,320,25);
        textfield.setFont(new Font("Rale way",Font.BOLD,22));
        l3.add(textfield);

        b1 = new JButton("Withdrawal");
        b1.setBounds(640,320,150,30);
        b1.setBackground(new Color(65,125,128));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        l3.add(b1);

        b2 = new JButton("BACK");
        b2.setBounds(640,360,150,30);
        b2.setBackground(new Color(65,125,128));
        b2.setForeground(Color.WHITE);
       b2.addActionListener(this);
        l3.add(b2);


        l3.setBounds(0,0,1450,730);
        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1) {


            try {
                String amount = textfield.getText();
                Date date = new Date();
                if (textfield.getText().isEmpty()) {

                    JOptionPane.showMessageDialog(null, "please enter the amount you want to withdraw");
                } else {
                    Con c = new Con();
                    ResultSet resultset = c.statement.executeQuery("select *from bank where pin = '" + pin + "'");
                    int balance = 0;
                    while (resultset.next()) {
                        if (resultset.getString("type").equals("Deposit")) {
                            balance += Integer.parseInt(resultset.getString("amount"));

                        } else {
                            balance -= Integer.parseInt(resultset.getString("amount"));
                        }
                    }
                    if (balance < Integer.parseInt(amount)) {
                        JOptionPane.showMessageDialog(null, "insufficient balance");
                        return;
                    }
                    c.statement.executeUpdate("insert into bank values('" + pin + "','" + date + "','Withdrawal','" + amount + "')");
                    JOptionPane.showMessageDialog(null, "Rs." + amount + ",Debited successfully");
                    setVisible(false);
                    new main_Class(pin);
                }

            } catch (Exception E) {

            }
        } else if (e.getSource()==b2) {
            setVisible(false);
            new main_Class(pin);
            
        }
    }

    public static void main(String[] args) {
new withdrawal("");
    }
}
