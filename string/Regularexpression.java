package string;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Regularexpression {

	public static void main(String[] args) {
		String s="HELLO123";
		Pattern p=Pattern.compile("[0-9]+");
		Matcher m=p.matcher(s);	
		while(m.find()) {
			System.out.println("FOUND:"+m.group());
		}

	}

}
