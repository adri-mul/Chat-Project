import java.io.*;
import java.net.Socket;

public class ServerThread extends Thread {
    private Socket socket;

    public ServerThread(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        String clientMessage;
        do {
            clientMessage = readDataString();
            System.out.println(clientMessage);
            sendDataString(clientMessage + " | recieved at " + java.time.Instant.now());
            
        } while (clientMessage != "quit");

        try {
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String readDataString() {
        try {
            InputStream input = socket.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(input));
            String data = reader.readLine();
            return data;
        } catch (IOException io) {
            System.err.println("Could not read data from client.");
            System.err.println(io);
            return null;
        }
    }

    public void sendDataString(String data) {
        try {
            OutputStream output = socket.getOutputStream();
            PrintWriter writer = new PrintWriter(output, true);
            writer.println(data);
        } catch (IOException io) {
            System.err.println("Could not write data to client");
            System.err.println(io);
        }
    }
}
