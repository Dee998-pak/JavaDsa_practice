package JavaPractice.FlowControl;

import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Units:");
        int unit    =   sc.nextInt();

        if (unit>=0&&unit<=100)
            System.out.println("rupees2");
        else  if (unit>=101&&unit<=200)
            System.out.println("Rupees3");
        else if (unit>200)
            System.out.println("Rupees5");
        else
            System.out.println("Invalid units");
        sc.close();
    }
}
