package JavaPractice.FlowControl;

import java.util.Scanner;

public class SmallestofTwoNumbers {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Take Number:");
        int num1  = sc.nextInt();
        int num2  = sc.nextInt();

        if (num1<num2){
            System.out.println("num1 is smaller");
        }else if(num2<num1){
            System.out.println("num2 is smaller");
        }else {
            System.out.println("Both are equal");
        }
        sc.close();
    }
}
