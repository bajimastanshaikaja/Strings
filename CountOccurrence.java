
public class CountOccurrence {
	static void count() {
		String st="zoro";
		int [] count =new int[25];
		
		for(char ch: st.toCharArray()) {
			count[ch]++;
		}
		for(int i=0;i<count.length;i++) {
			if(count[i] >0) {
				System.out.println((char)i+" "+count[i]);
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CountOccurrence.count();
	}

}
