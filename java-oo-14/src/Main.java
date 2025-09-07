
// 静态导入包
import  static  java.lang.Math.random;
import  static  java.lang.Math.PI;
public class Main {
    public static void main(String[] args) {
        Student student = new Student();
        System.out.println(Student.age);
        // System.out.println(Student.score);
        Student.go();
        // Student.run();

        System.out.println("-------------------------------------");

        System.out.println(student.age);
        System.out.println(student.score);
        student.run();
        student.go();

        System.out.println("-------------------------------------");

        Person person1 = new Person();
        /*
            静态代码块
            匿名代码块
            构造方法
         */

        System.out.println("---------------------------");
        Person person2 = new Person();
        /*
        匿名代码块
        构造方法
         */

        System.out.println("---------------------------");

        System.out.println(random());
        System.out.println(PI);
    }
}