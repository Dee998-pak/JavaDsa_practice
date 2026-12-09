package JavaPractice.FlowControl;

import java.util.Scanner;

public class LastDigitis5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter The Number:");
        int nmu =   sc.nextInt();

        if (nmu%10==5)
            System.out.println("Last Digit Become 5");
        else
            System.out.println("last Digit not 5");
        sc.close();
    }
}
