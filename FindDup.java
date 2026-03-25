
public class FindDup {
	static void dup() {
		String st="zoroaa";
		char[] ch=st.toCharArray();
		for(int i=1;i<st.length();i++) {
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
		FindDup.dup();
	}

}
