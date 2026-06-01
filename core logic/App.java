package com.practic.danke;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
    	Scanner sc=new Scanner(System.in);
    	banku bn= new banku();
    	System.out.println("New account registration process");
    	while(true) {
    		System.out.println("Enter Name of full name of the account holder");
    		String name=sc.nextLine();
    		if(bn.setAccountHolderName(name))
    		break;
    	}
    	while(true) {
    		System.out.println("Enter Account no.(Digit only)");
    		String accNo=sc.nextLine();
    		if(bn.setAccount_no(accNo)) break;
    	}
    	while(true) {
    		System.out.println("Enter password(4 digit only)");
    		String pass=sc.nextLine();
    		if(bn.setPin(pass)) break;
    	}
    	while(true) {
    		try{System.out.println("Enter opening constant balance");
    		double amount=Double.parseDouble(sc.nextLine());
    		if(bn.setBalance(amount)) break;
    	}
    		catch(NumberFormatException e) {
    			System.out.println("Enter a valid amount");
    		}
    	}
    	sc.close();
    	Configuration config=new Configuration();
    	config.configure("hibernate.cfg.xml");
    	SessionFactory factory=config.buildSessionFactory();
    	Session session=factory.openSession();
    	Transaction trans=session.beginTransaction();
    	session.save(bn);
    	trans.commit();
    	session.close();
    	factory.close();
    	System.out.println("Record added successfully!");
    	
    }
}
