public class MyException extends  Exception{

    // 传递数字，大于10抛出异常
    private  int number;

    public MyException( int number) {
        this.number=number;
    }

    //异常的打印信息
    @Override
    public String toString() {
        return "MyException{" + number + '}';
    }
}
