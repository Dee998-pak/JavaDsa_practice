package JavaPractice.FlowControl;

import java.util.Scanner;

public class StringusingScanner {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your Name:");
        String  st = sc.nextLine();

        System.out.println("My Name is:"+st);
        sc.close();
    }
}
