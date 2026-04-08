import java.util.*;

public class Main {
	
	public static void main(String[] args) {
		
		ArrayList<ArrayList<String>> groceryList = new ArrayList();
		
		
		ArrayList<String> bakeryList = new ArrayList();
		bakeryList.add("pasta");
		bakeryList.add("cake");
		bakeryList.add("sandwich");
		
		ArrayList<String> produceList = new ArrayList();
		produceList.add("Shimlamirch");
		produceList.add("Kakdi");
		produceList.add("Gajar");
		
		ArrayList<String> drinkList = new ArrayList();
		drinkList.add("redBull");
		drinkList.add("Fanta");
		
		groceryList.add(produceList);
		groceryList.add(bakeryList);
		groceryList.add(drinkList);
		
		System.out.println(groceryList.get(1).get(2));		
	}

}
