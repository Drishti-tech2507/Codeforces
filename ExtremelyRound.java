import java.util.*;

public class ExtremelyRound {
	// Function to check if a number is extremely round
	static boolean check(long x) {
		long countOfDigits = 0; // To count total digits in x
		long countOfZeroes = 0; // To count number of zeroes in x
		while (x > 0) { // Loop through each digit of x
			if (x % 10 == 0) // Check if the current digit is zero
				countOfZeroes++; // Increment zero count
			countOfDigits++; // Increment digit count
			x /= 10; // Remove the last digit from x
		}
		// Return true if all digits except one are zero
		return countOfZeroes == countOfDigits - 1;
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		// Precomputing all the extremely round numbers up to 999999
		List<Long> roundNumbers = new ArrayList<>();
		for (long i = 1; i <= 999999; i++) { // Loop through all numbers from 1 to 999999
			if (check(i)) // Check if the number is extremely round
				roundNumbers.add(i); // Store it in the list
		}

		int t = scanner.nextInt(); // Number of test cases
		while (t-- > 0) { // Process each test case
			long n = scanner.nextLong(); // Upper limit for current test case

			long answer = 0; // To store the count of extremely round numbers <= n
			for (long roundNumber : roundNumbers) { // Iterate through precomputed round numbers
				if (roundNumber <= n) // Check if the round number is within the limit
					answer++; // Increment the count
				else
					break; // Stop if the round number exceeds n
			}
			System.out.println(answer); // Output the result for the current test case
		}
		scanner.close();
	}

	/*
	Time Complexity (TC):
	- Per test case: O(54)
	- Overall: O(999999 * 6 + 54 * 10^4) ~ O(10^6)

	Space Complexity (SC): O(54)
	*/
}