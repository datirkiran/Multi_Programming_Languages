import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ClientGUI extends JFrame implements ActionListener
{
    private JTextArea chatArea;
    private JTextField messageField;
    private JButton sendButton;

    private ChatClientX client;

    public ClientGUI()
    {
        setTitle("Chat Client");
        setSize(500,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 16));

        JScrollPane scrollPane = new JScrollPane(chatArea);

        messageField = new JTextField();
        messageField.addActionListener(this);

        sendButton = new JButton("Send");
        sendButton.addActionListener(this);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(messageField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        setVisible(true);

        try
        {
            chatArea.append("-------------------------------------------------------");
            chatArea.append("------------------ Marvellous Client ------------------");
            chatArea.append("-------------------------------------------------------");
            chatArea.append("Connecting to Server...\n");

            client = new ChatClientX();

            chatArea.append("Connected to Server.\n\n");

            Thread receiveThread = new Thread(() ->
            {
                try
                {
                    String msg;

                    while((msg = client.receiveMessage()) != null)
                    {
                        chatArea.append("Server : " + msg + "\n");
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
            JOptionPane.showMessageDialog(this,
                    "Unable to connect to Server.\n" + e.getMessage());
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

        client.sendMessage(msg);

        chatArea.append("You : " + msg + "\n");

        messageField.setText("");
    }

    public static void main(String args[])
    {
        new ClientGUI();
    }
}
