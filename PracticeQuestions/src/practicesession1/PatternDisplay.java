package practicesession1;

public class PatternDisplay {

	public void printPattern(int n) {
		
		
		int i,j;
		
           for (i = n; i >= 1; i--) {
            // inner loop to handle number of columns
            for (j = 1; j <= i; j++) {
             // printing column values 
             // upto the row value
                System.out.print(j + " ");
            }

            // print new line for each row
            System.out.println();
        }
    }
		
		
		
		
//		for(i=1;i<=n;i++)
//		{
//			for(j=n;j>=i;j--) 
//			{
//				System.out.print(j);
//			}
//			System.out.println();
//		}
//	}
	
	public static void main(String[] args) {
		PatternDisplay p = new PatternDisplay();
		p.printPattern(6);
		
	}
}
