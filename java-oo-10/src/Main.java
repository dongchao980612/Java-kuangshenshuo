/*
super注意点
    1、super调用父类的构造方法，必须在构造方法的第一个
    2、super必须只能出现在子类的方法或者构造函数中
    3、super和this不能同时调用构造方法

vs this
    1、代表的对象不同
        this：本身调用者这个对象
        super：代表父类对象的应用
    2、前提
        this：没有继承也可以使用
        spuer：只能在继承条件下使用
    3、构造方法的区别
        this：本类的构造
        super：父类的构造


 */
public class Main {
    public static void main(String[] args) {
        Student student = new Student();
        student.test("zhang san");
        student.test1();
    }
}