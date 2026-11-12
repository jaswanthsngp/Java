import java.io.*;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;

public class Main {
    public static void main() {
        String serverName = "localhost";
        int serverPort = 8080;
        try {
            Socket socketClient = new Socket(serverName, serverPort);
            DataInputStream in = new DataInputStream(socketClient.getInputStream());
            DataOutputStream out = new DataOutputStream(socketClient.getOutputStream());

            System.out.println("Connected to " + serverName);

            out.writeUTF("Hi, from client");
            System.out.println(in.readUTF());
        } catch (UnknownHostException uhe) {
            System.out.println("Host Not Found");
        } catch (IOException ioe) {
            System.out.println("IOException: " + ioe.getMessage());
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
