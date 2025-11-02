package string;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the String : ");
        String str = sc.nextLine();

        char[] chars = str.toCharArray();
        int start = 0;
        int end = chars.length-1;
        char temp;

        while(start < end){
            temp = chars[start];
            chars[start] = chars[end];
            chars[end] = temp;

            start++;
            end--;




        }
        System.out.println(Arrays.toString(chars));
    }
    
}
