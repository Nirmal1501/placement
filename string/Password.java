package string;

import java.util.Scanner;

public class Password {

	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		    System.out.println("Enter no ");
		    String mobile=sc.nextLine();
		    if(mobile.matches("[?=.*0-9a-zA-Z@$%]{8}")) {
		    	System.out.println("Valid");
		    }else {
		    	System.out.print("invalid");
		    }

	}

}
//("(?=.*[a-z])(?=.*[A-z])