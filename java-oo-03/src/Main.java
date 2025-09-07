import java.io.IOException;
/*
* 静态方法 static
* 非静态方法
* */
// Main类
public class Main {
    //main方法
    public static void main(String[] args) {
        Student.say_static();

        // 对象类型 对象名 = 对象值
        Student s = new Student();
        s.say();
        // b(); static和类一起加载的

        int result = add(2,3);
        System.out.println(result);

        int a =1;
        System.out.println(a); // 1
        change(a);
        System.out.println(a); // 1

        Person p = new Person();
        System.out.println(p.name); // null
        change_name(p);
        System.out.println(p.name); // qinjiang
    }
    // static和类一起加载的
    public   void a(){
        b();
    }
    // 类实例化之后才存在
    public  void  b(){

    }

    public  static int add(int a,int b){
        return a+b;
    }
    public  static void  change(int a){
        a = 10;
    }
    public  static void  change_name(Person p){
        p.name = "qinjiang";
    }

}