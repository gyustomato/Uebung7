package h2;

import java.util.Arrays;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	public static int[] change(int[] a, int[] b, int start, int end) {
		if(end>start && Arrays.compare(a, b) != 0) {
			int[] newA = a;
			for(int i=0; i<newA.length; i++) {
				System.out.println(newA[i]+" ");
			}
			return newA;
		}
		
		if(end>start && a==b) {
			Arrays.sort(a);
			int[] sortedA = a;
			return sortedA;
		}
		
		if(end<= start) {
			int[] emptyA = {};
			return emptyA;
		}
		return a;
	}
}
