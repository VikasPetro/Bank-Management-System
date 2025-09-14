package Bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class BalanceInquiry extends JFrame implements ActionListener {
    JLabel label2;
    JButton b1;
    String pin;
    BalanceInquiry(String pin){
        this.pin=pin ;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1450,730, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0,0,1550,830);
        add(l3);

        JLabel label1 = new JLabel("Your current Balance is Rs");
        label1.setForeground(Color.white);
        label1.setFont(new Font("System",Font.BOLD,16));
        label1.setBounds(430,180,600,35);
        l3.add(label1);

        label2 = new JLabel("");
        label2.setForeground(Color.white);
        label2.setFont(new Font("System",Font.BOLD,16));
        label2.setBounds(430,220,400,35);
        l3.add(label2);

        b1 = new JButton("Back");
        b1.setBounds(700,406,150,30);
        b1.setBackground(new Color(65,125,128));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        l3.add(b1);
        int balance =0;
        try {
            Con c = new Con();
            ResultSet resultset = c.statement.executeQuery("select *from bank where pin ='"+pin+"'");
            while(resultset.next()){
                if(resultset.getString("type").equals("Deposit") ){
                    balance += Integer.parseInt(resultset.getString("amount"));

                }else {
                    balance -= Integer.parseInt(resultset.getString("amount"));
                }
            }

        }catch (Exception e){
            e.printStackTrace();
        }
        label2.setText(""+balance);
        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      setVisible(false);
      new main_Class(pin);
    }

    public static void main(String[] args) {
        new BalanceInquiry("");
    }
}
