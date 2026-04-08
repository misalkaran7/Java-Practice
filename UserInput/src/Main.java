import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("What is your Name?");
		String name = scanner.nextLine();
		
		System.out.println("What is your Age?");
		int age = scanner.nextInt();
		scanner.nextLine();
		System.out.println("Where do you go for gym?");
		String gym = scanner.nextLine();
		
		
		System.out.println("Hello, my name is " + name+ ". Im currently "+age+" years old. i go to "+gym+" for my fitness.");
	}
}
