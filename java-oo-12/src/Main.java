/*
  多态
    1、多态是方法多态，不是属性
    2、父类和子类，有联系，否则报错
    3、存在条件：继承关系，方法需要重写，父类的引用指向子类对象
        static不能重写
        final不能重写
        private不能重写

 */
public class Main {
    public static void main(String[] args) {
        // 可以指向的引用烈性不确定，父类指向子类

        // 子类能调用自己和父类的方法
        Student student =new Student();
        // 父类能调用自己的方法，不能调用子类的方法
        Person person =new Student();
        Object object =new Student();

        student.run();
        person.run();
        ((Student) object).run();

        student.eat();
        ((Student) person).eat();
        ((Student) object).eat();
    }
}