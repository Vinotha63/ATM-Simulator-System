package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Signup3 extends JFrame implements ActionListener {

    JRadioButton r1,r2,r3,r4;
    JCheckBox c1,c2,c3,c4,c5,c6;
    JButton s,c;
    String formno;
    Signup3(String formno){
        super("APPLICATION FORM");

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

        this.formno = formno;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(150,5,100,100);
        backgroundPanel.add(image);

        JLabel l1 = new JLabel("Page 3:");
        l1.setFont(new Font("Raleway",Font.BOLD,22));
        l1.setForeground(Color.WHITE);
        l1.setBounds(280,20,400,40);
        backgroundPanel.add(l1);

        JLabel l2 = new JLabel("Account Details");
        l2.setFont(new Font("Raleway",Font.BOLD,22));
        l2.setForeground(Color.WHITE);
        l2.setBounds(280,50,400,40);
        backgroundPanel.add(l2);

        JLabel l3 = new JLabel("Account Type:");
        l3.setFont(new Font("Raleway",Font.BOLD,18));
        l3.setForeground(Color.WHITE);
        l3.setBounds(100,140,200,30);
        backgroundPanel.add(l3);

        r1 = new JRadioButton("Saving Account");
        r1.setFont(new Font("Raleway",Font.BOLD,16));
        r1.setForeground(Color.WHITE);
        r1.setOpaque(false);
        r1.setBounds(100,190,200,30);
        backgroundPanel.add(r1);

        r2 = new JRadioButton("Fixed Deposit Account");
        r2.setFont(new Font("Raleway",Font.BOLD,16));
        r2.setForeground(Color.WHITE);
        r2.setOpaque(false);
        r2.setBounds(350,190,250,30);
        backgroundPanel.add(r2);

        r3 = new JRadioButton("Current Account");
        r3.setFont(new Font("Raleway",Font.BOLD,16));
        r3.setForeground(Color.WHITE);
        r3.setOpaque(false);
        r3.setBounds(100,240,200,30);
        backgroundPanel.add(r3);

        r4 = new JRadioButton("Recurring Deposit Account");
        r4.setFont(new Font("Raleway",Font.BOLD,16));
        r4.setForeground(Color.WHITE);
        r4.setOpaque(false);
        r4.setBounds(350,240,250,30);
        backgroundPanel.add(r4);

        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(r1);
        buttonGroup.add(r2);
        buttonGroup.add(r3);
        buttonGroup.add(r4);

        JLabel l4 = new JLabel("Card Number:");
        l4.setFont(new Font("Raleway",Font.BOLD,18));
        l4.setForeground(Color.WHITE);
        l4.setBounds(100,300,200,30);
        backgroundPanel.add(l4);

        JLabel l5 = new JLabel("(Your 16-digit Card Number)");
        l5.setFont(new Font("Raleway",Font.BOLD,12));
        l5.setForeground(Color.WHITE);
        l5.setBounds(100,330,200,20);
        backgroundPanel.add(l5);

        JLabel l6 = new JLabel("XXXX-XXXX-XXXX-4841");
        l6.setFont(new Font("Raleway",Font.BOLD,18));
        l6.setForeground(Color.WHITE);
        l6.setBounds(350,300,250,30);
        backgroundPanel.add(l6);

        JLabel l7 = new JLabel("(It would appear on atm card/cheque Book and Statements)");
        l7.setFont(new Font("Raleway",Font.BOLD,12));
        l7.setForeground(Color.WHITE);
        l7.setBounds(350,330,500,20);
        backgroundPanel.add(l7);

        JLabel l8 = new JLabel("PIN:");
        l8.setFont(new Font("Raleway",Font.BOLD,18));
        l8.setForeground(Color.WHITE);
        l8.setBounds(100,380,200,30);
        backgroundPanel.add(l8);

        JLabel l9 = new JLabel("XXXX");
        l9.setFont(new Font("Raleway",Font.BOLD,18));
        l9.setForeground(Color.WHITE);
        l9.setBounds(350,380,200,30);
        backgroundPanel.add(l9);

        JLabel l10 = new JLabel("(4-digit Password)");
        l10.setFont(new Font("Raleway",Font.BOLD,12));
        l10.setForeground(Color.WHITE);
        l10.setBounds(100,410,200,20);
        backgroundPanel.add(l10);

        JLabel l11 = new JLabel("Services Required:");
        l11.setFont(new Font("Raleway",Font.BOLD,18));
        l11.setForeground(Color.WHITE);
        l11.setBounds(100,460,200,30);
        backgroundPanel.add(l11);

        c1 = new JCheckBox("ATM CARD");
        c1.setOpaque(false);
        c1.setFont(new Font("Raleway",Font.BOLD,16));
        c1.setForeground(Color.WHITE);
        c1.setBounds(100,500,200,30);
        backgroundPanel.add(c1);

        c2 = new JCheckBox("Internet Banking");
        c2.setOpaque(false);
        c2.setFont(new Font("Raleway",Font.BOLD,16));
        c2.setForeground(Color.WHITE);
        c2.setBounds(350,500,200,30);
        backgroundPanel.add(c2);

        c3 = new JCheckBox("Mobile Banking");
        c3.setOpaque(false);
        c3.setFont(new Font("Raleway",Font.BOLD,16));
        c3.setForeground(Color.WHITE);
        c3.setBounds(100,530,200,30);
        backgroundPanel.add(c3);

        c4 = new JCheckBox("EMAIL Alerts");
        c4.setOpaque(false);
        c4.setFont(new Font("Raleway",Font.BOLD,16));
        c4.setForeground(Color.WHITE);
        c4.setBounds(350,530,200,30);
        backgroundPanel.add(c4);

        c5 = new JCheckBox("Cheque Book");
        c5.setOpaque(false);
        c5.setFont(new Font("Raleway",Font.BOLD,16));
        c5.setForeground(Color.WHITE);
        c5.setBounds(100,560,200,30);
        backgroundPanel.add(c5);

        c6 = new JCheckBox("E-Statement");
        c6.setOpaque(false);
        c6.setFont(new Font("Raleway",Font.BOLD,16));
        c6.setForeground(Color.WHITE);
        c6.setBounds(350,560,200,30);
        backgroundPanel.add(c6);

        JCheckBox c7 = new JCheckBox("I here by decleares that the above entered details correct to the best of my knlowledge.",true);
        c7.setOpaque(false);
        c7.setFont(new Font("Raleway",Font.BOLD,12));
        c7.setForeground(Color.WHITE);
        c7.setBounds(100,600,600,20);
        backgroundPanel.add(c7);

        JLabel l12 = new JLabel("Form No : ");
        l12.setForeground(Color.WHITE);
        l12.setFont(new Font("Raleway", Font.BOLD,14));
        l12.setBounds(700,10,100,30);
        backgroundPanel.add(l12);

        JLabel l13 = new JLabel(formno);
        l13.setForeground(Color.WHITE);
        l13.setFont(new Font("Raleway", Font.BOLD,14));
        l13.setBounds(760,10,60,30);
        backgroundPanel.add(l13);


        s = new JButton("Submit");
        s.setFont(new Font("Raleway", Font.BOLD,14));
        s.setBackground(Color.BLACK);
        s.setForeground(Color.WHITE);
        s.setBounds(250,630,100,30);
        s.addActionListener(this);
        backgroundPanel.add(s);

        c = new JButton("Cancel");
        c.setFont(new Font("Raleway", Font.BOLD,14));
        c.setBackground(Color.BLACK);
        c.setForeground(Color.WHITE);
        c.setBounds(420,630,100,30);
        c.addActionListener(this);
        backgroundPanel.add(c);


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
        String atype = null;
        if (r1.isSelected()){
            atype = "Saving Account";
        } else if (r2.isSelected()) {
            atype ="Fixed Deposit Account";
        }else if (r3.isSelected()){
            atype ="Current Account";
        }else if (r4.isSelected()){
            atype = "Recurring Deposit Account";
        }

        Random ran = new Random();
        long first7 = (ran.nextLong() % 90000000L) + 1409963000000000L;
        String card_number = "" + Math.abs(first7);

        long first3 = (ran.nextLong() % 9000L)+ 1000L;
        String pin = "" + Math.abs(first3);

        String fac = "";
        if(c1.isSelected()){
            fac = fac+"ATM CARD ";
        } else if (c2.isSelected()) {
            fac = fac+"Internet Banking";
        } else if (c3.isSelected()) {
            fac = fac+"Mobile Banking";
        } else if (c4.isSelected()) {
            fac = fac+"EMAIL Alerts";
        } else if (c5.isSelected()) {
            fac=fac+"Cheque Book";
        } else if (c6.isSelected()) {
            fac=fac+"E-Statement";
        }

        try {
            if (e.getSource()==s){
                if (atype.equals("")){
                    JOptionPane.showMessageDialog(null,"Fill all the fields");
                }else {
                    Connn c1 = new Connn();
                    String q1 = "insert into signupthree values('"+formno+"', '"+atype+"','"+ card_number +"','"+pin+"','"+fac+"')";
                    String q2 = "insert into login values('"+formno+"','"+ card_number +"','"+pin+"')";
                    c1.statement.executeUpdate(q1);
                    c1.statement.executeUpdate(q2);
                    JOptionPane.showMessageDialog(null,"Card Number : "+ card_number +"\n Pin : "+pin );
                    new Login();
                    setVisible(false);
                }
            } else if (e.getSource()==c) {
                System.exit(0);
            }

        }catch (Exception E){
            E.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new Signup3("");
    }
}

