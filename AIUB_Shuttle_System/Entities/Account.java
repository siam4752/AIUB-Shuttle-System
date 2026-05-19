package Entities;

import java.lang.*;
import java.util.*;
import java.io.*;
import Frames.*;

public class Account
{
	private String name;
	private String id;
	private String phone;
	private String pass;
	File myfile;
	FileWriter fwrite;
	Scanner sc;
	
	public Account()
	{
		
	}
	
	public Account(String name,String id,String phone,String pass)
	{
		this.name=name;
		this.id=id;
		this.phone=phone;
		this.pass=pass;
	}
	
	public void setName(String name)
	{
		this.name=name;
	}
	
	public void setId(String id)
	{
		this.id=id;
	}
	
	public void setPhone(String phone)
	{
		this.phone=phone;
	}
	
	public void setPass(String pass)
	{
		this.pass=pass;
	}
	
	public String getName()
	{
		return name;
	}
	
	public String getId()
	{
		return id;
	}
	
	public String getPhone()
	{
		return phone;
	}
	
	public String getPass()
	{
		return pass;
	}
	
	public void addAccount()
	{
		try
		{
			File dir=new File("./Datas");
			dir.mkdir();
			
			myfile=new File("./Datas/Data.txt");
			myfile.createNewFile();
			
			fwrite=new FileWriter(myfile,true);
			
			fwrite.write(getName().trim()+"\t");
			fwrite.write(getId().trim()+"\t");
			fwrite.write(getPhone().trim()+"\t");
			fwrite.write(getPass().trim()+"\n");
			
			fwrite.flush();
			fwrite.close();
			
		}
		catch(IOException ioe)
		{
			ioe.printStackTrace();
		}
	}
	
	public boolean getAccount(String uid,String uphone,String upass)
	{
		boolean flag=false;
		try
		{
			File dir=new File("./Datas");
			dir.mkdir();
			
			myfile=new File("./Datas/Data.txt");
			myfile.createNewFile();
			
			sc=new Scanner(myfile);
			
			while(sc.hasNextLine())
			{
				String line=sc.nextLine();
				String value[]=line.split("\t");
				if(value.length>=4 && value[1].trim().equals(uid.trim())&&value[2].trim().equals(uphone.trim())&&value[3].trim().equals(upass.trim()))
				{
					flag=true;
				}
			}
			
		}
		catch(IOException ioe)
		{
			ioe.printStackTrace();
		}
		
		return flag;
	}
	
	public String getStudentName(String uid,String uphone,String upass)
	{
		String sname="";
		try
		{
			File dir=new File("./Datas");
			dir.mkdir();
			
			myfile=new File("./Datas/Data.txt");
			myfile.createNewFile();
			
			sc=new Scanner(myfile);
			
			while(sc.hasNextLine())
			{
				String line=sc.nextLine();
				String value[]=line.split("\t");
				if(value.length>=4 && value[1].trim().equals(uid.trim())&&value[2].trim().equals(uphone.trim())&&value[3].trim().equals(upass.trim()))
				{
					sname=value[0];
				}
			}
			
		}
		catch(IOException ioe)
		{
			ioe.printStackTrace();
		}
		
		return sname;
	}
	
}
