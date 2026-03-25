
public class Palindrome {
	public static void palindrome() {
		String st = new String("level ");
		String st1 ="";
		for(int i=0;i<st.length();i++) {
			st1=st.charAt(i)+st1;
			}
		if(st.equals(st1)) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("Not a palindrome");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Palindrome.palindrome();
	}

}
