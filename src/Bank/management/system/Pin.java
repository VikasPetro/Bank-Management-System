package Bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Pin extends JFrame implements ActionListener {
    JButton b1,b2;
    JPasswordField p1,p2;
    String pin;
    Pin(String pin){
     this.pin = pin;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1450,730, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0,0,1550,830);
        add(l3);

        JLabel label1 = new JLabel("Change Your Pin :");
        label1.setForeground(Color.white);
        label1.setFont(new Font("System",Font.BOLD,16));
        label1.setBounds(520,200,400,35);
        l3.add(label1);

        JLabel label2 = new JLabel("New Pin :");
        label2.setForeground(Color.white);
        label2.setFont(new Font("System",Font.BOLD,16));
        label2.setBounds(700,240,150,35);
        l3.add(label2);
        p1 = new JPasswordField();
        p1.setBackground(new Color(65,125,128));
        p1.setForeground(Color.WHITE);
        p1.setBounds(470,240,200,35);
        p1.setFont(new Font("Rale way",Font.BOLD,22));
        l3.add(p1);

        JLabel label3 = new JLabel("Re-Enter New Pin :");
        label3.setForeground(Color.white);
        label3.setFont(new Font("System",Font.BOLD,16));
        label3.setBounds(690,290,400,35);
        l3.add(label3);
        p2 = new JPasswordField();
        p2.setBackground(new Color(65,125,128));
        p2.setForeground(Color.WHITE);
        p2.setBounds(470,290,200,35);
        p2.setFont(new Font("Rale way",Font.BOLD,22));
        l3.add(p2);

        b1 = new JButton("Change");
        b1.setBounds(690,370,150,30);
        b1.setBackground(new Color(65,125,128));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        l3.add(b1);

        b2 = new JButton("BACK");
        b2.setBounds(690,410,150,30);
        b2.setBackground(new Color(65,125,128));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        l3.add(b2);


        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try{
            String pin1 = p1.getText();
            String pin2 = p2.getText();
            if(!pin1.equals(pin2)){
                JOptionPane.showMessageDialog(null,"Entered Pin Does Not Match");
                return;
            }
            if(e.getSource()==b1){
             if(p1.getText().isEmpty()){
                 JOptionPane.showMessageDialog(null,"Enter New Pin");
                 return;
             }
                if(p2.getText().isEmpty()){
                    JOptionPane.showMessageDialog(null,"Re-Enter New Pin");
                    return;
                }
                Con c = new Con();
                String q1 = "Update bank set Pin = '"+pin1+"' where pin ='"+pin+"'";
                String q2 = "Update login set Pin = '"+pin1+"' where pin ='"+pin+"'";
                String q3 = "Update signupthree set Pin = '"+pin1+"' where pin ='"+pin+"'";
                c.statement.executeUpdate(q1);
                c.statement.executeUpdate(q2);
                c.statement.executeUpdate(q3);
                JOptionPane.showMessageDialog(null,"PIN Changed Successfully");
                setVisible(false);
                new main_Class(pin);
            } else if (e.getSource()==b2) {
                new main_Class(pin);
                setVisible(false);
            }

        } catch (Exception E) {

        }
    }

    public static void main(String[] args) {
        new Pin("");

    }
}
