package practicesession1;

public class MaxAndMinSearch {

	public static void main(String[] args) {
		int[] a = { 1, 4, 28, 6, 5, 100, 38,2};
		int temp2 = 0;
		for(int i = 0; i<=a.length - 1;i++) {
			int  temp = a[i];
			for(int j=0;j<= a.length-1;j++) {
			if(temp<a[j]) {
				temp2 = temp;
				break;
			}
		}
		}
		System.out.println("Minimum Value:" + temp2);
	}

}
