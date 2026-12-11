package JavaPractice.FlowControl;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter The Number:");
        int a   =   sc.nextInt();

        System.out.println("Enter The Number:");
        int b   =   sc.nextInt();

        System.out.println("Choose Operator(+,-,*,/):");
        char    operator    =   sc.next().charAt(0);

        if (operator=='+')
            System.out.println("Addition:"+(a+b));
        else if (operator=='-')
            System.out.println("Subtraction:"+(a-b));
        else if (operator=='*')
            System.out.println("Multiplication:"+(a*b));
        else if (operator=='/')
            if (b!=0)
                System.out.println("Division:"+a/b);
            else
                System.out.println("Cannot divide by zero!");
        else
            System.out.println("Invalid Operator");
        sc.close();
    }
}
