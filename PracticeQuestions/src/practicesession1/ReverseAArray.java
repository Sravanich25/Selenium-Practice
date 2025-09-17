package practicesession1;

public class ReverseAArray {

	public static void main(String[] args) {
		
		int[] a = {10, 28, 30, 39, 49, 57};
		
		System.out.println("Initial String");
		for(int test: a) {
		System.out.print(test + " ");
		}
		
		System.out.println();
		
		for(int i = 0; i<a.length/2; i++) {
			int temp = a[i];
			a[i]=a[a.length - 1 - i];
			a[a.length - 1 - i] = temp;
		}
		
		System.out.println("Reversed String");
		
		for(int num : a) {
			System.out.print(num + " ");
			
		}

	}

}
