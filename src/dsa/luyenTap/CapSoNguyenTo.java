package dsa.luyenTap;

import java.util.Arrays;
import java.util.Scanner;

public class CapSoNguyenTo {

	static boolean[] nt = new boolean[10000 + 1];
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		sang();
		
		int t;
		t = sc.nextInt();
		
		while(t-- != 0) {
			int n;
			n = sc.nextInt();
			for (int i = 2; i <= n / 2; i++) {
				// ca hai la so nt va tong bang n 
				if(nt[i] && nt[n - i]) {
					System.out.println(i + ", " + (n - i));
				}
			}
		}

	}
	
	static void sang() {
		Arrays.fill(nt, true);
		nt[0] = nt[1] = false;
		
		int limit = (int)Math.sqrt(10000);
		
		for (int i = 2; i <= limit; i++) {
			if(nt[i]) {
				for (int j = i * i; j <= 10000; j += i) {
					nt[j] = false;
				}
			}
		}
	}
}
