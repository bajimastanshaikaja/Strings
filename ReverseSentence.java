
public class ReverseSentence {
	static void reverse(String s) {
		String reverseSentence = "";
		String reversedWord = "";
		String[] wordsSplit = s.split("\s");
		for (String sw : wordsSplit) {
			for (int i = sw.length() - 1; i >= 0; i--) {
				 reversedWord += sw.charAt(i);
			}
			reverseSentence = reversedWord + " ";
		}
		System.out.println(reverseSentence.trim());
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "abc acs def";
		ReverseSentence.reverse(s);
	}

}
