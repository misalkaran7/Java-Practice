package foreach_Loop;

import java.util.ArrayList;

public class Main {
	public static void main(String[] args) {
		
		//for-each = traversing technique to iterate through the elemnts in an array
		//less steps, more readable
		//less flexible
		
//		String[] animals = {"cat", "dog", "pig"};
		ArrayList<String> animals = new ArrayList<String>();
		
		animals.add("cat");
		animals.add("pig");
		animals.add("rat");
		animals.add("dog");
		
		
		for(String i : animals) {
			System.out.println(i);
		}
	}
}
