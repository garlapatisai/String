package string;

import java.util.Scanner;

public class CountWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the string : ");
        String str1 = sc.nextLine();

        String[] words = str1.trim().split("\\s+");
        System.out.println("Number of words in first string: " + words.length);


    }
    
}
