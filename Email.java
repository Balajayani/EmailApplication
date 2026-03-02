package EmailApplication;

import java.security.SecureRandom;
import java.util.Scanner;

public class Email {
	private String firstName;
	private String lastName;
	private String password;
	private int passwordLength=10;
	private String department;
	private String email;
	private int mailBoxCapacity=500;
	private String alternateEmail;
	private String company="xyzcompany.com";
	
	
//	constructor to receive first name and last name
	public Email(String firstname, String lastname){
		this.firstName=firstname;
		this.lastName = lastname;
		
//		call method asking for department
		this.department=setDepartment();
		
//		call a method that return random password
		this.password=randomPassword(passwordLength);
		
//		combine elements to generate email
		email = this.firstName.toLowerCase()+"."+this.lastName.toLowerCase()+"@"+this.department+"."+this.company;
		
//		System.out.println("Email created for "+this.firstName+" "+this.lastName+" of department "+this.department+" and ur pwd is "+this.password+" with email id "+this.email);
	}
	
	
//	ask for department	
	private String setDepartment() {
		System.out.println("Department Codes:\n1 for Sales\n2 for development\n3 for accounting \n0 for none"+"\nEnter the department: ");
		Scanner in = new Scanner(System.in);
		int deptChoice = in.nextInt();
		if(deptChoice==1)return "Sales";
		else if(deptChoice==2) return "Development";
		else if(deptChoice==3) return "Accountant";
		else return "";
	}
	
//	generate random password
	private String randomPassword(int length) {
		String pwdSet ="ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890!$@#%";
		char [] password = new char[length];
		SecureRandom random = new SecureRandom();
		for(int i=0;i<length;i++) {
			int rand = random.nextInt(pwdSet.length());
			password[i] = pwdSet.charAt(rand);
		}
		return new String(password);
	}
	
//	set mailbox capacity
	public void setMailBoxCapacity(int capacity) {
		this.mailBoxCapacity=capacity;
	}
	
//	set alternate email
	public void setAlternateEmail(String altEmail) {
		this.alternateEmail=altEmail;
	}
	
//	change the password
	public void changePassword(String password) {
		this.password=password;
	}
	
//	get methods
	public int getMailBoxCapacity() {
		return this.mailBoxCapacity;
	}
	
	public String getAlternateEmail() {
		return this.alternateEmail;
	}
	
	public String getPassword() {
		return this.password;
	}
	
	
//	Information to be shown after email creation
	public String showInfo() {
		return "NAME: "+this.firstName+" "+this.lastName+
				"\nCOMPANY EMAIL: "+this.email+
				"\nMAILBOX CAPACITY: "+this.mailBoxCapacity+"MB";
	}
}
