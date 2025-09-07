//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args)  {
        try {
            test(110);
        } catch (MyException e) {
            System.out.println("MyException=>"+e);
        } finally {
            System.out.println("程序结束");
        }
    }

    public static void test(int a) throws MyException {
        if(a>10){
            throw new MyException(a);
        }
    }
}