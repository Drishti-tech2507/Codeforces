import java.util.*;

public class Mocha {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int t = scanner.nextInt(); // Number of test cases
		while (t-- > 0) {
			int n = scanner.nextInt(); // Length of the array
			long[] a = new long[n]; // Array to store the elements
			for (int i = 0; i < n; i++) {
				a[i] = scanner.nextLong(); // Input elements into the array
			}

			boolean isBeautiful = false; // Flag to check if a beautiful array can be formed
			for (int i = 0; i < n; i++) {
				for (int j = i + 1; j < n; j++) {
					// Check if the gcd of any pair of elements is less than or equal to 2
					if (gcd(a[i], a[j]) <= 2) {
						isBeautiful = true; // Set flag to true if condition is met
					}
				}
			}

			// If no such pair is found, isBeautiful remains false
			// If isBeautiful is false, print "NO", else print "YES"
			if (!isBeautiful) {
				System.out.println("NO");
			} else {
				System.out.println("YES");
			}
		}
		scanner.close();
	}

	// Function to calculate gcd of two numbers
	private static long gcd(long a, long b) {
		while (b != 0) {
			long temp = b;
			b = a % b;
			a = temp;
		}
		return a;
	}
}

// Time Complexity (TC): O(n^2 * log2(min(a[i], a[j]))) = O(10^4 * 20) = O(2 * 10^5)
// Space Complexity (SC): O(n) = O(100)