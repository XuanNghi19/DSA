package dsa.luyenTap;

import java.util.Scanner;

public class UocSoNguyenToNhoNhat {
	/*
	 * Tim uoc so nguyen nho nhat tu 1 --> n
	 * uoc so nguyen to nho nhat la 1, uoc so nguyen to nho nhat cua so chan la 2
	 * uoc so nguyen to nho nhat cua cac so nguyen to la chinh no
	 */
	static int[] p = new int[1000001];
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		sangInt();
		
		int t;
		t = sc.nextInt();
		
		while(t-- != 0) {
			int n;
			n = sc.nextInt();
			
			for (int i = 1; i <= n; i++) {
				System.out.println(p[i]);
			}
		}
	}

	static void sangInt() {
		for (int i = 0; i < p.length; i++) {
			p[i] = i;
		}

		int limit = (int) Math.sqrt(1000000);
		for (int i = 2; i <= limit; i++) {
			if (p[i] == i) {
				for (int j = 0; j < p.length; j += i) {
					if (p[j] == j) {
						p[j] = i;
					}
				}
			}
		}
	}
}
