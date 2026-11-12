import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
    public static void main() {
        int port = 8080;
        try(ServerSocket serverSocket = new ServerSocket(port)) {
            serverSocket.setSoTimeout(10000);
            while(true) {
                System.out.println("Server listening on port " + serverSocket.getLocalPort());
                Socket server = serverSocket.accept();
                DataInputStream in = new DataInputStream(server.getInputStream());
                DataOutputStream out = new DataOutputStream(server.getOutputStream());

                System.out.println(in.readUTF());
                out.writeUTF("Hello, from server");

                server.close();
            }
        } catch (IOException ioe) {
            ioe.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        } finally{
            System.out.println("Server has been shutdown");
        }
    }
}
