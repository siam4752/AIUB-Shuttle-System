package Frames;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Entities.*;

public class Register extends JFrame implements ActionListener {
	JLabel namelbl, idlbl, phonelbl, passlbl, conpasslbl, imglbl;
	JPasswordField passfld, conpassfld;
	JTextField namefld, idfld, phonefld;
	JPanel panel;
	JButton rgstrbtn, backbtn;
	Color mycolor, mycolor1, mycolor2;
	Font myfont;

	public Register() {
		super("Registration");
		this.setSize(850, 450);
		this.setLocationRelativeTo(null);

		mycolor = new Color(165, 229, 255);
		mycolor1 = new Color(237, 158, 255);
		mycolor2 = new Color(255, 255, 255);

		myfont = new Font("Cambria", Font.PLAIN, 22);

		panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(mycolor);

		namelbl = new JLabel("Name");
		namelbl.setBounds(250, 40, 150, 40);
		namelbl.setBackground(mycolor1);
		namelbl.setOpaque(true);
		namelbl.setFont(myfont);
		panel.add(namelbl);

		namefld = new JTextField();
		namefld.setBounds(420, 40, 220, 40);
		panel.add(namefld);

		idlbl = new JLabel("ID");
		idlbl.setBounds(250, 95, 150, 40);
		idlbl.setBackground(mycolor1);
		idlbl.setOpaque(true);
		idlbl.setFont(myfont);
		panel.add(idlbl);

		idfld = new JTextField();
		idfld.setBounds(420, 95, 220, 40);
		panel.add(idfld);

		phonelbl = new JLabel("Phone Number");
		phonelbl.setBounds(250, 150, 150, 40);
		phonelbl.setBackground(mycolor1);
		phonelbl.setOpaque(true);
		phonelbl.setFont(myfont);
		panel.add(phonelbl);

		phonefld = new JTextField();
		phonefld.setBounds(420, 150, 220, 40);
		panel.add(phonefld);

		passlbl = new JLabel("Password");
		passlbl.setBounds(250, 205, 150, 40);
		passlbl.setBackground(mycolor1);
		passlbl.setOpaque(true);
		passlbl.setFont(myfont);
		panel.add(passlbl);

		passfld = new JPasswordField();
		passfld.setBounds(420, 205, 220, 40);
		passfld.setEchoChar('#');
		panel.add(passfld);

		conpasslbl = new JLabel("Confirm Password");
		conpasslbl.setBounds(250, 260, 150, 40);
		conpasslbl.setBackground(mycolor1);
		conpasslbl.setOpaque(true);
		conpasslbl.setFont(myfont);
		panel.add(conpasslbl);

		conpassfld = new JPasswordField();
		conpassfld.setBounds(420, 260, 220, 40);
		conpassfld.setEchoChar('#');
		panel.add(conpassfld);

		rgstrbtn = new JButton("Register");
		rgstrbtn.setBounds(330, 330, 120, 45);
		rgstrbtn.setBackground(Color.BLUE);
		rgstrbtn.setForeground(Color.WHITE);
		rgstrbtn.addActionListener(this);
		panel.add(rgstrbtn);

		backbtn = new JButton("Back");
		backbtn.setBounds(500, 330, 100, 45);
		backbtn.setBackground(Color.BLUE);
		backbtn.setForeground(Color.WHITE);
		backbtn.addActionListener(this);
		panel.add(backbtn);


		this.add(panel);
	}

	public void actionPerformed(ActionEvent ae) {
		String s1 = namefld.getText();
		String s2 = idfld.getText();
		String s3 = phonefld.getText();
		String s4 = passfld.getText();
		String s5 = conpassfld.getText();

		if (ae.getSource() == rgstrbtn) {
			if (s1.isEmpty() || s2.isEmpty() || s3.isEmpty() || s4.isEmpty() || s5.isEmpty()) {
				JOptionPane.showMessageDialog(null, "Fill Up All");
			} else if (!s4.equals(s5)) {
				JOptionPane.showMessageDialog(null, "Password Not Matched");
			} else {
				Account a1 = new Account(s1, s2, s3, s4);
				a1.addAccount();

				this.setVisible(false);
				FrameIntro f1 = new FrameIntro();
				f1.setVisible(true);
			}
		} else if (ae.getSource() == backbtn) {
			this.setVisible(false);
			FrameIntro f1 = new FrameIntro();
			f1.setVisible(true);
		}
	}
}
