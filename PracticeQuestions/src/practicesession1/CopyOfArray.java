package practicesession1;

public class CopyOfArray {

	public static void main(String[] args) {
		
		int[] a= { 10, 20, 30, 40, 50};
		int[] b = new int[a.length];
		
		for(int i = 0; i<=a.length - 1; i++) {
			b[i]=a[i];
		//System.out.println(b[i]);
		}
		
		for(int num: b) {
	    System.out.println(num);		
		}
		
		

	}

}
