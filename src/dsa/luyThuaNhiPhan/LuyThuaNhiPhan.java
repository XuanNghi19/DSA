package dsa.luyThuaNhiPhan;

public class LuyThuaNhiPhan {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	//de quy: O(logn)
	static long binpow(long a, long b) {
		if(b == 0) return 1; // base case
		long x = binpow(a, b / 2);
		
		if(b % 2 == 1) return x * x * a; // a ^ (b / 2) : le
		else return x * x; // chan
	}
	
	static long binpow2(long a, long b) {
		long res = 1;
		
		while(b != 0) {
			if(b % 2 == 1) {
				res *= a;
			}
			
			b /= 2;
			a *= a;
		}
		
		return res;
	}
}
