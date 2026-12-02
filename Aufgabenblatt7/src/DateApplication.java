/*
 * @author: Erik Hagmüller
 */
public class DateApplication {
	/**this class tests if a object of type Date does the right thing.*/
	public static void main(String[] args) {
		// generate new date() object
		Date date1 = new Date(17, 11, 2023);
		Date date2 = new Date(29, 02, 2024);
		Date date3 = new Date(20, 20, 2020);
		Date date4 = new Date(29, 02, 1900);
		Date date5 = new Date(31, 12, 1999);
		// own birthday
		Date date6 = new Date(17, 12, 2004);
		
		// print the dates
		System.out.println(date1.toString());
		System.out.println(date2.toString());
		System.out.println(date3.toString());
		System.out.println(date4.toString());
		System.out.println(date5.toString());
		System.out.println(date6.toString());
		
		Date copy = new Date(date5);
		System.out.println(date5.isEqual(copy));
		
		Date newYearsDay = copy.nextDay();
		System.out.println(newYearsDay);
	}

}
