package dsa.luyenTap;

import java.util.Arrays;
import java.util.Scanner;

public class TPrime {
	/* cho so tu nhien n. Hay dem tat ca so co dung 3 uoc so. Vi du n = 100, ta co 4
	 * so thoa man dieu kien la 4, 9, 25, 49
	 * => la cac so chinh phuong duoc binh phuong boi so nguyen to
	 */
	
	static final int maxn = 1000;
	static boolean[] nt = new boolean[maxn + 1];
	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		sang();
		int t;
		t = sc.nextInt();
		
		while(t-- != 0) {
			int n;
			n = sc.nextInt();
			
			int limit = (int)Math.sqrt(n);
			for (int i = 2; i <= limit; i++) {
				if(nt[i]) System.out.println(i * i);
			}
		}

	}
	static void sang() {
		Arrays.fill(nt, true);
		nt[0] = nt[1] = false;

		int limit = (int) Math.sqrt(maxn);
		for (int i = 2; i <= limit; i++) {
			if (nt[i]) {
				for (int j = i * i; j <= maxn; j += i) {
					nt[j] = false;
				}
			}
		}
	}
}
