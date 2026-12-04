package recursivealgorithms;

public class RecursiveDivision {

   static String[] products = new String[1000];

   public static void main(String[] args) {
       for (int i = 0; i < products.length; i++) {

       }

       recursiveDivision(products, 0, products.length);

   }

   private static void recursiveDivision(String[] products, int left, int right) {
       System.out.println("the range of the sub array is : " + left + " " + right);

       if (right - left <= 125) {
           return;
       }

       int mid = (left + right) / 2;

       recursiveDivision(products, left, mid);
       recursiveDivision(products, mid, right);

   }

}