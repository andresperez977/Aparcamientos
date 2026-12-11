package parallelprocessing.sum;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ParallelStreamSum {
public static void main(String[] args) {
	
	int[] nums = new int [10_000_000];
	
	Arrays.fill(nums, 3);
	
	
	int  total = Arrays.stream(nums).sum();
	System.out.println(total);
	
	Arrays.stream(nums).filter(null).map(null).sum();
	System.out.println(total);
}
}