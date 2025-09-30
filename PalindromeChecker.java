package tptyAITS;
public class PalindromeChecker {

    // Recursive method to reverse a string
    public static String reverse(String str) {
        // Base case: empty or single character string
        if (str == null || str.length() <= 1) {
            return str;
        }
        // Recursive case: reverse the substring and append the first character to the end
        return reverse(str.substring(1)) + str.charAt(0);
    }

    // Method to check if a string is a palindrome
    public static boolean isPalindrome(String str) {
        String reversed = reverse(str);
        return str.equals(reversed);
    }

    // Main method to test
    public static void main(String[] args) {
        String input = "hello";
        System.out.println("Original: " + input);
        System.out.println("Reversed: " + reverse(input));
        System.out.println("Is Palindrome? " + isPalindrome(input));
       
    }
}