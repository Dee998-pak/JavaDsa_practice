package JavaPractice.FlowControl;

import java.util.Scanner;

public class LargestofTwoNumbers {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Take a number:");
        int a   =   sc.nextInt();

        System.out.println("Take another:");
        int b   =   sc.nextInt();

        if (a>b){
            System.out.println("a is greater than b");
        }
        else if(b>a){
            System.out.println("b is greater than a");
        }
        else {
            System.out.println("both are equal");
        }
        sc.close();
    }
}
