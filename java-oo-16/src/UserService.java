// 接口 interface
public interface UserService {
    // 接口中所有的定义属性都是抽象的 public static final
    int age = 10;

    // 接口中所有的定义方法都是抽象的 public abstract
    void add(String name);
    void delete(String name);
    void update(String name);
    void query(String name);
}
