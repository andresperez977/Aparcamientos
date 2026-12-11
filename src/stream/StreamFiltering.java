package stream;

import java.util.Arrays;

public class StreamFiltering {
public static void main(String[] args) {

	int[] nums = new int [10_000_000];
	
	Arrays.fill(nums, 3);
	
	int total = Arrays.stream(nums).parallel().
	filter(num -> num % 2 == 0).sum();
	System.out.println(total);
}
}
