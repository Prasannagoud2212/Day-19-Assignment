package com.codegnan.oopexamples;

import java.util.Scanner;

public class BankLoanInterestCalcualator {
	int id;
	String name;
	double amount;
	String loantype;
	double totalPayable;
	
	public BankLoanInterestCalcualator(){
		this(0, "unknown", 0.0, "None");
	}
	
	public BankLoanInterestCalcualator(int id, String name, Double amount, String loantype) {
		this.id=id;
		this.name=name;
		this.amount=amount;
		this.loantype=loantype;
		this.totalPayable=calculateTotalPayable();
		
	}
	
	double calculateTotalPayable() {
		double interestRate=0.0;
		if(this.loantype.equalsIgnoreCase("Home")) {
			interestRate = 8.0;
		}else if(this.loantype.equalsIgnoreCase("car")) {
			interestRate = 9.0;
		}else if(this.loantype.equalsIgnoreCase("personal")) {
			interestRate = 11.0;
		}else {
			System.out.println("Invalid loan type entered. Setting interest to 0%");	
		}
		return this.amount + (this.amount * interestRate / 100);
	}
	
	public void dispalyDetails() {
		System.out.println("Loan Details:");
		System.out.println("Loan ID: " + this.id);
		System.out.println("Customer Name: " +this.name);
		System.out.println("Loan Amount: " + this.name);
		System.out.println("Loan type: " + this.loantype);
		System.out.println("Total Payable: " + this.totalPayable);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int id = sc.nextInt();
		String name = sc.next();
		double amount = sc.nextDouble();
		String loantype = sc.next();
		BankLoanInterestCalcualator b1 = new BankLoanInterestCalcualator(id, name, amount, loantype);
		b1.dispalyDetails();
		sc.close();
	}

	}


	
