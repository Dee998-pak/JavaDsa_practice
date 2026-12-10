package JavaPractice.FlowControl;

import java.util.Scanner;

public class StudentPassorFail {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter The Mark:");
        int mark    =   sc.nextInt();

        if (mark>=35)
            System.out.println("pass");
        else
            System.out.println("fail");
        sc.close();
    }
}
