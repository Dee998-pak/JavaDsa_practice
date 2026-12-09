package JavaPractice.FlowControl;

public class CheckCharacter {
    public static void main(String[] args){

        char    ch   =   'r';

       if (ch>='A'&&ch<='Z')
           System.out.println("upper case");
       else if (ch>='a'&&ch<='z')
           System.out.println("lower case");
       else
           System.out.println("not number");
    }
}
