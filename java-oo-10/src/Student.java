public class Student extends Person{
    protected  String name="qin jiang";

    Student(){
        super(); // 隐藏代码，必须放在子类构造器第一行
        System.out.println("Student的无参构造被调用");
    }


    public  void test(String name){
        System.out.println(name);
        System.out.println(this.name);
        System.out.println(super.name);
    }
    public  void print(){
        System.out.println("Student");
    }

    public  void test1(){
        print();        // Student
        this.print();   // Student
        super.print();  // Person

    }
}
