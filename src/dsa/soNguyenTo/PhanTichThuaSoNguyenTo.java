package dsa.soNguyenTo;

public class PhanTichThuaSoNguyenTo {

	public static void main(String[] args) {
		pt(1020);

	}
	
	static void pt(int n) {
		for(int i = 2; i <= Math.sqrt(n); i ++) {
			while(n % i == 0) {
				System.out.println(i);
				n /= i;
			}
		}
		
		if(n > 1) System.out.println(n);
	}
	 
	/* ung dung tu no co the xem co bao nhieu uoc
	 * n = P1^e1 + P2^e2 + ... + Pk^ek
	 * d(n) = (e1 + 1)(e2 + 1)...(ek +1)
	 * vd: 80 = 2^4*5^1 => d(80) = 10 uoc
	 * 
	 * tich cac uoc cua n: m(n) = n^(d(n)/2)
	 */
}
 