package DSA.Searching;

public class LinearSearch {
//time complexi -O(1) -best  O(n/2) -averagw O(n)-worst  //space - O(1)
    static int linearSearch(int[] input, int target) {

        for(int a = 0; a < input.length; a++) {
            if(input[a] == target) {
                return a;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {3, 2, 4, 1};

        System.out.println("Linear search for 2 = " + linearSearch(nums, 2));
        System.out.println("Linear search for 10 = " + linearSearch(nums, 10));
    }
}