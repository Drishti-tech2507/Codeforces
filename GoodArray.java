import java.util.Scanner;

public class GoodArray {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int t = scanner.nextInt(); // Number of test cases
		while (t-- > 0) {
			long n = scanner.nextLong(); // Size of the array for the current test case
			long[] a = new long[(int) n]; // Array to store the elements
			for (int i = 0; i < n; i++) {
				a[i] = scanner.nextLong(); // Input elements into the array
			}
			// Input complete

			long operationsCount = 0; // Initialize the count of operations to 0

			for (int i = 0; i < n - 1; i++) {
				// Check if the current element and the next element have the same parity
				if ((a[i] % 2) == (a[i + 1] % 2)) {
					operationsCount++; // Increment the operations count if they have the same parity
				}
			}
			System.out.println(operationsCount); // Output the number of operations required
		}
		scanner.close();
	}
}

// Time Complexity (TC): O(n) = O(100)
// Space Complexity (SC): O(n) = O(100)