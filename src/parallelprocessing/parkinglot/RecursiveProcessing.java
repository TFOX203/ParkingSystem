package parallelprocessing.parkinglot;

import java.util.ArrayList;
import java.util.Arrays;

public class RecursiveProcessing {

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
            ++nums[i - 1];
            System.out.println("values from loop " + nums[i - 1]);
        }

        increment(nums, 1);

        System.out.println(Arrays.toString(nums)); // [3, 4, 5, 6, 7]
    }

    private static void increment(int[] nums, int i) {
        // Caso base: ya hemos pasado por todas las posiciones
        if (i > nums.length) {
            return;
        }
        // Procesamos la posición actual (i empieza en 1, como en el bucle)
        ++nums[i - 1];
        System.out.println("values from recursion " + nums[i - 1]);

        // Llamada recursiva con la siguiente posición
        increment(nums, i + 1);
    }
}