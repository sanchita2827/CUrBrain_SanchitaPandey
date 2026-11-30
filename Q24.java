public class Q24 {
    // Shortest subarray with sum >= target - O(N^2) time, O(1) space
    public static int shortestSubarray(int[] arr, int target) {
        int best = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            int running = 0;
            for (int j = i; j < arr.length; j++) {
                running += arr[j];
                if (running >= target) {            // equal also qualifies
                    best = Math.min(best, j - i + 1);
                    break;                          // longer ends only get worse
                }
            }
        }
        return best == Integer.MAX_VALUE ? 0 : best;
    }

    public static void main(String[] args) {
        System.out.println(shortestSubarray(new int[]{2, 3, 1, 2, 4, 3}, 7)); // 2
        System.out.println(shortestSubarray(new int[]{1, 1, 1}, 10));         // 0
        System.out.println(shortestSubarray(new int[]{5}, 5));                // 1
        System.out.println(shortestSubarray(new int[]{1, 2, 3, 4, 5}, 11));   // 3
        System.out.println(shortestSubarray(new int[]{}, 3));                 // 0
    }
}
