package program;

import java.io.*;
import java.net.*;
import java.util.*;


// Przyklad z Wykladu Profesora Gratkowskiego - wyk 13-14
public class DaytimeServer {
	
    private static int PORT = 8080;
    public static void main(String[] args)
    {
    	Scanner scanner = new Scanner(System.in);
    	
    	System.out.println("Serwer rusza!");
    	System.out.println("Konfiguracja!");
    	System.out.println();
    	System.out.println("Podaj Port: ");
    	PORT = scanner.nextInt();
    	System.out.println("Serwer nasluchuje na porcie: " + PORT);
        try (ServerSocket serverSocket = new ServerSocket(PORT))
        {
            while (true) {
                try (Socket clientSocket = serverSocket.accept();
                     PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true))
                {
                    out.println(new Date());
                } 
                catch (IOException e) 
                {
                    System.err.println("Error handling client connection:" + e.getMessage());
                }
            }
        }
        catch (IOException e) 
        {
            System.err.println("Could not listen on port "
                    + PORT + ": " + e.getMessage());
        }
    }
}
