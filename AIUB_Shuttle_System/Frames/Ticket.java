package Frames;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Ticket extends JFrame implements ActionListener
{
	JLabel titlelbl,namelbl,idlbl,buslbl,seatlbl,datelbl,locationlbl,imglbl;
	JButton downloadbtn,backbtn;
	JPanel panel;
	String name,id,bus,seat,date,location;
	File myfile;
	FileWriter fwrite;
	Color mycolor,mycolor1;
	Font myfont,myfont1;
	ImageIcon img;
	
	public Ticket(String name,String id,String bus,String seat,String date,String location)
	{
		super("Ticket");
		this.setSize(850,450);
		this.setLocationRelativeTo(null);
		
		this.name=name;
		this.id=id;
		this.bus=bus;
		this.seat=seat;
		this.date=date;
		this.location=location;
		
		mycolor=new Color(75,201,204);
		mycolor1=new Color(245,148,198);
		myfont=new Font("Cambria",Font.PLAIN,20);
		myfont1=new Font("Cambria",Font.BOLD,28);
		
		panel=new JPanel();
		panel.setLayout(null);
		panel.setBackground(mycolor);
		
		titlelbl=new JLabel("AIUB BUS TICKET");
		titlelbl.setBounds(300,30,300,40);
		titlelbl.setFont(myfont1);
		panel.add(titlelbl);
		
		namelbl=new JLabel("Name : "+name);
		namelbl.setBounds(250,95,350,35);
		namelbl.setBackground(mycolor1);
		namelbl.setOpaque(true);
		namelbl.setFont(myfont);
		panel.add(namelbl);
		
		idlbl=new JLabel("ID : "+id);
		idlbl.setBounds(250,140,350,35);
		idlbl.setBackground(mycolor1);
		idlbl.setOpaque(true);
		idlbl.setFont(myfont);
		panel.add(idlbl);
		
		buslbl=new JLabel("Bus : "+bus);
		buslbl.setBounds(250,185,350,35);
		buslbl.setBackground(mycolor1);
		buslbl.setOpaque(true);
		buslbl.setFont(myfont);
		panel.add(buslbl);
		
		seatlbl=new JLabel("Seat : "+seat);
		seatlbl.setBounds(250,230,350,35);
		seatlbl.setBackground(mycolor1);
		seatlbl.setOpaque(true);
		seatlbl.setFont(myfont);
		panel.add(seatlbl);
		
		datelbl=new JLabel("Date : "+date);
		datelbl.setBounds(250,275,350,35);
		datelbl.setBackground(mycolor1);
		datelbl.setOpaque(true);
		datelbl.setFont(myfont);
		panel.add(datelbl);
		
		locationlbl=new JLabel("Location : "+location);
		locationlbl.setBounds(250,320,350,35);
		locationlbl.setBackground(mycolor1);
		locationlbl.setOpaque(true);
		locationlbl.setFont(myfont);
		panel.add(locationlbl);
		
		downloadbtn=new JButton("Download");
		downloadbtn.setBounds(280,370,120,40);
		downloadbtn.setBackground(Color.RED);
		downloadbtn.setForeground(Color.WHITE);
		downloadbtn.addActionListener(this);
		panel.add(downloadbtn);
		
		backbtn=new JButton("Back");
		backbtn.setBounds(450,370,100,40);
		backbtn.setBackground(Color.BLUE);
		backbtn.setForeground(Color.WHITE);
		backbtn.addActionListener(this);
		panel.add(backbtn);
		
		img=new ImageIcon("\"F:\\AIUB_Shuttle_System (1)\\AIUB_Shuttle_System\\Images\\aiub.jpeg\"");
		imglbl=new JLabel(img);
		imglbl.setBounds(400,400,400,250);
		panel.add(imglbl);
		
		this.add(panel);
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource()==downloadbtn)
		{
			try
			{
				File dir=new File("./Datas");
				dir.mkdir();
				
				myfile=new File("./Datas/Ticket.txt");
				myfile.createNewFile();
				
				fwrite=new FileWriter(myfile,false);
				
				fwrite.write("AIUB BUS TICKET\n");
				fwrite.write("Name : "+name+"\n");
				fwrite.write("ID : "+id+"\n");
				fwrite.write("Bus : "+bus+"\n");
				fwrite.write("Seat : "+seat+"\n");
				fwrite.write("Date : "+date+"\n");
				fwrite.write("Location : "+location+"\n");
				
				fwrite.flush();
				fwrite.close();
				
				JOptionPane.showMessageDialog(null,"Ticket Downloaded");
			}
			catch(IOException ioe)
			{
				ioe.printStackTrace();
			}
		}
		else if(ae.getSource()==backbtn)
		{
			this.setVisible(false);
			FrameIntro f1=new FrameIntro();
			f1.setVisible(true);
		}
	}
}
