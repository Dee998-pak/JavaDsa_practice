package JavaPractice.Basicvariables;

public class CAL {
    int a ;
    int b ;
    int sum;

    int add(){
        System.out.println(a);
        System.out.println(b);
//        System.out.println(sum);
        return a+b;
    }
    public static void main(String[] args){
        CAL cl  =   new CAL();
        cl.a=89;
        cl.b=88;
        cl.add();
    }
}
