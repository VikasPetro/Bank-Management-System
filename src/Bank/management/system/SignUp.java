package Bank.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class SignUp extends JFrame implements ActionListener {
    JTextField texName,textFname,texEmail,textMs,textADD,textCITY,textPIN,textSTATE;
    JButton next;
    JRadioButton r1,r2,m1,m2,m3;
    JDateChooser dateChooser;
    Random ran = new Random();
    long first4 = (ran.nextLong()%9000L)+ 1000L;
    String first = " " + Math.abs(first4);


    SignUp(){
    super("APPLICATION FORM");
        ImageIcon i1 =  new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(25,10,100,100);
        add(image);

        JLabel label1 = new JLabel("APPLICATION FORM NO: " + first);
        label1.setBounds(160,20,600,40);
        label1.setFont(new Font("Raleway",Font.BOLD,38));
        add(label1);

        JLabel label2 = new JLabel("PAGE 1");
        label2.setFont(new Font("Raleway",Font.BOLD,22));
        label2.setBounds(330,70,600,30);
        add(label2);

        JLabel label3 = new JLabel("personal details");
        label3.setFont((new Font("Raleway",Font.BOLD,22)));
        label3.setBounds(290,90,600,30);
        add(label3);

        JLabel labelName = new JLabel("Name : ");
        labelName.setFont((new Font("Raleway",Font.BOLD,22)));
        labelName.setBounds(110,150,100,30);
        add(labelName);

        texName = new JTextField();
        texName.setFont(new Font("Rwaleway",Font.BOLD,14));
        texName.setBounds(300,150,400,30);
        add(texName);

        JLabel labelFname = new JLabel(" Father's Name : ");
        labelFname.setFont((new Font("Raleway",Font.BOLD,22)));
        labelFname.setBounds(100,200,200,30);
        add(labelFname);

        textFname = new JTextField();
        textFname.setFont(new Font("Rwaleway",Font.BOLD,14));
        textFname.setBounds(300,200,400,30);
        add(textFname);

        JLabel DOB = new JLabel(" Date of Birth : ");
        DOB.setFont((new Font("Raleway",Font.BOLD,22)));
        DOB.setBounds(100,240,200,30);
        add(DOB);

        dateChooser = new JDateChooser();
        dateChooser.setForeground(new Color(105,105,105));
        dateChooser.setBounds(300,240,400,30);
        add(dateChooser);

        JLabel labelG = new JLabel("Gender");
        labelG.setFont((new Font("Raleway",Font.BOLD,22)));
        labelG.setBounds(105,290,200,30);
        add(labelG);

        r1 = new JRadioButton("MALE");
        r1.setFont(new Font("Raleway",Font.BOLD,14));
        r1.setBackground(new Color(222,255,228));
        r1.setBounds(300,290,80,30);
        add(r1);

        r2 = new JRadioButton("FEMALE");
        r2.setFont(new Font("Raleway",Font.BOLD,14));
        r2.setBackground(new Color(222,255,228));
        r2.setBounds(450,290,90,30);
        add(r2);

        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(r1);
        buttonGroup.add(r2);

        JLabel labelEmail = new JLabel("Email address :");
        labelEmail.setFont(new Font("Raleway",Font.BOLD,20));
        labelEmail.setBounds(100,340,200,30);
        add(labelEmail);

        texEmail = new JTextField();
        texEmail.setFont(new Font("Rwaleway",Font.BOLD,14));
        texEmail.setBounds(300,340,400,30);
        add(texEmail);


        JLabel labelMs = new JLabel("Marital Status :");
        labelMs.setFont(new Font("Raleway",Font.BOLD,20));
        labelMs.setBounds(100,400,200,30);
        add(labelMs);


        m1 = new JRadioButton("married");
        m1.setBounds(300,400,100,30);
        m1.setFont(new Font("Raleway",Font.BOLD,14));
        add(m1);
        m2 = new JRadioButton("Unmarried");
        m2.setBounds(430,400,100,30);
        m2.setFont(new Font("Raleway",Font.BOLD,14));
        add(m2);
        m3 = new JRadioButton("Other");
        m3.setBounds(590,400,100,30);
        m3.setFont(new Font("Raleway",Font.BOLD,14));
        add(m3);
        ButtonGroup buttonGroup1 = new ButtonGroup();
        buttonGroup1.add(m1);
        buttonGroup1.add(m2);
        buttonGroup1.add(m3);


        JLabel labelADD = new JLabel("Address :");
        labelADD.setFont(new Font("Raleway",Font.BOLD,20));
        labelADD.setBounds(100,450,200,30);
        add(labelADD);

        textADD = new JTextField();
        textADD.setFont(new Font("Rwaleway",Font.BOLD,14));
        textADD.setBounds(300,450,400,30);
        add(textADD);

        JLabel labelCITY = new JLabel("CITY :");
        labelCITY.setFont(new Font("Raleway",Font.BOLD,20));
        labelCITY.setBounds(100,490,200,30);
        add(labelCITY);

        textCITY = new JTextField();
        textCITY.setFont(new Font("Rwaleway",Font.BOLD,14));
        textCITY.setBounds(300,490,400,30);
        add(textCITY);


        JLabel labelPIN = new JLabel("PIN :");
        labelPIN.setFont(new Font("Raleway",Font.BOLD,20));
        labelPIN.setBounds(100,550,200,30);
        add(labelPIN);

        textPIN = new JTextField();
        textPIN.setFont(new Font("Rwaleway",Font.BOLD,14));
        textPIN.setBounds(300,550,400,30);
        add(textPIN);

        JLabel labelSTATE = new JLabel("STATE :");
        labelSTATE.setFont(new Font("Raleway",Font.BOLD,20));
        labelSTATE.setBounds(100,600,200,30);
        add(labelSTATE);

        textSTATE = new JTextField();
        textSTATE.setFont(new Font("Rwaleway",Font.BOLD,14));
        textSTATE.setBounds(300,600,400,30);
        add(textSTATE);

        next = new JButton("next->");
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBackground(Color.black);
        next.setForeground(Color.WHITE);
        next.setBounds(520,640,80,30);
        next.addActionListener(this);
        add(next);

    getContentPane().setBackground(new Color(222,225,228));
    setLayout(null);
    setSize(850,800);
    setLocation(360,40);
    setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent E) {
      String formno = first;
      String name = texName.getText();
      String Fname = textFname.getText();
      String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
      String gender = null;
      if(r1.isSelected()){
          gender = "MALE";
      } else if (r2.isSelected()) {
          gender = "FEMALE";

      }
      String email = texEmail.getText();
      String marital = null;
      if(m1.isSelected()){
          marital = "Married";
      } else if (m2.isSelected()) {
          marital = "Unmarried";
      }else if (m3.isSelected()){
          marital= "other";
      }
      String address = textADD.getText();
      String city = textCITY.getText();
      String pincode = textPIN.getText();
      String state = textSTATE.getText();

      try{
          if(texName.getText().equals("")){
              JOptionPane.showMessageDialog(null,"fill the all fields");
          }
          else{
              Con con1 = new Con();
              String q = "insert into signup values('"+formno+"','"+name+"','"+Fname+"','"+dob+"','"+gender+"','"+email+"','"+marital+"','"+address+"','"+city+"','"+pincode+"','"+state+"')";
              con1.statement.executeUpdate(q);
              new SignUp2(formno);
              setVisible(false);
          }
      }catch (Exception e){
          e.printStackTrace();
      }




    }

    public static void main(String[] args) {
        new SignUp();
    }
}


