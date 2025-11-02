package string;

import java.util.Scanner;

public class ConcatString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the str1 :");
        String str1 = sc.nextLine();

        System.out.println("enter the str2 :");
        String str2 = sc.nextLine();

        System.out.println(str1.concat(str2));
    }
    
}
