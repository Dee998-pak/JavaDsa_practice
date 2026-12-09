package JavaPractice.FlowControl;

import java.util.Scanner;

public class CheckVotingEligibility {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the age:");
        int age =   sc.nextInt();

        if (age >= 18  )
            System.out.println("Eligible for vote");
        else
            System.out.println("Not Eligible for vote");
        sc.close();
    }
}
