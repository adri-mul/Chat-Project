import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private ServerSocket serverSocket;

    // server entry point
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Server must specify a port");
            return;
        }
        Server server = new Server(Integer.parseInt(args[0]));
        while (true) {
            // creates a new socket each time
            Socket socket = server.listenForClients();
            System.out.println("Connected to new client");
            new ServerThread(socket).start();
        }
    }
    
    public Server(int port) {
        try {
            serverSocket = new ServerSocket(port);
        } catch(IOException io) {
            System.err.println("Port might be blocked or incorrectly called.");
            System.err.println(io);
        }
        
    }

    public Server(int port, int maxConnections) {
        try {
            serverSocket = new ServerSocket(port, maxConnections);
        } catch(IOException io) {
            System.err.println("Port might be blocked or incorrectly called.");
            System.err.println(io);
        }
        
    }

    // blocking function
    public Socket listenForClients() {
        try {
            System.out.println("Server connected to client on port " + serverSocket.getLocalPort());
            return serverSocket.accept();
        } catch (IOException io) {
            System.err.println("Server could not connect to a client");
            System.err.println(io);
            return null;
        }
    }

    public void closeConnection(Socket socket) {
        try {
            socket.close();
        } catch (IOException io) {
            System.err.println("Could not close connection with client");
            System.err.println(io);
        }
    }

    public void destroyServer() {
        try {
            serverSocket.close();
        } catch (IOException io) {
            System.err.println("Could not close server socket");
            System.err.println(io);
        }
    }
}
