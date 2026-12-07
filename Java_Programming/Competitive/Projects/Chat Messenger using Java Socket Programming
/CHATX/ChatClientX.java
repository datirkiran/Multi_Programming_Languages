import java.io.*;
import java.net.*;

public class ChatClientX
{
    private Socket socket;
    private BufferedReader in;
    private PrintStream out;

    // Constructor - Connect to Server
    public ChatClientX() throws Exception
    {
        socket = new Socket("localhost", 5200);

        System.out.println("-------------------------------------------------------");
        System.out.println("------------------ Marvellous Client ------------------");
        System.out.println("-------------------------------------------------------");

        System.out.println("Connected to Server.");

        in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        out = new PrintStream(socket.getOutputStream());
    }

    // Send message to Server
    public void sendMessage(String message)
    {
        out.println(message);
    }

    // Receive message from Server
    public String receiveMessage() throws IOException
    {
        return in.readLine();
    }

    // Close connection
    public void closeConnection() throws IOException
    {
        if(in != null)
            in.close();

        if(out != null)
            out.close();

        if(socket != null)
            socket.close();
    }
}