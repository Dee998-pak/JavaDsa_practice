package JavaPractice.FlowControl;

import java.util.Scanner;

public class charusingScanner {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter The character:");
        char    ch  =   sc.next().charAt(0);

        System.out.println("grades:"+ch);
        sc.close();
    }
}
