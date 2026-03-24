import java.security.SecureRandom;
import java.util.*;

public class passwordGenerator {
 
    
    // declaration of password character set

    static String uppers = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    static String lowers = "abcdefghijklmnopqrstuvwxyz";
    static String nums = "0123456789";
    static String sign = "~!@#$%^&*()-_=+[]\"'{}|:;,.<>?";
    static String total = uppers + lowers + nums + sign;

    //methods to generate the password

    public static String generate(int length) {

        StringBuilder pass = new StringBuilder();
        Random rand = new SecureRandom();

        //make sure at lest one from each password set

        List<Character>upperCaseCharacters = new ArrayList<>();
        List<Character>lowerCaseCharacters = new ArrayList<>();
        List<Character>numberCaseCharacters = new ArrayList<>();
        List<Character>specialCharacters = new ArrayList<>();
       

        
        pass.append(getrandomCharacter(lowers,rand));
        pass.append(getrandomCharacter(uppers,rand));
        pass.append(getrandomCharacter(nums,rand));
        pass.append(getrandomCharacter(sign,rand));

        // filling the remainig space 

        for(int i = 3; i < length; i++){
            char randchar = getrandomCharacter(total, rand);
            pass.append(randchar);
        }
        
        //shuffling the password set

        for(int i = 0; i <  length; i++){
            int index = rand.nextInt(length);
            char temp = pass.charAt(i);
            pass.setCharAt(i, pass.charAt(index));
            pass.setCharAt(index, temp);
        }
        return pass.toString();
    }

    public static char getrandomCharacter(String characterSet, Random random){
        int index = random.nextInt(characterSet.length());
        return characterSet.charAt(index);
    }

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.println("\n\t--------PASSWORD GENERATOR----------\n");
        System.out.print("\t Enter the lenght of the password: ");
        int val = in.nextInt();
        String a = generate(val);
        System.out.println("\t The password genrated is : " + a + "\n\n\n");   

        }
}

       
