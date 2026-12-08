import java.util.Scanner;
public class subb {
    public static String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static String KEY = "QWERTYUIOPASDFGHJKLZXCVBNM";
    public static String transform(String text,String SourceMap,String TargetMap){
        StringBuilder result = new StringBuilder();

        for(char c : text.toUpperCase().toCharArray()){
            int index = SourceMap.indexOf(c);
            if(index != -1 ){
                result.append(TargetMap.charAt(index));


            }
            else {
                result.append(c);

            }
        }
        return result.toString();


    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENter message: ");
        String msg = sc.nextLine();

        String encrypted = transform(msg,ALPHABET,KEY);
        String decrypted = transform(encrypted,KEY,ALPHABET);
        
        // print the encrypted and decrypted mesages
        System.out.println("ENcrypted: " + encrypted);
        System.out.println("decrypted: " + decrypted);

        sc.close();
        
    }
}