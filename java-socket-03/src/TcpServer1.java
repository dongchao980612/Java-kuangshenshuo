import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Base64;

// 服务端
public class TcpServer1 {
    public static void main(String[] args) {
        ServerSocket serverSocket=null;
        Socket socket = null;
        InputStream is= null;
        ByteArrayOutputStream baos=  null;
        try {
            // 1、服务端得有一个地址
             serverSocket =  new ServerSocket(9999);
            //System.out.println("服务器已启动，等待客户端连接...");

           while (true){
               // 2、 等待客户端连接过来
               socket = serverSocket.accept();
               // System.out.println("客户端已连接: " + socket.getInetAddress().getHostAddress());


               // 3、读取客户端信息
               is =  socket.getInputStream();
               // System.out.println("开始读取客户端数据...");

               // 4、管道流
               baos = new ByteArrayOutputStream();
               byte [] buffer = new byte[1024];
               int len;
               while ((len=is.read(buffer))!=-1){
                   baos.write(buffer,0,len);
                   // System.out.println("已读取 " + len + " 字节数据");
               }
               System.out.println("读取完成，客户端数据: " + baos.toString());
           }





        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            // 关闭资源的正确顺序：先打开的后关闭
            try {
                if (baos != null) baos.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            try {
                if (is != null) is.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            try {
                if (socket != null) socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            try {
                if (serverSocket != null) serverSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
