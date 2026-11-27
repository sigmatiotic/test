import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;
public class Client {
    static JFrame frame;
    static JPanel messagesPanel;
    static JTextField chatBox;
    static JScrollPane scrollPane;
    static Socket socket;
    static BufferedReader reader;
    static PrintWriter writer;
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            createUI();
            connectToServer();
        });
    }
    static void createUI() {
        frame = new JFrame("My Chat Application");
        frame.setSize(450, 600);
        frame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );
        frame.setLocationRelativeTo(null);
        JPanel mainPanel =
                new JPanel(new BorderLayout());

        mainPanel.setBackground(Color.WHITE);
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(
                new Color(100, 150, 80)
        );
        header.setPreferredSize(
                new Dimension(450, 55)
        );
        JLabel title = new JLabel("  My Chat Application");

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        20
                )
        );
        title.setForeground(Color.WHITE);
        JLabel status =new JLabel("Offline  ");
        status.setForeground(Color.WHITE);
        status.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );
        header.add(
                title,
                BorderLayout.WEST
        );
        header.add(
                status,
                BorderLayout.EAST
        );
        messagesPanel =
                new JPanel();

        messagesPanel.setLayout(
                new BoxLayout(
                        messagesPanel,
                        BoxLayout.Y_AXIS
                )
        );
        messagesPanel.setBackground(
                Color.WHITE
        );
        scrollPane =new JScrollPane( messagesPanel);

        scrollPane.setBorder(
                BorderFactory.createEmptyBorder()
        );
        JPanel inputPanel =new JPanel(new BorderLayout(8, 8));
        inputPanel.setBackground(new Color(240, 240, 240));
        inputPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        10,
                        10,
                        10,
                        10
                )
        );

        chatBox =
                new JTextField();

        chatBox.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );
        JButton sendButton =new JButton("Send");

        sendButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        sendButton.setForeground(
                Color.BLUE
        );

        sendButton.setBackground(
                new Color(50, 100, 180)
        );

        sendButton.setFocusPainted(false);
        inputPanel.add(
                chatBox,
                BorderLayout.CENTER
        );
        inputPanel.add(
                sendButton,
                BorderLayout.EAST
        );

        sendButton.addActionListener(
                e -> sendMessage()
        );
        chatBox.addActionListener(
                e -> sendMessage()
        );

        mainPanel.add(
                header,
                BorderLayout.NORTH
        );

        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        mainPanel.add(
                inputPanel,
                BorderLayout.SOUTH
        );
        frame.add(mainPanel);
        frame.setVisible(true);
    }
    static void connectToServer() {
        try {
            socket =
                    new Socket(
                            "localhost",
                            5001
                    );
            reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    socket.getInputStream()
                            )
                    );
            writer =
                    new PrintWriter(
                            socket.getOutputStream(),
                            true
                    );

            System.out.println(
                    "Connected to server!"
            );
            addMessage(
                    "Connected to server.",
                    false
            );
            Thread receiveThread =
                    new Thread(() -> {
                        try {
                            String message;
                            while (
                                    (message =
                                            reader.readLine())
                                            != null
                            ) {
                                String msg = message;
                                SwingUtilities.invokeLater(
                                        () -> addMessage(
                                                msg,
                                                false
                                        )
                                );
                            }

                        } catch (IOException e) {
                            SwingUtilities.invokeLater(
                                    () -> addMessage(
                                            "Disconnected from server.",
                                            false
                                    )
                            );
                        }
                    });
            receiveThread.start();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Cannot connect to server.\n\n"
                            + "First run Server.java.",
                    "Connection Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    static void sendMessage() {

        String message =
                chatBox.getText().trim();
        if (
                message.isEmpty()
                        || writer == null
        ) {
            return;
        }
        writer.println(message);
        addMessage(
                message,
                true
        );
        chatBox.setText("");
        chatBox.requestFocus();
    }
    static void addMessage(
            String text,
            boolean myMessage) {
        JPanel row =
                new JPanel(
                        new FlowLayout(
                                myMessage
                                        ? FlowLayout.RIGHT
                                        : FlowLayout.LEFT
                        )
                );
        row.setBackground(Color.WHITE);
        JLabel message =
                new JLabel(
                        "<html>"
                                + escapeHTML(text)
                                + "</html>"
                );
        message.setOpaque(true);
        message.setBorder(
                BorderFactory.createEmptyBorder(
                        8,
                        12,
                        8,
                        12
                )
        );
        if (myMessage) {

            message.setBackground(
                    new Color(210, 230, 255)
            );
        } else {

            message.setBackground(
                    new Color(235, 235, 235)
            );
        }
        row.add(message);
        messagesPanel.add(row);
        messagesPanel.revalidate();
        messagesPanel.repaint();
        SwingUtilities.invokeLater(() -> {
            JScrollBar bar =
                    scrollPane.getVerticalScrollBar();

            bar.setValue(
                    bar.getMaximum()
            );
        });
    }

    static String escapeHTML(String text) {

        return text
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\n", "<br>");
    }

    static void closeConnection() {
        try {

            if (socket != null) {
                socket.close();
            }

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}
