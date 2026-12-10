package sum;

import java.util.Arrays;
import java.util.concurrent.ForkJoinPool;


public class ForkJoinSum {
	
	public static void main(String[] args) {
		
		//Creamos el array con números aleatorios
		int[] nums = new int[10_000_000];
		
		Arrays.fill(nums, 1);
		
		ForkJoinPool pool = ForkJoinPool.commonPool();
		
		long result = pool.invoke(new SumTask(nums, 0, nums.length));
		
		 System.out.println("Total sum of the array is: " + result);
		
	}

}
