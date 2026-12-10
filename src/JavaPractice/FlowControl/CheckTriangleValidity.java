package JavaPractice.FlowControl;

import java.util.Scanner;

public class CheckTriangleValidity {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Tkae angle:");
        int a   =   sc.nextInt();

        System.out.println("Take 2nd angle:");
        int b   =   sc.nextInt();

        System.out.println("Take 3rd angle:");
        int c   =   sc.nextInt();

        if (a+b+c==180 && a>0&& b>0&&c>0)
            System.out.println("Suitable Triangle");
        else
            System.out.println("Not triangle");
        sc.close();
    }
}
