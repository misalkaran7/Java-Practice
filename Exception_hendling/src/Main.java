import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		
		try {
			Scanner scanner = new Scanner(System.in);
		
			System.out.println("Enter a whole no. to divide: ");
			int x = scanner.nextInt();
		
			System.out.println("Enter a whole no. to divide by: ");
			int y = scanner.nextInt();
		
			int z = x/y;
		
			System.out.println("result: "+z);
		}
		catch(ArithmeticException e) {
			System.out.println("You cant divide by zero dumb guy!");			
		}
		catch(InputMismatchException e) {
			System.out.println("Please enter a fing number");
		}
		catch(Exception e) {
			System.out.println("Some went wrong");
		}
		finally {
			System.out.println("This will always print");
		}
	}
}
