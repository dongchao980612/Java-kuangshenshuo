import java.math.BigDecimal;

public class HelloWorld {
    public static void main(String[] args) {
        // 证书拓展： 进制
        int i1=10;
        int i2=010;     // 八进制
        int i3 = 0x10; //十六进制

        System.out.println(i1);
        System.out.println(i2);
        System.out.println(i3);

        System.out.println("------------------------------------------");

        // 浮点数拓展：BigDecimal
        // float 有限 离散 舍入误差 大约 接近但不等于
        // double
        // 最好完全使用浮点数进行比较

        float f=0.1f;
        double d = 1.0/10;
        System.out.println(f==d);

        float d1=64896413161f;
        float d2 = d1+1;
        System.out.println(d1==d2);

        System.out.println("------------------------------------------");

        // 字符拓展：左右的字符都是数字
        char c1 = 'a';
        char c2 = '中';
        char c3 = '\u0061';
        System.out.println(c1);
        System.out.println((int)c1);
        System.out.println(c2);
        System.out.println((int)c2);
        System.out.println(c3);
        System.out.println((int)c3);

        System.out.println("------------------------------------------");

        //转义字符
        // \t tab
        // \n next
        System.out.println("\tHello\nworld!");

        System.out.println("------------------------------------------");

        String s1 = new String("hello world");
        String s2 = new String("hello world");
        System.out.println(s1==s2);
        String s3= "hello world";
        String s4 = "hello world";
        System.out.println(s3==s4);

        System.out.println("------------------------------------------");

        boolean flag = true;
        if (flag) {  // 新手
            System.out.println("flag == true");
        }

        if (flag == true) { //老手
            System.out.println("flag == true");
        }

    }
}