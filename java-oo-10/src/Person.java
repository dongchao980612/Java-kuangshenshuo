public class Person {
    protected  String name="kuang shen";

    Person(){
        System.out.println("Person的无参构造被调用");
    }

    Person(String name){
        System.out.println("Person的有参构造被调用");
    }
    //  private 私有无法被继承
    public    void print(){
        System.out.println("Person");
    }
}
