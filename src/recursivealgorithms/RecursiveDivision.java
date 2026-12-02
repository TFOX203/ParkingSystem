package recursivealgorithms;



public class RecursiveDivision {
	
	//create an array with size of 1000 elements
	static String[] products = new String[1000];
	
	public static void main(String[] args) {
		for (int i = 0; i < products.length; i++) {
			
		}
		
		//create the recursive function to handle the data set recursively
		recursiveDivision(products, 0, products.length);
	}

	private static void recursiveDivision(String[] products, int left,int right) {
		System.out.println("the range of the sub array is : " + left + "" + right);
		
		recursiveDivision(products, left, right);
		recursiveDivision(products, left, right);
	}

}
