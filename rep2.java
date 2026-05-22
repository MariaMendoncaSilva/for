package forexercícios;

public class rep2 {
	public static void main(String[] args) {
		int i1 = 0, i2 = 2;
		for (int U = 1; U <= 10; U ++) {
			System.out.println(i1 + " ");
			i2 = i1 + i2;
			i1 = i2 - i1;
		}
	}

}
