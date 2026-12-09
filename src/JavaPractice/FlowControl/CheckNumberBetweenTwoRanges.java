package JavaPractice.FlowControl;

import java.util.Scanner;

public class CheckNumberBetweenTwoRanges {
    public static void main(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter The Start Number");
        int start   =   sc.nextInt();

        System.out.println("Enter The Number:");
        int end     =   sc.nextInt();

        System.out.println("Enter The Number:");
        int num     =   sc.nextInt();

        if (num >=  start)
            System.out.println("Number is between the Ranges");
        else
            System.out.println("Number is outside the ranges");

        sc.close();
    }
}
