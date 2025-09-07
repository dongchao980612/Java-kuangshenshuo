import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

// 客户端
public class TcpClient1 {
    public static void main(String[] args) {
        Socket socket= null;
        OutputStream os= null;
        try {
            // 1、客户端要知道服务器地址
            InetAddress  serverIp = InetAddress.getByName("127.0.0.1");

            //2、 端口号
            int port = 9999;

            // 3、创建一个连接
             socket = new Socket(serverIp,port);

            // 4、发送消息 IO流
            os =  socket.getOutputStream();
            os.write("你好，欢迎学习java".getBytes());

        } catch (Exception e) {
            e.printStackTrace();
        }
        finally {


            try {
                os.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            try {
                socket.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }


        }
    }
}
