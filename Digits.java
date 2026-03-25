
public class Digits {
	static void digits(String s) {
		boolean di=s.matches("[0-9]+");
		System.out.println(di);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="126";
		Digits.digits(s);
	}

}
