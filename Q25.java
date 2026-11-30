public class Q25 {
    // Pair closest to target in a sorted array - O(N) time, O(1) space (two pointers)
    public static int[] closestPair(int[] temps, int target) {
        int l = 0, r = temps.length - 1;
        int bestL = l, bestR = r;
        long bestDiff = Long.MAX_VALUE;
        while (l < r) {
            long sum = (long) temps[l] + temps[r];
            long diff = Math.abs(sum - target);
            if (diff < bestDiff) {                  // strict: first found wins ties
                bestDiff = diff;
                bestL = l;
                bestR = r;
            }
            if (sum == target) break;               // can't do better
            if (sum < target) l++;                  // need a bigger sum
            else r--;                               // need a smaller sum
        }
        return new int[]{temps[bestL], temps[bestR]};
    }

    static String tuple(int[] p) {
        return "(" + p[0] + ", " + p[1] + ")";
    }

    public static void main(String[] args) {
        System.out.println(tuple(closestPair(new int[]{10, 22, 28, 29, 30, 40}, 54))); // (22, 30)
        System.out.println(tuple(closestPair(new int[]{1, 3, 5, 9}, 8)));              // (3, 5)
        System.out.println(tuple(closestPair(new int[]{1, 2}, 100)));                  // (1, 2)
        System.out.println(tuple(closestPair(new int[]{-4, -1, 2, 6}, 3)));            // (-4, 6)
        System.out.println(tuple(closestPair(new int[]{10, 20, 30}, 5)));             // (10, 20)
    }
}
