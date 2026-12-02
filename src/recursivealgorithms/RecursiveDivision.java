package recursivealgorithms;

public class RecursiveDivision {
	public static void main(String[] args) {
		String[] products = new String[1000];
		for (int i = 0; i < products.length; i++) {
			
		}
		recursiveDivision(products,0,products.length);
	}

	private static void recursiveDivision(String[] products, int left, int right) {
		System.out.println("the range of the sub array is :" + left + "" + right);
		
		recursiveDivision(products, left,right);
		recursiveDivision(products, left,right);
		
		
		
	}

}
