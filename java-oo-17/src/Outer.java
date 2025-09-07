public class Outer {
    private int id = 10;
    public  void  out(){
        System.out.println("这是外部类的方法");
    }
    public  void  method(){
        class Inner_method{

        }
    }
    public  static class Inner{
        public  void  in(){
            System.out.println("这是内部类的方法");
        }
        //内部类可获取私有属性
        // 加上 static 之后，无法访问私有属性id
        public  void  getId(){
            // System.out.println("id:"+id);
        }
    }
}


//一个java类可以写多个类，但是之后一个是public的
/*
class A{
    public static void main(String[] args) {
        System.out.println("123");
    }
}*/
