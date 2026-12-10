public class Patern_Ascii {
	public static void main(String[] args) {
		int rows = 5;

		for (int i = 1; i <= rows; i++) {
			for (int j = 0; j < i; j++) {
				System.out.print((char) ('A' + j) + " ");
			}
			System.out.println();

		}
        for (int i = rows-1; i >= 1; i--) {
			for (int j = 0; j < i; j++) {
				System.out.print((char) ('A' + j) + " ");
			}
			System.out.println();
            
		}
	}
}
