package practicesession1;

public class UniqueThreeDigitNumbers {
	
	public static void main(String[] args) {
		
		int count = 0;
		
		for(int i =1;i<=4;i++) {
			for(int j=1;j<=4;j++) {
				for(int k=1;k<=4;k++) {
					if(k!=i && i!=j && j!=k) {
						count ++;
						System.out.println("Unique Three Digit Number is:" +i+j+k);
						}
				}
			}
		}
		System.out.println("Total number of Unique Three Digit Numbers are: " +count);
	}

}
