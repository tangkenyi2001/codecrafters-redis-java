import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import server.Server;
public class Main {
  public static void main(String[] args){
    // You can use print statements as follows for debugging, they'll be visible when running tests.
    System.out.println("Logs from your program will appear here!");
    Server server = new Server();
    server.start();

  }
}
