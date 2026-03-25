
public class Duplicate {
	static void removeDup() {
		String st="zoroa";
		String st1="";
		
		for(int i =0;i<st.length();i++) {
			char ch=st.charAt(i);
			if(st1.indexOf(ch)<=-1) {
				st1=st1+ch;
			}
			
		}
		System.out.println(st1);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Duplicate.removeDup();
	}

}
