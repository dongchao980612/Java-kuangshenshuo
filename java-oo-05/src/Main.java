
public class Main {
    public static void main(String[] args) {
        // 实例化一个对象
        // 1、使用new关键字，必须有构造器
        // 2、 构造器本身在初始化属性值
        Person p1 =new Person();
        System.out.println(p1.name);// null

        Person  p2=new Person("zhang san");
        System.out.println(p2.name); // zhang san

        Person  p3=new Person("li si",35);
        System.out.println(p3.name); // li si
        System.out.println(p3.age); // 35

    }
}