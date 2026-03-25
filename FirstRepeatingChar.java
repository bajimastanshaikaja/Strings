
public class FirstRepeatingChar {
	static void repeatChar() {
		String st= "zoro";
		
		char[] ch=st.toCharArray();
		for(int i=0;i<st.length();i++) {
			for(int j=i+1;j<st.length();j++) {
				if(ch[i]==ch[j]) {
					System.out.println(ch[i]);
					break;
				}
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FirstRepeatingChar.repeatChar();
	}

}
