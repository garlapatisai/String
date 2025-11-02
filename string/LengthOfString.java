package string;

import java.util.Scanner;

public class LengthOfString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the string : ");
        String str = sc.nextLine();
        System.out.println("Length of the string : " + str.length());
    }
    
}
