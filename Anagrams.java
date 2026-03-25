import java.util.Arrays;

public class Anagrams {
	static void areAnagrams(String s1,String s2) {
		char [] ch1=s1.toCharArray();
		char[] ch2=s2.toCharArray();
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		boolean ana=Arrays.equals(ch1, ch2);
		if(ana==true) {
			System.out.println("anagrams");
		}
		else
		{
			System.out.println("not anagrams");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="zoro";
		String s2 ="rozoa";
		Anagrams.areAnagrams(s1, s2);
	}

}
