package JavaPractice.FlowControl;

import java.util.Scanner;

public class SwitchStatement {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter The Number:");
        int n   =   sc.nextInt();

        switch (n){
            case    1:
                System.out.println("Stop Or red light");
                break;
            case    2:
                System.out.println("Standby or yellowlight");
                break;
            case    3:
                System.out.println("Go or Greenlight");
                break;

            default:
                System.out.println("Unknown");
        }
        sc.close();
    }
}
