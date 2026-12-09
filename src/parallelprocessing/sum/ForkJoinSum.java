package parallelprocessing.sum;

import java.util.Arrays;
import java.util.concurrent.ForkJoinPool;

public class ForkJoinSum {
public static void main(String[] args) {
	
	int[] array = new int[10_000_000];
	Arrays.fill(array, 1);
	ForkJoinPool pool = ForkJoinPool.commonPool();
	
	int[] nums = null;
	long result = pool.invoke(new SumTask(nums, 0, nums.length));
	
	System.out.println("total sum of the array" + result);
	
}
}
