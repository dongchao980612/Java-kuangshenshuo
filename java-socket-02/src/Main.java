import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) {
        InetSocketAddress address  =  new InetSocketAddress("127.0.0.1",8080);
        InetSocketAddress address1  =  new InetSocketAddress("localhost",8080);
        System.out.println(address);
        System.out.println(address1);

        System.out.println(address.getAddress());// /127.0.0.1
        System.out.println(address.getHostName()); // 127.0.0.1
        System.out.println(address.getPort()); // 8080

    }
}