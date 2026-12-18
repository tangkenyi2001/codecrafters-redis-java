package server;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.List;

import requests.RequestHandler;
import requests.RequestParser;
import responses.ResponseParser;

public class Server {
    int port = 6379;
    private ServerSocket serverSocket;
    public Server(){
        try{
            serverSocket = new ServerSocket(port);
            serverSocket.setReuseAddress(true);
        } catch (IOException e) {
            System.out.println("IOException: " + e.getMessage());
        }
    }
    public void start() {
        while (true) {
            try{
                Socket clientSocket = serverSocket.accept();
                new Thread(()->handleClient(clientSocket)).start();
            } catch (IOException e){
                System.out.println("IOException: " + e.getMessage());
            }
        }
    }
    private void handleClient(Socket clientSocket){
        while (true) {
            try{
                // get the input, pass to req handler
                InputStream in = clientSocket.getInputStream();
                List<String> command = RequestParser.parse(in);
                String response = RequestHandler.handleRequest(command);
                OutputStream out = clientSocket.getOutputStream();
                ResponseParser.parse(out,response);

            } catch (IOException e){
                System.out.println("IOException: " + e.getMessage());
            }
        }
    }
}


