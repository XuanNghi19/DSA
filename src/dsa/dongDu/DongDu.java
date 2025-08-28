package dsa.dongDu;

import java.util.Scanner;

public class DongDu {

	static final int maxn = 1000000;
	static final int mod = 1000000007;
	static Scanner sc = new Scanner(System.in);
	
	/*
	 * cong thuc:
	 * (A + B) % C = ( (A % C) + (B % C) ) % C
	 * (A - B) % C = ( (A % C) - (B % C) + C ) % C
	 * (A * B) % C = ( (A % C) * (B % C) ) % C
	 * (A^B) % C = ( (A % C) ^ B ) % C
	 * 
	 * (A/B) % C = (A%C * B^-1) % C
	 */
	
	public static void main(String[] args) {
		int n; 
		n = sc.nextInt();
		
		int[] a = new int[1000];
		for (int i = 0; i < n; i++) {
			a[i] = sc.nextInt();
		}
		
		int res = 0;
		
		for (int i = 0; i < n; i++) {
			res = res + (a[i] % 3);
			
			res %= 3;
		}
		
		System.out.println("kq: " + res);
	}

	static long powMod(long a, long b, long c) {
		long res = 1;
		a %= c;
		for (int i = 0; i <= b; i++) {
			res *= a;
			res %= c;
		}
		
		return res % c;
		
	}
	
	static long fiboMod(int n) { // n <= 10^6 
		long[] f = new long[n + 1];
		
		f[0] = 0; f[1] = 1;
		
		for (int i = 2; i <= n; i++) {
			f[n] = f[n - 1] + f[n - 2];
			f[n] %= mod;
		}
		
		return f[n] % mod;
	}
}






















