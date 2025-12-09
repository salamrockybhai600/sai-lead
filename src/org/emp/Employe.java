package org.emp;

import java.util.Scanner;

public class Employe {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("employee id");
	int employeid = sc.nextInt();
	System.out.println("employe id is "+employeid);
	System.out.println("employeName");
	String name = sc.next();
	System.out.println("employe name is"+name);
	System.out.println("employe email");
	String email = sc.next();
	System.out.println("employe email is "+email);
	System.out.println("employe salary");
	float salary = sc.nextFloat();
	System.out.println("employe salary is "+salary);
	System.out.println("employe gender");
	String gender = sc.next();
	System.out.println("employe gender is "+gender);
	System.out.println("employe city");
	String city = sc.next();
	System.out.println("employe city is "+city);
}
}
