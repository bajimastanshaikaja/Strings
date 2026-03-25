
public class SpecialChar {
	static void special(String s) {
		String s1=s.toLowerCase();
		int special=0;
		for(int i=1;i<s1.length();i++) {
			char ch=s1.charAt(i);
			if(ch>='a' && ch<='z') {
				
			}else if(ch>='0' && ch<='9'){
				
			}else {
				special++;
			}
			
		}
		System.out.println(special);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="luffy@*";
		SpecialChar.special(s);
	}

}
