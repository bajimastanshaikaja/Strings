
public class FirstNonRepeatChar {
	static void repeatChar() {
		String st ="zoro";
		for(int i=0;i<st.length();i++) {
			if(st.charAt(i)!=st.charAt(i+1)) {
				System.out.println(st.charAt(i));
				break;
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FirstNonRepeatChar.repeatChar();
	}

}
