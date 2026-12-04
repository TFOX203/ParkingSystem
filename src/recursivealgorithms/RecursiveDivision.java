package recursivealgorithms;

public class RecursiveDivision {

   //create an array with size of 1000 elements
   static String[] products = new String[1000];

   public static void main(String[] args) {
       for (int i = 0; i < products.length; i++) {
           products[i] = "product " + i;
       }

       //create the recursive function to handle the data set recursively
       recursiveDivision(products, 0, products.length);

   }

   private static void recursiveDivision(String[] products, int left, int right) {
       System.out.println("the range of the sub array is : " + left + " " + right);

       //si el subarray tiene 100 elementos o menos ya no se divide mas
       if (right - left <= 100) {
           return;
       }

       int mid = (left + right) / 2;

       //recursively process the left part of the rest of the array with range specified with "left" and "right" index
       recursiveDivision(products, left, mid);
       //recursively process the right half part of the rest of the array with range specified with "left" and "right" index
       recursiveDivision(products, mid, right);

   }


}
