package practicesession1;

public class DisplaySystemTime {
	
	public static void main(String[] args) {
		
		System.out.format("\nCurrent Date Time: %tc%n\n", System.currentTimeMillis());
		
//		//%tc
//		It's a format specifier used in printf or format to print a full date and time 
//		in the default locale and time zone.
//    It automatically converts the milliseconds to a readable date/time.
		
// %n adds a new line (platform-independent way).
		
	}

}
