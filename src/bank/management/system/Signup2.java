package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Signup2 extends JFrame implements ActionListener {
    JComboBox comboBox,comboBox2,comboBox3,comboBox4,comboBox5;
    JTextField textPan, textAadhaar;
    JRadioButton r1,r2, e1,e2;
    JButton next,back;
    String formno;
    Signup2(String formno){
        super("APPLICATION FORM");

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
        image.setBounds(150,5,100,100);
        backgroundPanel.add(image);

        this.formno = formno;

        JLabel l1 = new JLabel("Page 2 :-");
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("Raleway", Font.BOLD,22));
        l1.setBounds(300,30,600,40);
        backgroundPanel.add(l1);

        JLabel l2 = new JLabel("Additonal Details");
        l2.setForeground(Color.WHITE);
        l2.setFont(new Font("Raleway", Font.BOLD,22));
        l2.setBounds(300,60,600,40);
        backgroundPanel.add(l2);

        JLabel l3 = new JLabel("Religion :");
        l3.setForeground(Color.WHITE);
        l3.setFont(new Font("Raleway", Font.BOLD,18));
        l3.setBounds(100,120,100,30);
        backgroundPanel.add(l3);

        String religion[] = {"Hindu","Muslim","Islam","Christian","Buddhism", "Other"};
        comboBox = new JComboBox(religion);
        comboBox.setOpaque(false);
        comboBox.setFont(new Font("Raleway",Font.BOLD,14));
        comboBox.setBounds(350,120,320,30);
        backgroundPanel.add(comboBox);

        JLabel l4 = new JLabel("Category : ");
        l4.setForeground(Color.WHITE);
        l4.setFont(new Font("Raleway", Font.BOLD,18));
        l4.setBounds(100,170,100,30);
        backgroundPanel.add(l4);

        String Category [] = {"General","OBC","SC", "ST", "Other"};
        comboBox2 = new JComboBox(Category);
        comboBox2.setOpaque(false);
        comboBox2.setFont(new Font("Raleway",Font.BOLD,14));
        comboBox2.setBounds(350,170,320,30);
        backgroundPanel.add(comboBox2);

        JLabel l5 = new JLabel("Annual Income : ");
        l5.setForeground(Color.WHITE);
        l5.setFont(new Font("Raleway", Font.BOLD,18));
        l5.setBounds(100,220,100,30);
        backgroundPanel.add(l5);

        String income [] = {"Null","<1,00,000","<2,50,000", "<=5,00,000", "Uptp 10,00,000","Above 10,00,000"};
        comboBox3 = new JComboBox(income);
        comboBox3.setOpaque(false);
        comboBox3.setFont(new Font("Raleway",Font.BOLD,14));
        comboBox3.setBounds(350,220,320,30);
        backgroundPanel.add(comboBox3);

        JLabel l6 = new JLabel("Educational : ");
        l6.setForeground(Color.WHITE);
        l6.setFont(new Font("Raleway", Font.BOLD,18));
        l6.setBounds(100,270,150,30);
        backgroundPanel.add(l6);

        String educational [] = {"Non-Graduate","Graduate","Post-Graduate", "Doctrate", "Others"};
        comboBox4 = new JComboBox(educational);
        comboBox4.setOpaque(false);
        comboBox4.setFont(new Font("Raleway",Font.BOLD,14));
        comboBox4.setBounds(350,270,320,30);
        backgroundPanel.add(comboBox4);


        JLabel l7 = new JLabel("Occupation : ");
        l7.setForeground(Color.WHITE);
        l7.setFont(new Font("Raleway", Font.BOLD,18));
        l7.setBounds(100,340,150,30);
        backgroundPanel.add(l7);

        String Occupation [] = {"Salaried","Self-Employed","Business", "Student", "Retired", "Other"};
        comboBox5 = new JComboBox(Occupation);
        comboBox5.setOpaque(false);
        comboBox5.setFont(new Font("Raleway",Font.BOLD,14));
        comboBox5.setBounds(350,340,320,30);
        backgroundPanel.add(comboBox5);

        JLabel l8 = new JLabel("PAN Number : ");
        l8.setForeground(Color.WHITE);
        l8.setFont(new Font("Raleway", Font.BOLD,18));
        l8.setBounds(100,390,150,30);
        backgroundPanel.add(l8);

        textPan = new JTextField();
        textPan.setFont(new Font("Raleway", Font.BOLD,18));
        textPan.setBounds(350,390,320,30);
        backgroundPanel.add(textPan);

        JLabel l9 = new JLabel("Aadhar Number : ");
        l9.setForeground(Color.WHITE);
        l9.setFont(new Font("Raleway", Font.BOLD,18));
        l9.setBounds(100,440,180,30);
        backgroundPanel.add(l9);

        textAadhaar = new JTextField();
        textAadhaar.setFont(new Font("Raleway", Font.BOLD,18));
        textAadhaar.setBounds(350,440,320,30);
        backgroundPanel.add(textAadhaar);


        JLabel l10 = new JLabel("Senior Citizen : ");
        l10.setForeground(Color.WHITE);
        l10.setFont(new Font("Raleway", Font.BOLD,18));
        l10.setBounds(100,490,180,30);
        backgroundPanel.add(l10);

        r1 = new JRadioButton("Yes");
        r1.setFont(new Font("Raleway", Font.BOLD,14));
        r1.setBackground(new Color(215,252,252));
        r1.setBounds(350,490,100,30);
        backgroundPanel.add(r1);

        r2 = new JRadioButton("No");
        r2.setFont(new Font("Raleway", Font.BOLD,14));
        r2.setBackground(new Color(215,252,252));
        r2.setBounds(460,490,100,30);
        backgroundPanel.add(r2);

        ButtonGroup seniorGroup = new ButtonGroup();
        seniorGroup.add(r1);
        seniorGroup.add(r2);

        JLabel l11 = new JLabel("Existing Account : ");
        l11.setForeground(Color.WHITE);
        l11.setFont(new Font("Raleway", Font.BOLD,18));
        l11.setBounds(100,540,180,30);
        backgroundPanel.add(l11);

        e1 = new JRadioButton("Yes");
        e1.setFont(new Font("Raleway", Font.BOLD,14));
        e1.setBackground(new Color(215,252,252));
        e1.setBounds(350,540,100,30);
        backgroundPanel.add(e1);

        e2 = new JRadioButton("No");
        e2.setFont(new Font("Raleway", Font.BOLD,14));
        e2.setBackground(new Color(215,252,252));
        e2.setBounds(460,540,100,30);
        backgroundPanel.add(e2);

        ButtonGroup accountGroup = new ButtonGroup();
        accountGroup.add(e1);
        accountGroup.add(e2);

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

        back = new JButton("Back");
        back.setFont(new Font("Raleway",Font.BOLD,14));
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(450,600,100,30);
        back.addActionListener(this);
        backgroundPanel.add(back);


        next = new JButton("Next");
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setBounds(570,600,100,30);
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
        String rel = (String) comboBox.getSelectedItem();
        String cate = (String) comboBox2.getSelectedItem();
        String inc = (String) comboBox3.getSelectedItem();
        String edu = (String) comboBox4.getSelectedItem();
        String occ = (String) comboBox5.getSelectedItem();

        String pan = textPan.getText();
        String addhar = textAadhaar.getText();

        String scitizen = null;
        if ((r1.isSelected())){
            scitizen = "Yes";
        } else if (r2.isSelected()) {
            scitizen ="No";
        }
        String eAccount = null;
        if ((e1.isSelected())){
            eAccount = "Yes";
        } else if (e2.isSelected()) {
            eAccount ="No";
        }

        if (e.getSource() == next) {
           try{
               if (textPan.getText().equals("") || textAadhaar.getText().equals("")){
                   JOptionPane.showMessageDialog(null,"Fill all the fields");
               }else {
                   Connn c = new Connn();
                   String q = "insert into Signuptwo values('"+formno+"', '"+rel+"', '"+cate+"','"+inc+"','"+edu+"','"+occ+"','"+pan+"','"+addhar+"','"+scitizen+"','"+eAccount+"')";
                   c.statement.executeUpdate(q);
                   new Signup3(formno);
                   setVisible(false);
               }

           }catch (Exception E) {
               E.printStackTrace();
           }
        } else if (e.getSource() == back) {
            setVisible(false);
            new Signup().setVisible(true);
        }


    }

    public static void main(String[] args) {
        new Signup2("");
    }
}


