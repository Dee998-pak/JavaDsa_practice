package JavaPractice.Basicvariables;

public class instancevariable {
    int age ;
    String  name;
    String  address;
    String  course;
    double  ht;
    float   wt;

    static void display(){
        instancevariable iv = new instancevariable();
        iv.name="Dipu";
        iv.age =28;
        iv.address="Jagatsinghpur";
        iv.course ="Masters Of Computer Application";
        iv.ht = 5.4;
        iv.wt =50;

        System.out.println(iv.name);
        System.out.println(iv.age);
        System.out.println(iv.address);
        System.out.println(iv.course);
        System.out.println(iv.ht);
        System.out.println(iv.wt);
    }
    public static void main(String[] args){
        display();
    }
}
