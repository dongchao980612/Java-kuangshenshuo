import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class Main {
    public static void main(String[] args) {
        try {
            // 查询本机地址
            InetAddress address1 =  Inet4Address.getByName("127.0.0.1");
            System.out.println(address1);
            InetAddress address2 =  Inet4Address.getByName("localhost");
            System.out.println(address2);
            InetAddress address3 =  Inet4Address.getLocalHost();
            System.out.println(address3);

            // 查询网络地址
            InetAddress netaddress1 =  Inet4Address.getByName("www.baidu.com");
            System.out.println(netaddress1);

            // 常见方法
            System.out.println(netaddress1.getAddress());// [B@3b07d329
            System.out.println(netaddress1.getCanonicalHostName());// 110.242.69.21
            System.out.println(netaddress1.getHostName());// www.baidu.com
            System.out.println(netaddress1.getHostAddress()); // 110.242.69.21

        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        }
    }
}