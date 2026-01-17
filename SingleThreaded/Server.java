import java.net.ServerSocket;
import java.net.Socket;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.InputStreamReader;
public class Server{
    public void run() throws IOException,InterruptedException{
        int port=8010;
        ServerSocket socket = new ServerSocket(port);
        socket.setSoTimeout(5000);
        while (true) { 
            try {
                System.out.println("Server is listening on port"+ port);
                Socket acceptConnection = socket.accept();
                System.out.println("Connection accepted from client"+ acceptConnection.getRemoteSocketAddress());
                // PrintWriter will convert the text into bytes and send to the client;
                PrintWriter toClient = new PrintWriter(acceptConnection.getOutputStream(),true);
                // BufferedReader will convert the bytes into text for client;
                BufferedReader fromClient = new BufferedReader(new InputStreamReader(acceptConnection.getInputStream()));
                toClient.println("hello from the server");

                Thread.sleep(10);
                
                toClient.flush();
                toClient.close();
                fromClient.close();
                acceptConnection.close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }

    }
}
    public static void main(String[] args) throws IOException {
        Server server = new Server();
        try {
            server.run();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        
        
    }
}

    

