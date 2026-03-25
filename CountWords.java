
public class CountWords {
	public static void count() {

		String st = "zoro aa";
	
		if(st.isEmpty()) {
			System.out.println(0);
		}else {
			String[] words=st.split("\\s+");
			System.out.println(words.length);
		}

		

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CountWords.count();
	}

}
