package Examploes;
class Student{
    String name;
    int id;
}
public class Main {
    public  static  void main (String[]args){
        Student st=new Student();
        st.name = "nabaraj";
        st.id = 3304;
        System.out.println("Name ="+ st.name);
        System.out.println("ID="+st.id);
    }
}
