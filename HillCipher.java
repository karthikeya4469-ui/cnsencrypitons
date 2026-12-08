import java.util.Scanner;

public class HillCipher {
    // Invertible 2x2 Key Matrix modulo 26 (Determinant = 3*5 - 3*2 = 9, gcd(9,26) = 1)
    private static final int[][] KEY_MATRIX = {{3, 3}, {2, 5}};
    // Modular inverse of KEY_MATRIX mod 26
    private static final int[][] INV_MATRIX = {{15, 17}, {20, 9}};

    private static String process(String text, int[][] matrix) {
        // Remove non-alphabetic characters and convert to uppercase
        text = text.toUpperCase().replaceAll("[^A-Z]", "");
        // Pad with 'X' if length is odd
        if (text.length() % 2 != 0) {
            text += "X";
        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i += 2) {
            int p1 = text.charAt(i) - 'A';
            int p2 = text.charAt(i + 1) - 'A';

            int c1 = (matrix[0][0] * p1 + matrix[0][1] * p2) % 26;
            int c2 = (matrix[1][0] * p1 + matrix[1][1] * p2) % 26;

            result.append((char) (c1 + 'A'));
            result.append((char) (c2 + 'A'));
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter message (letters only): ");
        String msg = sc.nextLine();

        String encrypted = process(msg, KEY_MATRIX);
        String decrypted = process(encrypted, INV_MATRIX);

        System.out.println("Encrypted: " + encrypted);
        System.out.println("Decrypted: " + decrypted);
        sc.close();
    }
}
