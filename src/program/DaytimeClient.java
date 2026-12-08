package program;

import java.io.*;
import java.net.*;
import java.util.*;
public class DaytimeClient
{
	// Number portu musi byc ten sam co PORT serwera
    // Trzeba dodac zapis portu do pliku i odczyt z pliku
    private static final int SERVICE_PORT = 8080;
    public static void main(String[] args)
    {
        Scanner userInput = new Scanner(System.in);
        System.out.print("Enter IP Address of a machine running the date"
                + " service on port " + SERVICE_PORT + ": ");
        String serverAddress = userInput.nextLine();
        try (Socket socket = new Socket(serverAddress, SERVICE_PORT);
             Scanner networkInput = new Scanner(socket.getInputStream()))
        {
            if (networkInput.hasNextLine())
            {
                String response = networkInput.nextLine();
                System.out.println("Server response: " + response);
            }
        }
        catch (IOException e)
        {
            System.err.println("Communication error: " + e.getMessage());
        }
    }
}