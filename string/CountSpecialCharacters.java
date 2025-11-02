package string;

import java.util.Scanner;

public class CountSpecialCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        int special = 0;
        for (char c : str1.toCharArray()) {
            if (!Character.isLetterOrDigit(c) && !Character.isWhitespace(c))
                special++;
        }
        System.out.println("10. Special characters: " + special);

        sc.close();
    }
}
    
    

