package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {
    JLabel label1, label2, label3;
    JTextField textField2;
    JPasswordField passwordField3;
    JLabel toggleIcon;   // eye-slash icon
    boolean hidden = true;


    JButton button1,button2,button3;
    Login(){
        super("Bank Management System");
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bank2.png"));
        Image i2 = i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(350,200,100,100);
        add(image);

        ImageIcon bankIcon = new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image bankImg = bankIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        bankIcon = new ImageIcon(bankImg);
        JLabel bankLogo = new JLabel(bankIcon);
        bankLogo.setBounds(40, 20, 100, 100); // position top-left
        add(bankLogo);

        JLabel bankName = new JLabel("BLUE WAVE BANK");
        bankName.setFont(new Font("AvantGarde", Font.BOLD, 45));
        bankName.setForeground(Color.CYAN); // wave-like color
        bankName.setBounds(150, 50, 500, 40); // position next to logo
        add(bankName);


        label1 = new JLabel("WELCOME TO ATM");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("AvantGarde", Font.BOLD, 38));
        label1.setBounds(230,320,450,40);
        add(label1);

        label2 = new JLabel("Card No:");
        label2.setFont(new Font("Ralway", Font.BOLD, 28));
        label2.setForeground(Color.WHITE);
        label2.setBounds(150,390,375,30);
        add(label2);

        textField2 = new JTextField(15);
        textField2.setBounds(325,390,230,30);
        textField2.setFont(new Font("Arial", Font.BOLD,14));
        add(textField2);

        label3 = new JLabel("PIN: ");
        label3.setFont(new Font("Ralway", Font.BOLD, 28));
        label3.setForeground(Color.WHITE);
        label3.setBounds(150,450,375,30);
        add(label3);

        passwordField3 = new JPasswordField(15);
        passwordField3.setBounds(325,450,200,30);
        passwordField3.setFont(new Font("Arial", Font.BOLD, 14));
        passwordField3.setEchoChar('•'); // default hidden
        add(passwordField3);

        // Eye-slash icon for hide/show
        ImageIcon eyeIcon = new ImageIcon(ClassLoader.getSystemResource("icons/eye-slash.png"));
        Image eyeImg = eyeIcon.getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH);
        eyeIcon = new ImageIcon(eyeImg);
        toggleIcon = new JLabel(eyeIcon);
        toggleIcon.setBounds(530, 450, 30, 30); // position next to password field
        add(toggleIcon);

        // Toggle password visibility on click
        toggleIcon.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (hidden) {
                    passwordField3.setEchoChar((char) 0); // show password
                } else {
                    passwordField3.setEchoChar('•'); // hide password
                }
                hidden = !hidden;
            }
        });


        button1 = new JButton("SIGN IN");
        button1.setFont(new Font("Arial", Font.BOLD, 14));
        button1.setForeground(Color.WHITE);
        button1.setBackground(Color.BLACK);
        button1.setBounds(325,500,100, 30);
        button1.addActionListener(this);
        add(button1);

        button2 = new JButton("CLEAR");
        button2.setFont(new Font("Arial", Font.BOLD, 14));
        button2.setForeground(Color.WHITE);
        button2.setBackground(Color.BLACK);
        button2.setBounds(455,500,100, 30);
        button2.addActionListener(this);
        add(button2);

        button3 = new JButton("SIGN UP");
        button3.setFont(new Font("Arial", Font.BOLD, 14));
        button3.setForeground(Color.WHITE);
        button3.setBackground(Color.BLACK);
        button3.setBounds(325,550,230, 30);
        button3.addActionListener(this);
        add(button3);

        ImageIcon iii1 = new ImageIcon(ClassLoader.getSystemResource("icons/backbg.png"));
        Image iii2 = iii1.getImage().getScaledInstance(
                java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment()
                        .getDefaultScreenDevice().getDisplayMode().getWidth(),
                java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment()
                        .getDefaultScreenDevice().getDisplayMode().getHeight(),
                Image.SCALE_DEFAULT);
        ImageIcon iii3 = new ImageIcon(iii2);
        JLabel iiimage = new JLabel(iii3);
        iiimage.setBounds(0, 0,
                java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment()
                        .getDefaultScreenDevice().getDisplayMode().getWidth(),
                java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment()
                        .getDefaultScreenDevice().getDisplayMode().getHeight());
        add(iiimage);

        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //  adds close functionality
        setExtendedState(JFrame.MAXIMIZED_BOTH); // makes it full screen
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try{
            if (e.getSource()==button1){
                Connn c = new Connn();
                String card_number = textField2.getText();
                String pin = passwordField3.getText();
                String q = "select * from login where card_number = '"+ card_number +"' and  pin = '"+pin+"'";
                ResultSet resultSet = c.statement.executeQuery(q);
                if (resultSet.next()){
                    setVisible(false);
                    new main_Class(pin);
                }else {
                    JOptionPane.showMessageDialog(null,"Incorrect Card Number or PIN");
                }


            }else if (e.getSource() == button2){
                textField2.setText("");
                passwordField3.setText("");
            }else if (e.getSource() == button3){
                new Signup();
                setVisible(false);
            }
        }catch (Exception E){
            E.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new Login();
    }
}

