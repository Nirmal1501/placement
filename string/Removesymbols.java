package string;

public class Removesymbols {

	public static void main(String[] args) {
	String s="HelloWorld@123";
	String symbol=s.replaceAll("[^a-zA-Z0-9\\s]", "");
	System.out.println(symbol);

	}

}
