package Frames;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Entities.*;

public class Homepage extends JFrame implements ActionListener
{
	JLabel titlelbl, fromlbl, tolbl, datelbl, seatlbl, buslbl, imglbl;
	JTextField datefld;
	JComboBox frombox, tobox, busbox, seatbox;
	JButton bookedbtn, updatebtn, deletebtn, cancelbtn, backbtn, donebtn;
	JPanel panel;

	FrameIntro f1;
	String name, id;

	Color mycolor, mycolor1;
	Font myfont, myfont1;
	ImageIcon img;

	String bookedFrom = "";
	String bookedTo = "";
	String bookedDate = "";
	String bookedBus = "";
	String bookedSeat = "";
	boolean isBooked = false;

	public Homepage(String name, String id, FrameIntro f1)
	{
		super("AIUB Bus Shuttle");
		this.setSize(850, 450);
		this.setLocationRelativeTo(null);

		this.name = name;
		this.id = id;
		this.f1 = f1;

		mycolor = new Color(75, 201, 204);
		mycolor1 = new Color(128,0,128);

		myfont = new Font("Cambria", Font.PLAIN, 20);
		myfont1 = new Font("Cambria", Font.BOLD, 26);

		panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(mycolor);

		titlelbl = new JLabel("AIUB Bus Shuttle");
		titlelbl.setBounds(310, 25, 250, 40);
		titlelbl.setFont(myfont1);
		panel.add(titlelbl);

		fromlbl = new JLabel("From");
		fromlbl.setBounds(120, 85, 100, 40);
		fromlbl.setBackground(mycolor1);
		fromlbl.setForeground(Color.WHITE);
		fromlbl.setOpaque(true);
		fromlbl.setFont(myfont);
		panel.add(fromlbl);

		String fdata[] = {"AIUB", "Kuril", "Banani", "Uttara", "Mirpur"};
		frombox = new JComboBox(fdata);
		frombox.setBounds(230, 85, 160, 40);
		panel.add(frombox);

		tolbl = new JLabel("To");
		tolbl.setBounds(440, 85, 100, 40);
		tolbl.setBackground(mycolor1);
		tolbl.setForeground(Color.WHITE);
		tolbl.setOpaque(true);
		tolbl.setFont(myfont);
		panel.add(tolbl);

		String tdata[] = {"AIUB", "Kuril", "Banani", "Uttara", "Mirpur"};
		tobox = new JComboBox(tdata);
		tobox.setBounds(550, 85, 160, 40);
		panel.add(tobox);

		datelbl = new JLabel("Date");
		datelbl.setBounds(120, 145, 100, 40);
		datelbl.setBackground(mycolor1);
		datelbl.setForeground(Color.WHITE);
		datelbl.setOpaque(true);
		datelbl.setFont(myfont);
		panel.add(datelbl);

		datefld = new JTextField("16 May, 2026");
		datefld.setBounds(230, 145, 160, 40);
		panel.add(datefld);

		buslbl = new JLabel("Bus List");
		buslbl.setBounds(440, 145, 100, 40);
		buslbl.setBackground(mycolor1);
		buslbl.setForeground(Color.WHITE);
		buslbl.setOpaque(true);
		buslbl.setFont(myfont);
		panel.add(buslbl);

		String busdata[] = {"Bus-1", "Bus-2", "Bus-3", "Bus-4", "Bus-5"};
		busbox = new JComboBox(busdata);
		busbox.setBounds(550, 145, 160, 40);
		panel.add(busbox);

		seatlbl = new JLabel("Seat List");
		seatlbl.setBounds(120, 205, 100, 40);
		seatlbl.setBackground(mycolor1);
		seatlbl.setForeground(Color.WHITE);
		seatlbl.setOpaque(true);
		seatlbl.setFont(myfont);
		panel.add(seatlbl);

		String seatdata[] = {"A1", "A2", "A3", "A4", "B1", "B2", "B3", "B4", "C1", "C2", "C3", "C4"};
		seatbox = new JComboBox(seatdata);
		seatbox.setBounds(230, 205, 160, 40);
		panel.add(seatbox);

		bookedbtn = new JButton("Booked");
		bookedbtn.setBounds(80, 300, 100, 45);
		bookedbtn.setBackground(Color.RED);
		bookedbtn.setForeground(Color.WHITE);
		bookedbtn.addActionListener(this);
		panel.add(bookedbtn);

		updatebtn = new JButton("Update");
		updatebtn.setBounds(200, 300, 100, 45);
		updatebtn.setBackground(Color.ORANGE);
		updatebtn.addActionListener(this);
		panel.add(updatebtn);

		deletebtn = new JButton("Delete");
		deletebtn.setBounds(320, 300, 100, 45);
		deletebtn.setBackground(Color.MAGENTA);
		deletebtn.setForeground(Color.WHITE);
		deletebtn.addActionListener(this);
		panel.add(deletebtn);

		cancelbtn = new JButton("Cancel");
		cancelbtn.setBounds(440, 300, 100, 45);
		cancelbtn.setBackground(Color.PINK);
		cancelbtn.addActionListener(this);
		panel.add(cancelbtn);

		backbtn = new JButton("Back");
		backbtn.setBounds(560, 300, 100, 45);
		backbtn.setBackground(Color.BLUE);
		backbtn.setForeground(Color.WHITE);
		backbtn.addActionListener(this);
		panel.add(backbtn);

		donebtn = new JButton("Done");
		donebtn.setBounds(680, 300, 100, 45);
		donebtn.setBackground(Color.CYAN);
		donebtn.addActionListener(this);
		panel.add(donebtn);

		img = new ImageIcon("\"F:\\AIUB_Shuttle_System (1)\\AIUB_Shuttle_System\\Images\\aiub.jpeg\"");
		imglbl = new JLabel(img);
		imglbl.setBounds(0, 0, 850, 450);
		panel.add(imglbl);

		this.add(panel);
	}

	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource() == bookedbtn)
		{
			String s1 = frombox.getSelectedItem().toString();
			String s2 = tobox.getSelectedItem().toString();
			String s3 = datefld.getText();
			String s4 = busbox.getSelectedItem().toString();
			String s5 = seatbox.getSelectedItem().toString();

			if(s3.isEmpty())
			{
				JOptionPane.showMessageDialog(null, "Fill Up Date");
			}
			else if(s1.equals(s2))
			{
				JOptionPane.showMessageDialog(null, "From and To cannot be same");
			}
			else
			{
				bookedFrom = s1;
				bookedTo = s2;
				bookedDate = s3;
				bookedBus = s4;
				bookedSeat = s5;
				isBooked = true;

				JOptionPane.showMessageDialog(null, "Ticket Booked Successfully");
			}
		}

		else if(ae.getSource() == updatebtn)
		{
			if(isBooked == false)
			{
				JOptionPane.showMessageDialog(null, "No ticket booked. Please book first.");
			}
			else
			{
				String s1 = frombox.getSelectedItem().toString();
				String s2 = tobox.getSelectedItem().toString();
				String s3 = datefld.getText();
				String s4 = busbox.getSelectedItem().toString();
				String s5 = seatbox.getSelectedItem().toString();

				if(s3.isEmpty())
				{
					JOptionPane.showMessageDialog(null, "Fill Up Date");
				}
				else if(s1.equals(s2))
				{
					JOptionPane.showMessageDialog(null, "From and To cannot be same");
				}
				else
				{
					bookedFrom = s1;
					bookedTo = s2;
					bookedDate = s3;
					bookedBus = s4;
					bookedSeat = s5;

					JOptionPane.showMessageDialog(null, "Ticket Updated Successfully");
				}
			}
		}

		else if(ae.getSource() == deletebtn)
		{
			if(isBooked == false)
			{
				JOptionPane.showMessageDialog(null, "No ticket found to delete");
			}
			else
			{
				bookedFrom = "";
				bookedTo = "";
				bookedDate = "";
				bookedBus = "";
				bookedSeat = "";
				isBooked = false;

				JOptionPane.showMessageDialog(null, "Ticket Deleted Successfully");
			}
		}

		else if(ae.getSource() == cancelbtn)
		{
			frombox.setSelectedIndex(0);
			tobox.setSelectedIndex(0);
			busbox.setSelectedIndex(0);
			seatbox.setSelectedIndex(0);
			datefld.setText("");
		}

		else if(ae.getSource() == backbtn)
		{
			this.setVisible(false);
			FrameIntro f2 = new FrameIntro();
			f2.setVisible(true);
		}

		else if(ae.getSource() == donebtn)
		{
			if(isBooked == false)
			{
				JOptionPane.showMessageDialog(null, "No ticket booked yet. Please book ticket first.");
			}
			else
			{
				this.setVisible(false);
				Ticket t1 = new Ticket(name, id, bookedBus, bookedSeat, bookedDate, bookedFrom + " To " + bookedTo);
				t1.setVisible(true);
			}
		}
	}
}