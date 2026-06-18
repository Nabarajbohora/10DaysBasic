package Exception;
class Student {
    private String name;
    private int rollno;
    private double marks;
    Student(String name, int rollno, double marks){
        this.name=name;
        this.rollno = rollno;
        this.marks = marks;
    }
    void displayDetails(){
        System.out.println("Name:"+ name);
        System.out.println("RollNo:"+rollno);
        System.out.println("Marks:"+ marks);
    }
}
public class Students{
    public static void main(String[]args){
        Student s1= new Student("Nabaraj",101,95.5);
        Student s2= new Student("Rajibey",101,95.5);
        s1.displayDetails();
        s2.displayDetails();

    }
}