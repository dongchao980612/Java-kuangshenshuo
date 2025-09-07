
public class Main {
    public static void main(String[] args) {
        // 封装
        // 提高程序安全性
        // 隐藏代码实现细节
        // 统一接口
        // 增加系统可维护性
        Student s1 = new Student();
        s1.setName("zhang san");
        String name = s1.getName();
        s1.setAge(70);
        System.out.println(s1.getAge());
    }
}