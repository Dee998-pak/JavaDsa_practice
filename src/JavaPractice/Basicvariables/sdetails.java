package JavaPractice.Basicvariables;

public class sdetails {
    String  name;
    int     age ;
    String  city;

    void display(){
        System.out.println("Name:"+name);
        System.out.println("age:"+age);
        System.out.println("City:"+city);
    }

    public static void main(String[] args){
        sdetails SD = new sdetails();
        SD.name="gbggybg";
        SD.age=28;
        SD.city="kjnn";
        SD.display();
    }
}
