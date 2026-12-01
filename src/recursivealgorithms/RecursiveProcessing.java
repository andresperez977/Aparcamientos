
package recursivealgorithms;

import java.util.ArrayList;

public class RecursiveProcessing {

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5};
        ArrayList<Object> objs = new ArrayList<>(5);
        objs.add(null);

        System.out.println(nums[0]);
        System.out.println(objs.get(0));

        // Llamamos al método recursivo
        increment(nums, 0);

        // Mostramos el array después de incrementarlo
        for (int i = 0; i < nums.length; i++) {
            System.out.println(nums[i]);
        }
    }

    private static void increment(int[] nums, int i) {

        // Condición para terminar la recursividad
        if (i == nums.length) {
            return;
        }

        // Sumamos 1 al número actual
        nums[i]++;

        // Llamamos al método para la siguiente posición
        increment(nums, i + 1);
    }
}
