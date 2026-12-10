import java.util.Scanner;

public class GrasshopperonaLine {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int t = scanner.nextInt(); // Read the number of test cases
		while (t-- > 0) {
			long x = scanner.nextLong(); // Read the endpoint x
			long k = scanner.nextLong(); // Read the constraint k

			// Check if x is divisible by k
			if (x % k == 0) {
				System.out.println(2); // Output the number of moves
				System.out.println(1 + " " + (x - 1)); // Output the two moves: 1 and x-1
			} else {
				System.out.println(1); // Output the number of moves
				System.out.println(x); // Output the move: x
			}
		}
		scanner.close();
	}
}

// Time Complexity (TC): O(1)
// Space Complexity (SC): O(1)