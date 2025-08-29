package dsa.luyenTap;

import java.util.Arrays;
import java.util.Scanner;

public class SangSoNguyenTo {

	static final int maxn = 10000000;
	static boolean[] nt = new boolean[maxn + 1];
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		int l, r;
		l = sc.nextInt();
		r = sc.nextInt();

		sang2(l, r);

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

	// sang so nt trong khoang
	static void sang2(int l, int r) {
		boolean[] nt2 = new boolean[r - l + 1];
		Arrays.fill(nt2, true);

		int limit = (int) Math.sqrt(r);
		for (int i = 2; i <= limit; i++) {
			// Math.max(i * i, (l + i - 1) / i * i) de xet khoang nguyen to cho phu hop,
			// giam bot vong lap
			for (int j = Math.max(i * i, (l + i - 1) / i * i); j <= r; j += i) {
				nt2[j - l] = false;
			}
		}

		for (int i = Math.max(2, l); i <= r; i++) {
			if (nt2[i - l])
				System.out.println(i);
		}
	}

	static boolean isPrime(int n) {
		if (n < 2)
			return false; // loai so 0 va 1
		if (n == 2 || n == 3)
			return true; // 2 & 3 la so nt
		if (n % 2 == 0)
			return false; // loai so chan

		int limit = (int) Math.sqrt(n);
		// i += 2 voi i = 3, de chi xet cac so le
		for (int i = 3; i <= limit; i += 2) {
			if (n % i == 0)
				return false;
		}

		return true;
	}
}
