import java.util.Scanner;

public class UniversalHillCipher {

    // Helper: Ensure positive modulo 26
    static int mod26(int val) {
        return ((val % 26) + 26) % 26;
    }

    // Helper: Modular multiplicative inverse of a under mod 26
    static int modInverse(int a) {
        a = mod26(a);
        for (int x = 1; x < 26; x++) {
            if ((a * x) % 26 == 1) return x;
        }
        return -1; // -1 means no inverse exists (invalid key matrix)
    }

    // Helper: Extract (n-1)x(n-1) submatrix by skipping row p and col q
    static int[][] getMinor(int[][] matrix, int p, int q, int n) {
        int[][] minor = new int[n - 1][n - 1];
        int r = 0;
        for (int i = 0; i < n; i++) {
            if (i == p) continue;
            int c = 0;
            for (int j = 0; j < n; j++) {
                if (j == q) continue;
                minor[r][c++] = matrix[i][j];
            }
            r++;
        }
        return minor;
    }

    // Recursive Determinant calculation mod 26
    static int determinant(int[][] matrix, int n) {
        if (n == 1) return mod26(matrix[0][0]);
        if (n == 2) return mod26(matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0]);

        int det = 0;
        int sign = 1;
        for (int col = 0; col < n; col++) {
            int[][] minor = getMinor(matrix, 0, col, n);
            det = mod26(det + sign * matrix[0][col] * determinant(minor, n - 1));
            sign = -sign;
        }
        return det;
    }

    // Automatic Inverse Matrix calculation mod 26
    static int[][] invertMatrix(int[][] matrix, int n) {
        int det = determinant(matrix, n);
        int detInv = modInverse(det);
        if (detInv == -1) return null; // Matrix is not invertible mod 26

        int[][] inv = new int[n][n];
        if (n == 1) {
            inv[0][0] = detInv;
            return inv;
        }

        // Compute Adjugate (transposed cofactor matrix) * detInv mod 26
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int[][] minor = getMinor(matrix, i, j, n);
                int sign = ((i + j) % 2 == 0) ? 1 : -1;
                int cofactor = sign * determinant(minor, n - 1);
                // Notice [j][i] instead of [i][j] automatically transposes it!
                inv[j][i] = mod26(cofactor * detInv);
            }
        }
        return inv;
    }

    // Universal Matrix-Vector Multiplication for ANY block size n
    static String processText(String text, int[][] matrix, int n) {
        text = text.toUpperCase().replaceAll("[^A-Z]", "");
        // Pad with 'X' until length is a multiple of n
        while (text.length() % n != 0) {
            text += "X";
        }

        StringBuilder result = new StringBuilder();
        int[] block = new int[n]; // Replaces fixed p1, p2!

        for (int i = 0; i < text.length(); i += n) {
            // Fill current block of n letters
            for (int k = 0; k < n; k++) {
                block[k] = text.charAt(i + k) - 'A';
            }

            // Multiply n x n matrix by n x 1 block
            for (int row = 0; row < n; row++) {
                int sum = 0;
                for (int col = 0; col < n; col++) {
                    sum += matrix[row][col] * block[col];
                }
                result.append((char) (mod26(sum) + 'A'));
            }
        }
        return result.toString();
    }

    static void printMatrix(int[][] matrix, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%3d ", matrix[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter matrix size n (e.g., 2 or 3): ");
        int n = sc.nextInt();

        int[][] key = new int[n][n];
        System.out.println("Enter " + (n * n) + " numbers for the " + n + "x" + n + " key matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                key[i][j] = sc.nextInt();
            }
        }
        sc.nextLine(); // Clear newline buffer

        // Calculate inverse matrix automatically
        int[][] invKey = invertMatrix(key, n);
        if (invKey == null) {
            System.out.println("Error: This key matrix is NOT invertible mod 26 (determinant shares a factor with 26).");
            sc.close();
            return;
        }

        System.out.println("\nCalculated Inverse Key Matrix (mod 26):");
        printMatrix(invKey, n);

        System.out.print("\nEnter plaintext message: ");
        String msg = sc.nextLine();

        String encrypted = processText(msg, key, n);
        String decrypted = processText(encrypted, invKey, n);

        System.out.println("Encrypted: " + encrypted);
        System.out.println("Decrypted: " + decrypted);
        sc.close();
    }
}
