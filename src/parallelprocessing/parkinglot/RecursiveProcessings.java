package parallelprocessing.parkinglot;


import java.util.ArrayList;


public class RecursiveProcessings {
	
	public static void main(String[] args) {
		int[] nums = {1, 2, 3, 4, 5};
		ArrayList<Object> objs = new ArrayList<>(5);
		objs.add(null);
		System.out.println(nums[0]);
		System.out.println(objs.get(0));
		
		System.out.println(nums[0]);
		System.out.println(nums[1]);
		System.out.println(nums[2]);
		System.out.println(nums[3]);
		System.out.println(nums[4]);
		
		for (int i = 1; i < nums.length + 1; i++) {
			//nums[i - i] = nums[i - 1 + 1]; 
			System.out.println("Values from loop: " + nums[i - 1]);
		}
		increment(1);
		
	}

	private static void increment(int i) {
		
		
	}

}
