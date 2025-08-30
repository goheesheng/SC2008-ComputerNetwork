import java.net.*;
import java.io.*;
import java.util.*;

public class Rfc865UdpServer {
    private static final int QOTD_PORT = 17;
    
    // Array of quotes to serve
    private static String[] quotes = {
        "The only way to do great work is to love what you do. - Steve Jobs",
        "Life is what happens to you while you're busy making other plans. - John Lennon", 
        "The future belongs to those who believe in the beauty of their dreams. - Eleanor Roosevelt",
        "It is during our darkest moments that we must focus to see the light. - Aristotle",
        "The way to get started is to quit talking and begin doing. - Walt Disney",
        "Don't let yesterday take up too much of today. - Will Rogers",
        "You learn more from failure than from success. Don't let it stop you. Failure builds character."
    };
    
    public static void main(String[] argv) {
        //
        // 1. Open UDP socket at well-known port
        //
        DatagramSocket socket = null;
        Random random = new Random();
        
        try {
            socket = new DatagramSocket(QOTD_PORT);
            System.out.println("RFC 865 UDP Server started on port " + QOTD_PORT);
            
            while (true) {
                try {
                    //
                    // 2. Listen for UDP request from client
                    //
                    byte[] buffer = new byte[1024];
                    DatagramPacket request = new DatagramPacket(buffer, buffer.length);
                    socket.receive(request);
                    
                    // Log the client request
                    String clientData = new String(request.getData(), 0, request.getLength());
                    System.out.println("Request from " + request.getAddress() + 
                                     ":" + request.getPort() + " - " + clientData);
                    
                    //
                    // 3. Send UDP reply to client
                    //
                    String quote = quotes[random.nextInt(quotes.length)];
                    // Ensure quote is under 512 characters as per RFC 865
                    if (quote.length() > 512) {
                        quote = quote.substring(0, 509) + "...";
                    }
                    
                    byte[] replyData = quote.getBytes();
                    DatagramPacket reply = new DatagramPacket(
                        replyData, 
                        replyData.length, 
                        request.getAddress(), 
                        request.getPort()
                    );
                    socket.send(reply);
                    
                } catch (IOException e) {
                    System.err.println("Error handling client: " + e.getMessage());
                }
            }
        } catch (SocketException e) {
            System.err.println("Could not create socket on port " + QOTD_PORT + ": " + e.getMessage());
        } finally {
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        }
    }
}
