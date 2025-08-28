// uoc chung lon nhat

package dsa.ucln_bcnn;

import java.util.Scanner;

public class gcd_lcm {
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n; 
		n = sc.nextInt();
		
		int[] a = new int[1000];
		for (int i = 0; i < n; i++) {
			a[i] = sc.nextInt();
		}
		
		long res = a[0]; // res = 0 neu tinh gcd, res = 1 neu tinh lcm
		for (int i = 0; i < n; i++) {
			res = lcm(res, a[i]);
		}
		
		System.out.println("kq: " + res);

	}

	static long gcd(long a, long b) {
		if(b == 0) return a;
		else return gcd(b, a % b);
	}
	
	
	static long lcm(long a, long b) {
		return a / gcd(a, b) * b;
	}
	
}
