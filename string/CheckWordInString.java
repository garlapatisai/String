package string;

import java.util.Scanner;

public class CheckWordInString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the str1 :");
        String str1 = sc.nextLine();

        System.out.println("enter the str2 : ");
        String str2 = sc.nextLine();

        if(str1.contains(str2)){
            System.out.println("word is present");
        }
        else{
            System.out.println("word is not present");
        }
    }

    
}
