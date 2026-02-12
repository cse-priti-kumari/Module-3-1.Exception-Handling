/**
 * 
 */
package java_core_module_3_exception_handling;

import java.util.ArrayList;
import java.util.Scanner;
/**
 * 
 */
public interface JavaApplication {
	public static void execution() {
//		Object o = new A();
//		try {
//			B b = (B) o;
//			System.out.println("TypeCasting Done Successfully!");
//		}
//		catch(ClassCastException classCastException) {
//			System.err.println("Non Related Entity TypeCasting!");
//		}
		
		
//		try {
//			ArrayList<Integer> al = new ArrayList<Integer>();
//			for(int i =1;i<=5;i++) {
//				al.add(i);
//			}
//			for(int i=0; i <= al.size();i++) {
//				System.out.println(al.get(i));
//			}
//			Integer[] integers = new Integer[5];
//			for(int i = 0;i< integers.length;i++) {
//				integers[i] = i+1;
//			}
//			for(int i=0;i<integers.length;i++) {
//				System.out.println(integers[i]);
//			}
//			String s = "09AZaz*+";
//			for(int i =0 ;i<s.length();i++) {
//				System.out.println(s.charAt(i))
//			}
//		}
//		catch(Throwable throwable) {
//			throwable.printStackTrace();
//			System.out.println("Exception Handled!");
//		}
		
		Scanner scanner = new Scanner(System.in);
		try {
			System.out.println("Enter the Id");
			int id = scanner.nextInt();
			System.out.println("Id : "+id);
			System.out.println("Enter the Contact Number");
			long contactNumber = scanner.nextLong();
			System.out.println("Contact Number : "+contactNumber);
		}
		catch(Throwable throwable) {
			System.out.println("Invalid! Please Try Again!");
		}
		finally {
			scanner.close();
			System.out.println("Resource Closed!");
		}
	}
}
