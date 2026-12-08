import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class GeneralSubstitutionCipher {
    private static final String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    // Validates that the key is a true 26-letter bijection (no duplicates, all A-Z)
    public static boolean isValidKey(String key) {
        if (key == null || key.length() != 26) return false;
        Set<Character> uniqueChars = new HashSet<>();
        for (char c : key.toCharArray()) {
            if (c < 'A' || c > 'Z' || !uniqueChars.add(c)) {
                return false;
            }
        }
        return true;
    }

    // General Encryption: applies mapping pi(x)
    public static String encrypt(String plaintext, String key) {
        return substitute(plaintext, ALPHABET, key);
    }

    // General Decryption: applies inverse mapping pi^-1(x)
    public static String decrypt(String ciphertext, String key) {
        return substitute(ciphertext, key, ALPHABET);
    }

    // Core substitution engine
    private static String substitute(String text, String domain, String codomain) {
        StringBuilder output = new StringBuilder();
        for (char c : text.toCharArray()) {
            boolean isLower = Character.isLowerCase(c);
            char upper = Character.toUpperCase(c);
            int index = domain.indexOf(upper);

            if (index != -1) {
                char mapped = codomain.charAt(index);
                output.append(isLower ? Character.toLowerCase(mapped) : mapped);
            } else {
                output.append(c); // Preserves spaces, digits, and punctuation
            }
        }
        return output.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a 26-letter substitution key: ");
        String key = sc.nextLine().toUpperCase().trim();

        if (!isValidKey(key)) {
            System.out.println("Invalid Key! Must contain all 26 letters A-Z exactly once.");
            sc.close();
            return;
        }

        System.out.print("Enter message: ");
        String message = sc.nextLine();

        String encrypted = encrypt(message, key);
        String decrypted = decrypt(encrypted, key);

        System.out.println("Encrypted: " + encrypted);
        System.out.println("Decrypted: " + decrypted);
        sc.close();
    }
}
