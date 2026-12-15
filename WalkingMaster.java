import java.util.Scanner;

public class WalkingMaster {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int t = scanner.nextInt(); // Read the number of test cases
		while (t-- > 0) {
			int source_x = scanner.nextInt();
			int source_y = scanner.nextInt();
			int destination_x = scanner.nextInt();
			int destination_y = scanner.nextInt();

			// Step 1
			// If the destination y is below the source y,
			// it is impossible to reach the destination.
			if (destination_y < source_y) {
				System.out.println(-1); // Output -1 indicating it's impossible
				continue; // Move to the next test case
			}

			// Step 2
			// Calculate the minimum number of moves required to match the y-coordinate
			// using operation type 1 (Move Up and Right).
			int moves = destination_y - source_y; // Calculate moves needed to match y-coordinate

			// Step 3
			// Adjust the source x-coordinate by the number of moves
			// since moving up and right also increases x.
			source_x += moves; // Update source x after moving up and right

			// Step 4
			// If the destination x is to the right of the updated source x,
			// it is impossible to reach the destination.
			if (source_x < destination_x) {
				System.out.println(-1); // Output -1 indicating it's impossible
				continue; // Move to the next test case
			}

			// If the destination x is to the left of the updated source x,
			// calculate the additional moves required using operation type 2 (Move Left).
			moves += (source_x - destination_x); // Add moves needed to match x-coordinate
			System.out.println(moves); // Output the total number of moves
		}
		scanner.close();
	}

	// Time Complexity (TC): O(1)
	// Space Complexity (SC): O(1)
}