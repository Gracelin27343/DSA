package DSA.Searching;

public class BinarySearch {

    static int simpleBinarySearch(int[] input, int target) {
        int N = input.length;
        int left = 0;
        int right = N - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (input[mid] == target) {
                return mid;
            }
            else if (input[mid] < target) {
                left+=1;
            }
            else {
                right=mid-1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        // unsorted array
        // numbered array
        int[] nums = {3, 27, 4, 1,7,9,5,};

        System.out.println("binary search for 2 = " + simpleBinarySearch(nums, 3));
        System.out.println("binary search for 10 = " + simpleBinarySearch(nums, 10));
    }
}