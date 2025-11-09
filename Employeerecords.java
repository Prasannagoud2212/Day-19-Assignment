package com.codegnan.oopexamples;
import java.util.Scanner;

public class Employeerecords {
	int empid;
	String name;
	double salary;
	int exp;
	double bonus;
	
	public Employeerecords() {
		this(0, "unknown");
		System.out.println("Default constructor called");
	}

	public Employeerecords(int empid, String name) {
		this(empid, name, 10000);
		System.out.println("2 parameter constructor called");
	}
	
	public Employeerecords(int empid, String name, double salary) {
		this(empid, name, salary, 4);
		System.out.println("3 parameter constructor called");
	}
	
	public Employeerecords(int empid, String name, double salary, int exp) {
	this.empid=empid;
	this.name=name;
	this.salary=salary;
	this.exp=exp;
	
	if(exp<3) {
		this.bonus=0.05*salary;
	}else if(exp>=3 && exp<=7) {
		this.bonus=0.10*salary;
	}else {
		this.bonus=0.15*salary;
	}
	System.out.println("4 parameter constructor called");
	}
	
	public void display() {
		System.out.println("Employee Id: "+ this.empid);
		System.out.println("Employee name: "+name);
		System.out.println("salary: "+salary);
		System.out.println("Experience: "+exp);
		System.out.println("Bonus: "+bonus);
		
		
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int empid = sc.nextInt();
		String name = sc.next();
		double salary = sc.nextDouble();
		int exp = sc.nextInt();
		Employeerecords e1=new Employeerecords(empid, name, salary, exp);
		e1.display();
		sc.close();
	}
}
				
	


