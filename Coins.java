import java.util.Scanner;

public class Coins {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int t = scanner.nextInt(); // Read the number of test cases
		while (t-- > 0) { // Loop through each test case
			long n = scanner.nextLong(); // Read the value of n
			long k = scanner.nextLong(); // Read the value of k
			// Check if n is even or if (n - k) is even
			// If either condition is true, it is possible to represent n using the coins
			if (n % 2 == 0 || (n - k) % 2 == 0) { // we took y = 0 or y = 1
				System.out.println("YES"); // Output "YES" if it is possible to represent n
			} else {
				System.out.println("NO"); // Output "NO" if it is not possible to represent n
			}
		}
		scanner.close(); // Close the scanner
	}

	// Time Complexity (TC): O(1)
	// Space Complexity (SC): O(1)
}