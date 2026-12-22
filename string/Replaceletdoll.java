package string;

public class Replaceletdoll {

	public static void main(String[] args) {
		String s="Helloworld";
		String replace=s.replaceAll("[^aeiou]","\\$");
		System.out.println(replace);
	}

}
