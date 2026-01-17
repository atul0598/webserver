import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;

public class Client {

    public Runnable getRunnable(){
        return new Runnable(){
            public void run(){
                int port=8010;
                try {
                    InetAddress address = InetAddress.getByName("localhost");
                    Socket socket = new Socket(address,port);
                    try ( 
                        PrintWriter toServer = new PrintWriter(socket.getOutputStream());
                        BufferedReader fromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    ){
                        toServer.println("hello from client"+ socket.getLocalSocketAddress());
                        String line = fromServer.readLine();
                        System.out.println("Response from server"+line);
                    }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
            }
        };
    }


    public static void main(String [] args){
      Client client = new Client();
      try {
           for(int i=0;i<=100;i++){
        Thread thread= new Thread(client.getRunnable());
        thread.start();
      }
      } catch (Exception ex) {
        ex.printStackTrace();
      }

    } 

}

