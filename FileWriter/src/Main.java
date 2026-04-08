import java.io.FileWriter;
import java.io.IOException;

public class Main {
	public static void main(String[] args) {
		
		try {
			FileWriter writer = new FileWriter("poem.txt");
			writer.write("hello ma nga");
			writer.append("\n(A sntnce by me)");
			writer.close();
		}
		catch(IOException e) {
			e.printStackTrace();
		}
	}
}
