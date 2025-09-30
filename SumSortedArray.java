public class  hasSumSortedArray{

    public static boolean hasPairWithSum(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) {
                return true; // Pair found
            } else if (sum < target) {
                left++; // Need a larger sum
            } else {
                right--; // Need a smaller sum
            }
        }

        return false; // No pair found
    }

    // Example usage
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 6};
        int target1 = 10;
        System.out.println(hasPairWithSum(arr1, target1)); // true (4 + 6)

        int[] arr2 = {1, 2, 3, 9};
        int target2 = 8;
        System.out.println(hasPairWithSum(arr2, target2)); // false
    }
}