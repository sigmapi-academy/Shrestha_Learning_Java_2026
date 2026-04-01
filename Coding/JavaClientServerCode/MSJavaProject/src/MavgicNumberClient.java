import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;

public class MavgicNumberClient {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5001);
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            PrintWriter pw = new PrintWriter(socket.getOutputStream(), true);
            // BufferedReader buffSocket = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            System.out.println("Enter any integer value: ");
            int num = Integer.parseInt(br.readLine());
            pw.println(num);

            String response = br.readLine(); //used for waiting on client side
            System.out.println(response);
            socket.close();
        } catch (UnknownHostException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
            
    }
}
