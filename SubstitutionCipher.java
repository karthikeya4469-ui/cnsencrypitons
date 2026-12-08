import java.util.Scanner;

public class SubstitutionCipher {
    private static final String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    // A scrambled 26-letter substitution key
    private static final String KEY      = "QWERTYUIOPASDFGHJKLZXCVBNM";

    public static String transform(String text, String sourceMap, String targetMap) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toUpperCase().toCharArray()) {
            int index = sourceMap.indexOf(c);
            if (index != -1) {
                result.append(targetMap.charAt(index));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter message: ");
        String msg = sc.nextLine();

        String encrypted = transform(msg, ALPHABET, KEY);
        String decrypted = transform(encrypted, KEY, ALPHABET);

        System.out.println("Encrypted: " + encrypted);
        System.out.println("Decrypted: " + decrypted);
        sc.close();
    }
}
