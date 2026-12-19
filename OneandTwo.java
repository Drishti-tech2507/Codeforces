import java.util.Scanner;

public class OneandTwo {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int t = scanner.nextInt(); // Number of test cases
		while (t-- > 0) {
			long n = scanner.nextLong(); // Number of elements in the sequence
			long[] a = new long[(int) n]; // Array to store the sequence
			for (int i = 0; i < n; i++) {
				a[i] = scanner.nextLong(); // Reading the sequence elements
			}
			// Inputs are now stored in array 'a'

			long totalNumberOfTwos = 0; // Total count of '2's in the sequence
			long currentNumberOfTwos = 0; // Count of '2's in the prefix

			// Calculate the total number of '2's in the sequence
			for (int i = 0; i < n; i++) {
				if (a[i] == 2) {
					totalNumberOfTwos++; // Increment the total count of '2's
				}
			}

			long ans = -1; // Variable to store the answer (smallest k)

			// Check for the smallest k where the condition is satisfied
			for (int i = 0; i < n; i++) {
				if (a[i] == 2) {
					currentNumberOfTwos++; // Increment the prefix count of '2's
				}

				// Check if the number of '2's in the prefix equals the number of '2's in the suffix
				if (currentNumberOfTwos == (totalNumberOfTwos - currentNumberOfTwos)) {
					ans = i + 1; // Set the answer to the current index + 1 (1-based index)
					break; // Exit the loop as we found the smallest k
				}
			}

			System.out.println(ans); // Output the result for the current test case
		}
		scanner.close();
	}
}

// Time Complexity (TC): O(n) = O(1000)
// Space Complexity (SC): O(n) = O(1000)