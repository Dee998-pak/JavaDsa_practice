package JavaPractice.Basicvariables;

public class DeepaDetails {
    String  name;
    int     age ;
    String  addres;
    long    phn   ;
    String  course;

    public static void main(String[] args){
        DeepaDetails md = new DeepaDetails();
        md.name="Deepa";
        md.age =27;
        md.addres="Cuttack";
        md.phn  =467688888l;
        md.course="Nurshing";

        System.out.println(md.name);
        System.out.println(md.age);
        System.out.println(md.addres);
        System.out.println(md.phn );
        System.out.println(md.course);
    }
}
