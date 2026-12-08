import java.util.Scanner;
public class kk {
    public static String encrypt(String text,int shift) {
           StringBuilder result = new StringBuilder();
           // normalize the shift number between 0-25;
           shift = shift % 26;
           //encrpting using for loop
           //toCharArray converts string to an char array and then looping here
           for(char c : text.toCharArray()){
                 //check if char is letter.alphabet or number
                 //if number discard it 
                 if(Character.isLetter(c)){
                    char base = Character.isUpperCase(c) ? 'A' : 'a';
                    char shifted = (char)((c-base+shift+26)%26+base);
                    //appeding to resutl string builder
                    result.append(shifted);


                 }
                 else {
                    result.append(c);

                 }
           }
           return result.toString();

    }
    public static String decrypt(String  text,int shift) {
        return encrypt(text,-shift);

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter message: ");
        String msg = sc.nextLine();
        System.out.print("ENter key integet shift : ");
        int key = sc.nextInt();

        String encrypted = encrypt(msg,key);
        String decrypted = decrypt(encrypted,key);
        System.out.print("Encrpted message: " + encrypted);
        System.out.print("\nDecrypted message:  " +  decrypted);

        sc.close();
    }
}