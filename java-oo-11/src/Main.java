/*
重写：需要有继承关系，子类重写父类的方法！
    1、函数名必须相同
    2、参数列表必须相同
    3、修饰符：范围可以扩大，不能缩小 public>protected>default>private
    4、抛出异常：范围可以缩小，不能扩大 ClassNotFoundException

重写：子类的方法和父类必须一样，方法体不一样

为什么需要重写？
    父类功能子类不一定需要，不一定满足


 */
public class Main {
    public static void main(String[] args) {
        A a=new A();
        a.test();// A->test()

        // 父类的引用指向了子类
        B b=new A();
        b.test(); // B->test()

    }
}