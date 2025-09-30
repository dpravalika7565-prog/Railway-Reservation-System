package tptyAITS;

public class ArrEven {
	 public static void main(String[] args) {
	        int[] arr = {1, 22, 456, 7890, 12345, 100000};
	        System.out.println("Numbers with even number of digits:");

	        for (int num : arr) {
	            int digitCount = countDigits(num); // ✅ Corrected variable name
	            if (digitCount % 2 == 0) {         // ✅ Fixed syntax: no space in variable name
	                System.out.println(num + " (" + digitCount + " digits)");
	            }
	        }
	    }

	    public static int countDigits(int num) {
	        if (num < 0) {
	            num = -num;
	        }
	        if (num == 0) return 1;

	        int count = 0;
	        while (num > 0) {
	            count++;
	            num = num / 10;
	        }
	        return count;
	    }
	}

