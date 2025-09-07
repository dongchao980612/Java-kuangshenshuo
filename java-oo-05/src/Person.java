public class Person {
    String name;
    int age;
    // 必须与类名相同
    // 必须没有返回值，也不能写void

    public Person() {
    }

    public Person(String name) {
        this.name = name;
    }

    public Person(String name,int age) {
        this.age = age;
        this.name = name;
    }
}
