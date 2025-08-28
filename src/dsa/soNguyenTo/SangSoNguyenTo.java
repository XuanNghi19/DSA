package dsa.soNguyenTo;

import java.util.Arrays;

public class SangSoNguyenTo {

	static final int maxn = 10000000;
	static boolean[] nt = new boolean[maxn + 1];
	
	public static void main(String[] args) {
		sang();
		
		for (int i = 0; i < 1000; i++) {
			if(nt[i]) System.out.println(i + ": " + nt[i]);
		}

	}
		
	static void sang() {
		Arrays.fill(nt, true);
		nt[0] = nt[1] = false;
		
		for(int i = 2; i <= Math.sqrt(maxn); i++) {
			// loai cac boi cua so nt i
			if(nt[i]) {
				for(int j = i * i; j <= maxn; j += i) {
					nt[j] = false;
				}
			}
		}
	}
	
}
