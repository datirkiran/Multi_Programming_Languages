import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ServerGUI extends JFrame implements ActionListener
{
    private JTextArea chatArea;
    private JTextField messageField;
    private JButton sendButton;

    private ChatServerX server;

    public ServerGUI()
    {
        setTitle("Chat Server");
        setSize(500,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial",Font.PLAIN,16));

        JScrollPane scrollPane = new JScrollPane(chatArea);

        messageField = new JTextField();

        sendButton = new JButton("Send");
        sendButton.addActionListener(this);

        messageField.addActionListener(this);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(messageField,BorderLayout.CENTER);
        panel.add(sendButton,BorderLayout.EAST);

        add(scrollPane,BorderLayout.CENTER);
        add(panel,BorderLayout.SOUTH);

        setVisible(true);

        try
        {
            chatArea.append("-------------------------------------------------------");
            chatArea.append("------------------ Marvellous Server ------------------");
            chatArea.append("-------------------------------------------------------");

            chatArea.append("Waiting for client...\n");

            server = new ChatServerX();

            chatArea.append("Client Connected.\n\n");

            Thread receiveThread = new Thread(() ->
            {
                try
                {
                    String msg;

                    while((msg = server.receiveMessage()) != null)
                    {
                        chatArea.append("Client : " + msg + "\n");
                    }
                }
                catch(Exception e)
                {
                    chatArea.append("\nConnection Closed.\n");
                }
            });

            receiveThread.start();
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(this,e.getMessage());
        }
    }

    @Override
    public void actionPerformed(ActionEvent e)
    {
        String msg = messageField.getText().trim();

        if(msg.length() == 0)
        {
            return;
        }

        server.sendMessage(msg);

        chatArea.append("You : " + msg + "\n");

        messageField.setText("");
    }

    public static void main(String args[])
    {
        new ServerGUI();
    }
}
