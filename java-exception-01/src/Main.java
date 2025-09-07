
public class Main {
    public static void main(String[] args) {
        //new  Main().a();
        System.out.println(10/0);
    }

    public  void  a(){
        b();
    }

    public  void  b(){
        a();
    }
}