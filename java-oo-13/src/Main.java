
public class Main {
    public static void main(String[] args) {
        Object object = new Student();
        System.out.println(object instanceof  Student); // true
        System.out.println(object instanceof  Person); // true
        System.out.println(object instanceof  Object); // true
        System.out.println(object instanceof  Teacher); // false
        System.out.println(object instanceof  String); // false

        System.out.println("*******************************************************");

        Person person = new Student();
        System.out.println(person instanceof  Student); // true
        System.out.println(person instanceof  Person); // true
        System.out.println(person instanceof  Object); // true
        System.out.println(person instanceof  Teacher); // false
        // System.out.println(person instanceof  String); // error

        System.out.println("*******************************************************");

        Student student = new Student();
        System.out.println(student instanceof  Student); // true
        System.out.println(student instanceof  Person); // true
        System.out.println(student instanceof  Object); // true
        // System.out.println(student instanceof  Teacher); // error
        // System.out.println(person instanceof  String); // error

        /*
            子类转换为父类，向上转换
            父类转换为子类，向下转换，强制转换

         */
        // 类型转换  父->子
        // 高            低
        Person p = new Student();
        ((Student) p).go();
        // Student s = new Person();
        // 高            低
//        Student s = (Student)new Person();
//        s.go();
    }
}