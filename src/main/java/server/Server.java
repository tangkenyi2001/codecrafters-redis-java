package server;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.List;

import commands.CommandHandler;
import parsers.RESPParser;
import responses.ResponseHandler;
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
                List<String> command = RESPParser.parse(in);
                System.out.println(command);
                if (command == null) break;
                List<String> response = CommandHandler.handleCommand(command);
                OutputStream out = clientSocket.getOutputStream();
                String parsedResponse=ResponseParser.parse(response);
                ResponseHandler.handleResponse(out,parsedResponse);

            } catch (IOException e){
                System.out.println("IOException: " + e.getMessage());
            }
        }
    }
}


