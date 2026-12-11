package JavaPractice.FlowControl;

import java.util.Scanner;

public class CheckTriangleType {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter The Angle:");
        int a   =   sc.nextInt();

        System.out.println("Enter The Angle:");
        int b   =   sc.nextInt();

        System.out.println("Enter The Angle:");
        int c   =   sc.nextInt();

        if (a+b>c&&b+c>a&&c+a>b)
        {
            if (a==b&&b==c)
                System.out.println("Equilateral Triangle");
            else if (a==b||b==c||c==a)
                System.out.println("IsoSceles Triangle");
            else
                System.out.println("Scalene triangle");
        }
        else
                System.out.println("invalid Triangle");
        sc.close();

    }
}
