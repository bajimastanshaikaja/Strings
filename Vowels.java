
public class Vowels {
	public static void vowels() {
		String st="zoro";
		int vowels=0;
		int consonants=0;
		for(int i=0;i<st.length();i++) {
			if(st.charAt(i)=='a'||st.charAt(i)=='e'||st.charAt(i)=='i'||st.charAt(i)=='o'||st.charAt(i)=='u') {
				vowels++;
			}else
			{
				consonants++;
			}
		}
		System.out.println("vowels "+vowels);
		System.out.println("consonants "+consonants);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vowels.vowels();
	}

}
