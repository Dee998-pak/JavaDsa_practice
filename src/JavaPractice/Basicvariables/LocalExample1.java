package JavaPractice.Basicvariables;

public class LocalExample1 {
           double height  =  5.4;
    static void display(){

        LocalExample1 lv    =   new LocalExample1();
        System.out.println(lv.height);
    }

    public static void main(String[] args){
        display();
    }
}
