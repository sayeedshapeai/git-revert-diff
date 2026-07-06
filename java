import java.io.*;
import java.net.*;

public class TCPServer {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(9090);
        System.out.println("Server is listening on port 9090...");

        Socket socket = serverSocket.accept();
        System.out.println("Client connected.");

        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        out.println("Welcome to Java TCP Server!");
sayeed
        socket.close();
        serverSocket.close();
    }
}80,91