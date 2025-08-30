import java.net.*;
import java.io.*;

/**
 * Name: Goh Ee Sheng
 * Group: SCS1
 * IP Address: YourClientIPAddress
 */
public class Rfc865UdpClient {
    private static final int QOTD_PORT = 17;
    
    public static void main(String[] argv) {
        //
        // 1. Open UDP socket
        //
        DatagramSocket socket = null;
        
        try {
            socket = new DatagramSocket();
            
            // Determine server address
            String serverHost = (argv.length > 0) ? argv[0] : "localhost";
            InetAddress serverAddress = InetAddress.getByName(serverHost);
            
            // Get local IP address for the message
            String localIP = InetAddress.getLocalHost().getHostAddress();
            
            //
            // 2. Send UDP request to server
            //
            String message = "Goh Ee Sheng, SCS1, " + localIP;
            byte[] requestData = message.getBytes();
            
            DatagramPacket request = new DatagramPacket(
                requestData, 
                requestData.length, 
                serverAddress, 
                QOTD_PORT
            );
            
            System.out.println("Sending request to " + serverHost + ":" + QOTD_PORT);
            System.out.println("Message: " + message);
            socket.send(request);
            
            //
            // 3. Receive UDP reply from server
            //
            byte[] buffer = new byte[1024]; // Buffer for receiving quote
            DatagramPacket reply = new DatagramPacket(buffer, buffer.length);
            socket.receive(reply);
            
            String quote = new String(reply.getData(), 0, reply.getLength());
            System.out.println("\nQuote of the Day received:");
            System.out.println("\"" + quote + "\"");
            System.out.println("\nServer: " + reply.getAddress() + ":" + reply.getPort());
            
        } catch (SocketException e) {
            System.err.println("Socket creation error: " + e.getMessage());
        } catch (UnknownHostException e) {
            System.err.println("Unknown host: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Communication error: " + e.getMessage());
        } finally {
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        }
    }
}
