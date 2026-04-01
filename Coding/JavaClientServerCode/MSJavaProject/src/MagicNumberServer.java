import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class MagicNumberServer {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(5001);
            System.out.println("Server started. Waiting for client... ");
            Socket socket = serverSocket.accept();
            System.out.println("Client Connected");
            BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            // PrintWriter pw = new PrintWriter(socket.getOutputStream(), true);

            int sum=0, t, num = Integer.parseInt(br.readLine());
            //Logic of magic number.
            System.out.println("Received number: "+num);
            sum = num;
            while(sum > 9){
                for(t = sum, sum = 0 ; t > 0; sum += t %10, t/=10);
            }
            if(sum == 1){
                System.out.println("Received number is a magic number");
            }
            else{
                System.out.println("Received number is not a magic number");
            }
            socket.close();
            serverSocket.close();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}
