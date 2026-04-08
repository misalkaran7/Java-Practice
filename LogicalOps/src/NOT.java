import java.util.Scanner;

public class NOT {

	public static void main(String[] args) {
	
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Your are playing a game! Press q or Q to quit");
		String response = scanner.next();
		
		if(!response.equals("q") && !response.equals("Q")) {
			System.out.println("Your quit the game");
		}
		else {
			System.out.println("You are still playing the game *dhishoom*");
		}
	}
}
