public class Q23 {
    // Minimum subarray sum - O(N^2) time, O(1) space
    public static int minSubarraySum(int[] arr) {
        int min = Integer.MAX_VALUE; // not 0: all-positive arrays have min > 0
        for (int i = 0; i < arr.length; i++) {
            int running = 0;
            for (int j = i; j < arr.length; j++) {
                running += arr[j];          // extend by one element
                if (running < min) min = running;
            }
        }
        return min;
    }

    public static void main(String[] args) {
        System.out.println(minSubarraySum(new int[]{3, -4, 2, -3, 5}));   // -5
        System.out.println(minSubarraySum(new int[]{1, 2, 3}));           // 1
        System.out.println(minSubarraySum(new int[]{-1, -2, -3}));        // -6
        System.out.println(minSubarraySum(new int[]{5}));                 // 5
        System.out.println(minSubarraySum(new int[]{4, -1, -2, 1, -5, 3})); // -7
    }
}
