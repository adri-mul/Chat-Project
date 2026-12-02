import java.io.*;
import java.net.Socket;

public class Client {
    private Socket socket;

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Client must specify both the host and the port.");
            return;
        }
        String hostname = args[0];
        int port = Integer.parseInt(args[1]);

        Client client = new Client(hostname, port);
        String recievedString;
        Console console = System.console();
        do {
            String clientData = console.readLine("Enter text: ");
            client.sendDataString(clientData);
            recievedString = client.readDataString();
            System.out.println(recievedString);
        } while (!recievedString.contains("quit"));
    }

    public Client(String hostname, int port) {
        try {
            socket = new Socket(hostname, port);
        } catch (IOException io) {
            System.err.println("Could not create client");
            System.err.println(io);
        }
    }

    public String readDataString() {
        
        try {
            InputStream input = socket.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(input));
            return reader.readLine();
        } catch (IOException e) {
            System.err.println("Could not read data from server");
            System.err.println(e);
            return null;
        }
    }

    public void sendDataString(String data) {
        try {
            OutputStream output = socket.getOutputStream();
            PrintWriter writer = new PrintWriter(output, true);
            writer.println(data);
        } catch (IOException io) {
            System.err.println("Could not write data to server");
            System.err.println(io);
        }
    }
}