package twoDArrays;

public class Main {
	public static void main(String[] args) {
		String [][] cars = new String[3][3];
		
		cars[0][0] = "Jeep";
		cars[0][1] = "Yamaha";
		cars[0][2] = "Honda";
		cars[1][0] = "Ronin";
		cars[1][1] = "Thar";
		cars[1][2] = "Ford";
		cars[2][0] = "Activa";
		cars[2][1] = "Vespa";
		cars[2][2] = "Jupiter";
		
		for (int i =0; i<cars.length; i++) {
			System.out.println();
			for(int j=0; j<cars[i].length; j++) {
				System.out.print(cars[i][j]+" ");
			}
		}
		
	}
}
