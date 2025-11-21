package h2;

public class H2_main {
	public static void main (String[] args) {
		
		int n = 299;
		int digits = 0;
		
		int[] a = new int[9]; 
		
		if (n == 0) {
			digits = 1;
		} else {
			int temp = n;
			while (temp > 0) {
				digits++;
				temp /= 10;
			}
		}
		int index = 8;
		int temp = n;
		
		while (index >= 0 && temp > 0) {
			a[index] = temp % 10;
			temp /= 10;
			index--;
		}
		
		System.out.println("digits: " + digits);
		for (int x : a) {
			System.out.print(x + " ");
		}
		
	}

}
