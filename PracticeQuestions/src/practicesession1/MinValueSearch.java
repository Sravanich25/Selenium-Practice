package practicesession1;

public class MinValueSearch {

	public static void main(String[] args) {

		int[] a = {-3, 1, 12, 18, 10, 28, -2, 17};
		int min = a[0];
		for(int i = 0; i< a.length; i++) {
		if(a[i]<min) {
			min = a[i];
			}
		}
			System.out.println("Minimum Value is: " +min);
		}

	}
