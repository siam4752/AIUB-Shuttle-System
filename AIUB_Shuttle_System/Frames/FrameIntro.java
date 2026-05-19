package Frames;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Entities.*;

public class FrameIntro extends JFrame implements MouseListener,ActionListener
{
	
	JLabel titlelbl,idlbl,phonelbl,passlbl,imglbl;
	JTextField idfld,phonefld;
	JPasswordField passfld;
	JButton logbtn,signbtn,cancelbtn;
	JPanel panel;
	Color mycolor,mycolor1;
	Font myfont,myfont1;
	ImageIcon img;
	
	public FrameIntro()
	{
		super("AIUB Shuttle System");
		this.setSize(850,450);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		mycolor=new Color(0,153,0);
		mycolor1=new Color(255,255,0);
		
		myfont=new Font("Cambria",Font.PLAIN,18);
		myfont1=new Font("Cambria",Font.BOLD,28);
		
		panel=new JPanel();
		panel.setLayout(null);
		panel.setBackground(mycolor);
		
		titlelbl=new JLabel("AIUB Shuttle System");
		titlelbl.setBounds(285,30,300,50);
		titlelbl.setFont(myfont1);
		panel.add(titlelbl);
		
		idlbl=new JLabel("Student ID");
		idlbl.setBounds(200,100,130,40);
		idlbl.setBackground(mycolor1);
		idlbl.setForeground(Color.BLACK);
		idlbl.setOpaque(true);
		idlbl.setFont(myfont);
		panel.add(idlbl);
		
		idfld=new JTextField();
		idfld.setBounds(350,100,220,40);
		panel.add(idfld);
		
		phonelbl=new JLabel("Phone Number");
		phonelbl.setBounds(200,160,130,40);
		phonelbl.setBackground(mycolor1);
		phonelbl.setForeground(Color.BLACK);
		phonelbl.setOpaque(true);
		phonelbl.setFont(myfont);
		panel.add(phonelbl);
		
		phonefld=new JTextField();
		phonefld.setBounds(350,160,220,40);
		panel.add(phonefld);
		
		passlbl=new JLabel("Password");
		passlbl.setBounds(200,220,130,40);
		passlbl.setBackground(mycolor1);
		passlbl.setForeground(Color.BLACK);
		passlbl.setOpaque(true);
		passlbl.setFont(myfont);
		panel.add(passlbl);
		
		passfld=new JPasswordField();
		passfld.setBounds(350,220,220,40);
		passfld.setEchoChar('#');
		panel.add(passfld);
		
		logbtn=new JButton("Login");
		logbtn.setBounds(205,295,110,45);
		logbtn.setBackground(Color.BLUE);
		logbtn.setForeground(Color.WHITE);
		logbtn.addMouseListener(this);
		logbtn.addActionListener(this);
		panel.add(logbtn);
		
		signbtn=new JButton("Registration");
		signbtn.setBounds(345,295,130,45);
		signbtn.setBackground(Color.RED);
		signbtn.setForeground(Color.WHITE);
		signbtn.addMouseListener(this);
		signbtn.addActionListener(this);
		panel.add(signbtn);
		
		cancelbtn=new JButton("Cancel");
		cancelbtn.setBounds(505,295,110,45);
		cancelbtn.setBackground(Color.BLUE);
		cancelbtn.setForeground(Color.WHITE);
		cancelbtn.addMouseListener(this);
		cancelbtn.addActionListener(this);
		panel.add(cancelbtn);
		
		img=new ImageIcon("../Images/fda1f254-a8e0-44cf-be71-85165b290737.jpeg");
		imglbl=new JLabel(img);
		imglbl.setBounds(0,0,850,450);
		panel.add(imglbl);
		
		this.add(panel);
	}
	
	public void mouseClicked(MouseEvent me){}
	public void mousePressed(MouseEvent me){}
	public void mouseReleased(MouseEvent me){}
	
	public void mouseEntered(MouseEvent me)
	{
		if(me.getSource()==logbtn)
		{
			logbtn.setBackground(Color.WHITE);
			logbtn.setForeground(Color.CYAN);
		}
		else if(me.getSource()==signbtn)
		{
			signbtn.setBackground(Color.WHITE);
			signbtn.setForeground(Color.CYAN);
		}
		else if(me.getSource()==cancelbtn)
		{
			cancelbtn.setBackground(Color.WHITE);
			cancelbtn.setForeground(Color.CYAN);
		}
	}
	
	public void mouseExited(MouseEvent me)
	{
		if(me.getSource()==logbtn)
		{
			logbtn.setBackground(Color.BLUE);
			logbtn.setForeground(Color.WHITE);
		}
		else if(me.getSource()==signbtn)
		{
			signbtn.setBackground(Color.RED);
			signbtn.setForeground(Color.WHITE);
		}
		else if(me.getSource()==cancelbtn)
		{
			cancelbtn.setBackground(Color.BLUE);
			cancelbtn.setForeground(Color.WHITE);
		}
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource()==signbtn)
		{
			this.setVisible(false);
			Register r1=new Register();
			r1.setVisible(true);
		}
		else if(ae.getSource()==cancelbtn)
		{
			System.exit(0);
		}
		else if(ae.getSource()==logbtn)
		{
			String s1=idfld.getText();
			String s2=phonefld.getText();
			String s3=passfld.getText();
			
			if(s1.isEmpty()||s2.isEmpty()||s3.isEmpty())
			{
				JOptionPane.showMessageDialog(null,"Fill Up All");
			}
			else
			{
				Account a1=new Account();
				if(a1.getAccount(s1,s2,s3)==true)
				{
					String s4=a1.getStudentName(s1,s2,s3);
					this.setVisible(false);
					Homepage h1=new Homepage(s4,s1,this);
					h1.setVisible(true);
				}
				else
				{
					JOptionPane.showMessageDialog(null,"Not ok");
				}
			}
		}
	}
}