
public class Main {
    public static void main(String[] args) {
        int a = 1;
        int b = 0;

        // try catch 必须与
        // finally非必须
        try {
            new Main().chufa(a,b);
        } catch (Exception e) {
            System.out.println("chufa程序执行Exception");
        }
        // 捕获多个异常从大到小
        try {
            // new Main().a();

            if(b==0){
                System.out.println("b = 0 抛出异常");
                throw  new ArithmeticException();// 抛出异常
            }
            System.out.println(a / b);
        } catch (Error e) {
            System.out.println("程序执行Error");
        } catch (Exception e) {
            System.out.println("程序执行Exception");
        } catch (Throwable e) {
            System.out.println("程序执行Throwable");
        }

        finally {
            System.out.println("程序运行结束");
        }

        try {
            System.out.println(a / b);
        } catch (Exception e) {
            // e.printStackTrace();
        } finally {
        }
    }

    public  void  a(){
        b();
    }

    public  void  b(){
        a();
    }

    public  void  chufa(int a,int b) throws ArithmeticException{
        if (b==0){ // 在方法上主动抛出异常
            throw  new ArithmeticException("被除数不能为0");
        }
        System.out.println(a / b);
    }
}