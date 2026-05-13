class class_name{

    int students;
    String session;
    public void printall(){
        System.out.println("Total Student= "+this.students);
        System.out.println("Session= "+this.session);

    }
}
class student{
    String Name;
    String id;
    int rool;
    int age;
    public void prints1(){
        System.out.println("Name: "+this.Name);
        System.out.println("ID= "+this.id);
        System.out.println("Rool= "+this.rool);
        System.out.println("Age= "+this.age);


    }
}
public class Main
{

    public static void main(String [] args)
    {
        class_name cn=new class_name();
    cn.students=10;
    cn.session="2023-2024";
    cn.printall();
    student s1=new student();
    s1.Name="joy";
    s1.age=20;
    s1.rool=1;
    s1.id="4040";
    s1.prints1();

}
}