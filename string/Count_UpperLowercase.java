package string;

import java.util.Scanner;

public class Count_UpperLowercase{
    public static void main(String[] args) {
        
            Scanner sc = new Scanner(System.in);
    
            System.out.println("enter the str1 :");
            String str1 = sc.nextLine();
    
            System.out.println("enter the str2 : ");
            String str2 = sc.nextLine();
            int upper = 0, lower = 0;
        for (char c : str1.toCharArray()) {
            if (Character.isUpperCase(c))
                upper++;
            else if (Character.isLowerCase(c))
                lower++;
        }
        System.out.println("9. Uppercase letters: " + upper);
        System.out.println("   Lowercase letters: " + lower);


            
    }
    
}
