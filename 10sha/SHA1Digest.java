import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Scanner;

public class SHA1Digest {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text to hash with SHA-1: ");
        String input = sc.nextLine();

        // 1. Obtain SHA-1 MessageDigest instance
        MessageDigest md = MessageDigest.getInstance("SHA-1");

        // 2. Compute the 160-bit (20-byte) hash
        byte[] hashBytes = md.digest(input.getBytes(StandardCharsets.UTF_8));

        // 3. Convert byte array to standard 40-character hexadecimal string
        StringBuilder hexString = new StringBuilder();
        for (byte b : hashBytes) {
            hexString.append(String.format("%02x", b));
        }

        System.out.println("SHA-1 Message Digest: " + hexString.toString());
        sc.close();
    }
}
