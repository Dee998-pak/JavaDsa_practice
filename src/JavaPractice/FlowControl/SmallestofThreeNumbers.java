package JavaPractice.FlowControl;

import java.util.Scanner;

public class SmallestofThreeNumbers {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enetr The Number:");
        int num1    =   sc.nextInt();

        System.out.println("Enter The Number:");
        int num2    =   sc.nextInt();

        System.out.println("Enter The Number:");
        int num3    =   sc.nextInt();

        if (num1    <   num2    &&   num1    <   num3 )
            System.out.println("num1 is smaller");
        else if(num2    <   num1    &&  num2    <   num3)
            System.out.println("num2 is smaller");
        else
            System.out.println("num3 is smaller");
        sc.close();
    }
}
