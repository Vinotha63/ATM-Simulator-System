package bank.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Signup extends JFrame implements ActionListener {
    JRadioButton r1,r2,m1,m2,m3;
    JButton next,back;


    JTextField textName ,textFname, textEmail,textAdd,textcity,textState,textPin,textPhone;
    JDateChooser dateChooser;
    Random ran = new Random();
    long first4 =(ran.nextLong() % 9000L) +1000L;
    String first = " " + Math.abs(first4);
    Signup(){
        super ("APPLICATION FORM");

        setLayout(null);


        // Create a panel that paints the background image
        JPanel backgroundPanel = new JPanel() {
            public final Image bgImage = new ImageIcon(
                    ClassLoader.getSystemResource("icons/background.png")
            ).getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setLayout(null);
        setContentPane(backgroundPanel);


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(25,10,100,100);
        backgroundPanel.add(image);


        JLabel label1 = new JLabel("APPLICATION FORM NO."+ first);
        label1.setBounds(160,20,600,40);
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("Raleway",Font.BOLD,38));
        backgroundPanel.add(label1);



        JLabel label2 = new JLabel("Page 1: Personal Details");
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("Ralway",Font.BOLD, 22));
        label2.setBounds(330,70,600,30);
        backgroundPanel.add(label2);

        JLabel labelName = new JLabel("Name :");
        labelName.setForeground(Color.WHITE);
        labelName.setFont(new Font("Raleway", Font.BOLD, 20));
        labelName.setBounds(100,110,100,30);
        backgroundPanel.add(labelName);

        textName = new JTextField();
        textName.setFont(new Font("Raleway",Font.BOLD, 14));
        textName.setBounds(300,110,400,30);
        backgroundPanel.add(textName);

        JLabel labelfName = new JLabel("Father's Name :");
        labelfName.setForeground(Color.WHITE);
        labelfName.setFont(new Font("Raleway", Font.BOLD, 20));
        labelfName.setBounds(100,150,200,30);
        backgroundPanel.add(labelfName);

        textFname = new JTextField();
        textFname.setFont(new Font("Raleway",Font.BOLD, 14));
        textFname.setBounds(300,150,400,30);
        backgroundPanel.add(textFname);

        JLabel labelDOB = new JLabel("Date of Birth");
        labelDOB.setForeground(Color.WHITE);
        labelDOB.setFont(new Font("Raleway", Font.BOLD, 20));
        labelDOB.setBounds(100,250,200,30);
        backgroundPanel.add(labelDOB);

        dateChooser = new JDateChooser();
        dateChooser.setForeground(new Color(105,105,105));
        dateChooser.setBounds(300,250,400,30);
        backgroundPanel.add(dateChooser);

        JLabel labelG = new JLabel("Gender");
        labelG.setForeground(Color.WHITE);
        labelG.setFont(new Font("Raleway", Font.BOLD, 20));
        labelG.setBounds(100,200,200,30);
        backgroundPanel.add(labelG);

        r1 = new JRadioButton("Male");
        r1.setForeground(Color.WHITE);
        r1.setFont(new Font("Raleway",Font.BOLD,14));
        r1.setOpaque(false);
        r1.setBounds(300,200,60,30);
        backgroundPanel.add(r1);

        r2 = new JRadioButton("Female");
        r2.setForeground(Color.WHITE);
        r2.setOpaque(false);
        r2.setFont(new Font("Raleway", Font.BOLD,14));
        r2.setBounds(450,200,90,30);
        backgroundPanel.add(r2);

        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(r1);
        buttonGroup.add(r2);

        JLabel labelEmail = new JLabel("Email address :");
        labelEmail.setForeground(Color.WHITE);
        labelEmail.setFont(new Font("Raleway", Font.BOLD, 20));
        labelEmail.setBounds(100,300,200,30);
        backgroundPanel.add(labelEmail);

        textEmail = new JTextField();
        textEmail.setFont(new Font("Raleway",Font.BOLD, 14));
        textEmail.setBounds(300,300,400,30);
        backgroundPanel.add(textEmail);

        JLabel labelPhone = new JLabel("Phone Number :");
        labelPhone.setForeground(Color.WHITE);
        labelPhone.setFont(new Font("Raleway", Font.BOLD, 20));
        labelPhone.setBounds(100,350,200,30);   // <-- Adjusted spacing
        backgroundPanel.add(labelPhone);

        textPhone = new JTextField();
        textPhone.setFont(new Font("Raleway",Font.BOLD, 14));
        textPhone.setBounds(300,350,400,30);    // <-- Same width as others
        backgroundPanel.add(textPhone);

        JLabel labelMs = new JLabel("Marital Status :");
        labelMs.setForeground(Color.WHITE);
        labelMs.setFont(new Font("Raleway", Font.BOLD, 20));
        labelMs.setBounds(100,400,200,30);
        backgroundPanel.add(labelMs);

        m1 = new JRadioButton("Married");
        m1.setForeground(Color.WHITE);
        m1.setBounds(300,400,100,30);
        m1.setOpaque(false);
        m1.setFont(new Font("Raleway", Font.BOLD,14));
        backgroundPanel.add(m1);

        m2 = new JRadioButton("Unmarried");
        m2.setOpaque(false);
        m2.setBounds(450,400,100,30);
        m2.setForeground(Color.WHITE);
        m2.setFont(new Font("Raleway", Font.BOLD,14));
        backgroundPanel.add(m2);

        m3 = new JRadioButton("Other");
        m3.setOpaque(false);
        m3.setBounds(635,400,100,30);
        m3.setForeground(Color.WHITE);
        m3.setFont(new Font("Raleway", Font.BOLD,14));
        backgroundPanel.add(m3);

        ButtonGroup buttonGroup1 = new ButtonGroup();
        buttonGroup1.add(m1);
        buttonGroup1.add(m2);
        buttonGroup1.add(m3);

        JLabel labelAdd = new JLabel("Address :");
        labelAdd.setForeground(Color.WHITE);
        labelAdd.setFont(new Font("Raleway", Font.BOLD, 20));
        labelAdd.setBounds(100,450,200,30);
        backgroundPanel.add(labelAdd);

        textAdd = new JTextField();
        textAdd.setFont(new Font("Raleway",Font.BOLD, 14));
        textAdd.setBounds(300,450,400,30);
        backgroundPanel.add(textAdd);

        JLabel labelCity = new JLabel("City :");
        labelCity.setForeground(Color.WHITE);
        labelCity.setFont(new Font("Raleway", Font.BOLD, 20));
        labelCity.setBounds(100,500,200,30);
        backgroundPanel.add(labelCity);

        textcity = new JTextField();
        textcity.setFont(new Font("Raleway",Font.BOLD, 14));
        textcity.setBounds(300,500,400,30);
        backgroundPanel.add(textcity);

        JLabel labelPin = new JLabel("Pin Code :");
        labelPin.setForeground(Color.WHITE);
        labelPin.setFont(new Font("Raleway", Font.BOLD, 20));
        labelPin.setBounds(100,550,200,30);
        backgroundPanel.add(labelPin);

        textPin = new JTextField();
        textPin.setFont(new Font("Raleway",Font.BOLD, 14));
        textPin.setBounds(300,550,400,30);
        backgroundPanel.add(textPin);

        JLabel labelstate = new JLabel("State :");
        labelstate.setForeground(Color.WHITE);
        labelstate.setFont(new Font("Raleway", Font.BOLD, 20));
        labelstate.setBounds(100,600,200,30);
        backgroundPanel.add( labelstate);

        textState = new JTextField();
        textState.setFont(new Font("Raleway",Font.BOLD, 14));
        textState.setBounds(300,600,400,30);
        backgroundPanel.add(textState);


        back = new JButton("Back");
        back.setFont(new Font("Raleway",Font.BOLD,14));
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(500,650,80,30);
        back.addActionListener(this);
        backgroundPanel.add(back);

        next = new JButton("Next");
        next.setFont(new Font("Raleway",Font.BOLD, 14));
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setBounds(620,650,80,30);
        next.addActionListener(this);
        backgroundPanel.add(next);


        // ----- Window behavior -----
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(true);

        // ✅ Maximize the window
        setExtendedState(getExtendedState() | JFrame.MAXIMIZED_BOTH);

        setLocationRelativeTo(null);  // Optional center (no effect when maximized)
        setVisible(true);    // Show

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String formno = first;
        String name = textName.getText();
        String fname = textFname.getText();
        String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
        String gender = null;
        if(r1.isSelected()){
            gender = "Male";
        }else if (r2.isSelected()){
            gender = "Female";
        }
        String email = textEmail.getText();
        String marital =null;
        if (m1.isSelected()){
            marital = "Married";
        } else if (m2.isSelected()) {
            marital = "Unmarried";
        } else if (m3.isSelected()) {
            marital = "Other";
        }

        String phone = textPhone.getText();
        String address = textAdd.getText();
        String city = textcity.getText();
        String pincode = textPin.getText();
        String state = textState.getText();

        if (e.getSource() == next) {
            try{
                if (textName.getText().equals("")){
                    JOptionPane.showMessageDialog(null, "Fill all the fields");
                }else {
                    Connn c = new Connn();
                    String q = "insert into signup values('"+formno+"', '"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"','"+phone+"','"+marital+"', '"+address+"', '"+city+"','"+pincode+"','"+state+"' )";
                    c.statement.executeUpdate(q);
                    new Signup2(formno);
                    setVisible(false);
                }

            }catch (Exception E){
                E.printStackTrace();
            }
        } else if (e.getSource() == back) {
            setVisible(false);
            new Login().setVisible(true);
        }
    }


        public static void main(String[] args) {
        new Signup();
    }
}

