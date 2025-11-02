package string;

import java.util.Scanner;

public class Check_Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the str1 :");
        String str1 = sc.nextLine();

        String reversed = new StringBuilder(str1).reverse().toString();
        System.out.println("7. Reversed string: " + reversed);

        if (str1.equalsIgnoreCase(reversed)){
            System.out.println("8. The string is a palindrome.");
        }
        else{
            System.out.println("8. The string is not a palindrome.");
        }


    }
    
}
