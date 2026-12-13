package JavaPractice.FlowControl;

import java.util.Scanner;

public class DecissionMaking {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Number:");
        int n   =   sc.nextInt();

        System.out.println("Enter Number:");
        int m   =   sc.nextInt();

        if (n<m){
            System.out.println("less");
        }else if (n==m){
            System.out.println("equal");
        }else{
            System.out.println("Greater");
        }
        sc.close();
    }
}
