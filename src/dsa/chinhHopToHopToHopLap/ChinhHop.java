package dsa.chinhHopToHopToHopLap;

import java.util.Scanner;

public class ChinhHop {
	
	/*
	 * ct: 
	 * Akn = n! / (n-k)!
	 * chon k phan tu tu n phan tu, co xet den thu tu
	 */
	
	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		int n, k; 
		n = sc.nextInt();
		k = sc.nextInt();
		
		
		System.out.println(degree(n, k));
	}

	//Tim x sao cho N! chia het cho K6 x, x la so lon nhat
	static int degree(int n, int k) {
		int ans = 0;
		
		for (int i = k; i <= n; i += k) {
			int m = i;
			while(m % k == 0) {
				ans++;
				m /= k;
			}
		}
		
		return ans;
	}
	
	//legendre
	static int degree2(int n, int k) {
		int ans = 0;
		
		for (int i = k; i <= n; i *= k) {
			ans += n / i;
		}
		
		return ans;
	}
}
