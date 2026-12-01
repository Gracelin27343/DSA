package DSA.Searching;

public class UpperBound {
    static int upperBound(int[] arr, int target) {
        int left = 0;
        int right = arr.length;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }

    public static void main(String[] args) {
        // unsorted array
        // numbered array
        int[] nums = {1, 2, 2, 2, 4, 7};

        System.out.println("Lower bound search for 2 = " + upperBound(nums, 2));
    }
}
