package JavaPractice.FlowControl;

import java.util.Scanner;

public class DivisibilityCheck {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter The Number:");
        int a   =   sc.nextInt();

        System.out.println("Enter the Number:");
        int b   =   sc.nextInt();

        if (a%3==0  &&  b%5==0){
            System.out.println("Divisible by both 3 and 5");
        }
        else {
            System.out.println("Not Divisible by both");
        }
        sc.close();
    }
}
