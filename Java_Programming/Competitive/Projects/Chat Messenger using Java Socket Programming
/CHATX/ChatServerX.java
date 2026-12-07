import java.io.*;
import java.net.*;

public class ChatServerX
{
    private ServerSocket serverSocket;
    private Socket socket;
    private BufferedReader in;
    private PrintStream out;

    public ChatServerX() throws Exception
    {
        serverSocket = new ServerSocket(5200);
        System.out.println("-------------------------------------------------------");
        System.out.println("------------------ Marvellous Server ------------------");
        System.out.println("-------------------------------------------------------");
        System.out.println("Server is waiting...");

        socket = serverSocket.accept();
        System.out.println("Client Connected.");

        in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        out = new PrintStream(socket.getOutputStream());
    }

    public void sendMessage(String message)
    {
        out.println(message);
    }

    public String receiveMessage() throws IOException
    {
        return in.readLine();
    }

    public void closeConnection() throws IOException
    {
        if(in != null)
            in.close();

        if(out != null)
            out.close();

        if(socket != null)
            socket.close();

        if(serverSocket != null)
            serverSocket.close();
    }
}