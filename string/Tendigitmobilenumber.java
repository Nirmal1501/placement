package string;
import java.util.regex.*;
import java.util.*;
public class Tendigitmobilenumber {

	public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter no ");
    String mobile=sc.nextLine();
    if(mobile.matches("[0-9]{10}")) {
    	System.out.println("Valid");
    }else {
    	System.out.print("invalid");
    }
	}

}
