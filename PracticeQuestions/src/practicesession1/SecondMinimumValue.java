package practicesession1;

public class SecondMinimumValue {

	public static void main(String[] args) {

		int[] a = {1,3,10, 4, 2, 8, 6};
		int min = a[0];
		int min2 = a[0];
		int minIndex = 0;
		for(int i = 0; i< a.length;i++) {
			if(a[i]<min) {
				min = a[i];
				minIndex = i;
			}
		}
		System.out.println("First minimum value: " +min);
		System.out.println(minIndex);
		
	   for(int i=0; i<a.length; i++) {
		   if(a[i]!=min && a[i]<min2) {
			   if(a[i]<min2) {
					min2 = a[i];
		   }
		
	}
	}
	   System.out.println("Second minimum value: " +min2); 
}
}
