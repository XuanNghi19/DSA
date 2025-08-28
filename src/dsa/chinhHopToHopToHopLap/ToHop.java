package dsa.chinhHopToHopToHopLap;

public class ToHop {

	/*
	 * chon k phan tu tu n phan tu, khong quan trong thu tu
	 */
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	long nCK(int n, int k) {
		long res = 1;
		k = Math.min(n, k); // giam so luong vong lap
		
		for (int i = 0; i < k; i++) {
			res *= (n - i);
			res /= (i + 1);
			
		}
		
		return res;
	}
	
}
