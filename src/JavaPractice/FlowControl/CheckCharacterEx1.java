package JavaPractice.FlowControl;

import java.util.Scanner;

public class CheckCharacterEx1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter The Alphabet:");
        char    ch  =sc.next().charAt(0);
        if (ch>='A'&&ch<='Z')
            System.out.println("Upper Case Alphabet");
        else if (ch>='a'&&ch<='z')
            System.out.println("lower Case Alphbet");
        else
            System.out.println("Not an alphabet");
        sc.close();
    }
}
