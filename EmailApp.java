package EmailApplication;

import java.util.Scanner;

//EMAIL ADMINISTRATION APPLICATION

public class EmailApp {
	public static void main(String[] arg) {
		
		System.out.println("Enter First Name: ");
		Scanner sc =new Scanner(System.in);
		String firstname = sc.nextLine().trim();
		System.out.println("Enter Last Name: ");
		String lastname = sc.nextLine().trim();
		Email em1 = new Email(firstname,lastname);
		
//		em1.setAlternateEmail("js@gmail.com");
//		System.out.println("your new email id :"+em1.getAlternateEmail());
		
		System.out.println(em1.showInfo());
	}
}
