package ServerClient;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Main2025 {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("127.0.0.1", 8080);
            
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            Scanner scanner = new Scanner(System.in);

            System.out.println("Connecté au serveur ! Suivez les instructions :");

            Thread listener = new Thread(() -> {
                try {
                    String serverMsg;
                    while ((serverMsg = in.readLine()) != null) {
                        System.out.println(serverMsg);
                    }
                }
                
                catch (Exception e) {
                    System.out.println("Serveur déconnecté");
                    System.exit(0); 
                }
            });
            listener.start();

            // Boucle principale pour ÉCRIRE
            while (true) {
                String msg = scanner.nextLine();
                out.println(msg);
                
                if (msg.equals("\\quit") || msg.equals("exit")) {
                    break; 
                }
            }
            
            socket.close();
            scanner.close();
            System.out.println("Application fermée");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}