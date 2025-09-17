package practicesession1;

public class SecondMinimumValue1 {

	public static void main(String[] args) {
		
		//int[] a = { -2,39, 10, 2, 4, 1};
		int[] a = { 1,1,1,1};
		int min1 = a[0];
		int min2 = Integer.MAX_VALUE;
		
		for(int i = 0; i< a.length; i++) {
			if(a[i]<min1) {
				min2 = min1;
				min1 = a[i];
			}
				else if(a[i]>min1 && a[i]<min2) {
					min2 = a[i];
					
				}
			}
		System.out.println("First Minimum Value:" +min1);
		if(min2 == Integer.MAX_VALUE) {
			System.out.println("Values in the array are same");
		}
		else {
			System.out.println("Second Minimum Value:" +min2);
		}
		
	}	

	}
