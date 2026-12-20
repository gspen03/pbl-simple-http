// import java.io.BufferedReader;
import java.io.IOException;
// import java.io.InputStreamReader;
import java.util.Date;

import java.net.ServerSocket;
import java.net.Socket;

public class SimpleHTTPServer
{
    public static void main(String[] args) throws Exception
    {
        ServerSocket server = new ServerSocket(8080);
        System.out.println("Listening for connection on port 8080...");

        // spin forever
        while(true)
        {
            // 1. Read HTTP request from the client socket
            // 2. Prepare an HTTP response
            // 3. Send HTTP response to the client
            // 4. Close the socket


            // 1.
            /*
            Socket clientSocket = server.accept();

            InputStreamReader isr = new InputStreamReader(clientSocket.getInputStream());
            BufferedReader reader = new BufferedReader(isr);
            String line = reader.readLine();

            while(!line.isEmpty())
            {
                System.out.println(line);
                line = reader.readLine();
            }
            */

            // 2
            try(Socket socket = server.accept())
            {
                Date today = new Date();
                String httpResponse = "HTTP/1.1 200 OK\r\n\r\n" + today;
                socket.getOutputStream()
                        .write(httpResponse.getBytes("UTF-8"));
            }
        }
    }
}
