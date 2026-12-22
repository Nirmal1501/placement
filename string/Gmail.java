package string;
import java.util.regex.*;
import java.util.*;
public class Gmail{

	public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter gmail");
    String mail=sc.nextLine();
    if(mail.matches("\\w+@\\w\\.\\w{3}")) {
    	System.out.println("Valid");
    }else {
    	System.out.print("invalid");
    }
	}

}
