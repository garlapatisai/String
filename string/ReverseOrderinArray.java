package string;

import java.util.Scanner;

public class ReverseOrderinArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter size :");
        int size = sc.nextInt();

        int[] arr = new int[size];
        System.out.println("enter the elements : ");

        for(int i = 0;i < size;i++){
            arr[i] = sc.nextInt();
        }
        int start = 0;
        int end = arr.length-1;
        int temp;

        while(start < end){
            temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
        System.out.println("reversd array :");
        for (int i = 0; i < size; i++) {
            System.out.println(arr[i] + " ");
            
            
        }


    }

    
}
