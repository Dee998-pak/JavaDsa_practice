package JavaPractice.FlowControl;

import java.util.Scanner;

public class CheckLeapYear {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter The Year:");
        int Year    =   sc.nextInt();

        if (Year    %   400==0)
            System.out.println("Leap year");
        else  if (Year  %   100==0)
            System.out.println("Not Leap Year");
        else if(Year    %   4==0)
            System.out.println("Leap Year");
        else
            System.out.println("Not leap year");
        sc.close();
    }
}
