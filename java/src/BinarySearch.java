public class BinarySearch {
    /**
     * Returns the first index whose value is not less than target.
     * The result is values.length when every value is smaller, so it is
     * always a valid insertion point that keeps the array sorted.
     */
    static int lowerBound(int[] values, int target) {
        int low = 0;
        int high = values.length;
        // half-open range [low, high): high starts past the end so an empty
        // array and a target larger than everything need no special case
        while (low < high) {
            // written this way because (low + high) / 2 overflows on large arrays
            int mid = low + (high - low) / 2;
            if (values[mid] < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    static boolean contains(int[] values, int target) {
        int index = lowerBound(values, target);
        return index < values.length && values[index] == target;
    }

    private static void check(boolean condition, String name) {
        if (!condition) {
            throw new IllegalStateException("check failed: " + name);
        }
    }

    public static void main(String[] args) {
        int[] values = {4, 11, 19, 23, 30, 42, 47, 56, 63, 71, 85, 90, 97};
        check(lowerBound(values, 4) == 0, "first element");
        check(lowerBound(values, 23) == 3, "present element");
        check(lowerBound(values, 24) == 4, "absent element");
        check(lowerBound(values, 100) == values.length, "past the end");
        check(lowerBound(new int[0], 1) == 0, "empty array");
        check(contains(values, 90), "contains present");
        check(!contains(values, 5), "contains absent");
        System.out.println("binary search checks passed");
    }
}
