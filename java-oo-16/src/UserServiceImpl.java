//  实现了接口的类，必须重写接口中的方法
//  实现多继承
public class UserServiceImpl implements UserService,TimeService{
    @Override
    public void add(String name) {
        System.out.println("name"+name+"...");
    }

    @Override
    public void delete(String name) {
        System.out.println("add"+name+" ...");
    }

    @Override
    public void update(String name) {
        System.out.println("update"+name+" ...");
    }

    @Override
    public void query(String name) {
        System.out.println("query"+name+" ...");
    }

    @Override
    public void timer() {
        System.out.println("timer ...");
    }
}
