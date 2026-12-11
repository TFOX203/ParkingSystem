package sum;

import java.util.Arrays;

/**
 * Imperative programming
 * Functional programming
 * Declarative programming
 */
public class ParallelStreamSum {
	public static void main(String[] args) {
		//Creamos el array con números aleatorios
				int[] nums = new int[10_000_000];
				
				Arrays.fill(nums, 3);
				//process data sequentially
				int total = Arrays.stream(nums).sum();
				System.out.println(total);
				//parallel stream processes data in parallel
				//using fork/join framework in background
				total = Arrays.stream(nums).parallel().sum();
				System.out.println(total);
				//Arrays.stream(nums).filter(null).map(null).sum();
				
				
	}

}
