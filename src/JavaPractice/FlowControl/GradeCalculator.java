package JavaPractice.FlowControl;

import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter mark");
        int mark    =   sc.nextInt();

        if (mark>=90&&mark<=100)
            System.out.println("A Grade");
        else if (mark>=80&&mark<=89)
            System.out.println("B Grade");
        else if (mark>=70&&mark<=79)
            System.out.println("C Grade");
        else if (mark>=60&&mark<=69)
            System.out.println("D Grade");
        else if (mark>=35&&mark<=59)
            System.out.println("E Grade");
        else
            System.out.println("fail");

        sc.close();
    }
}
