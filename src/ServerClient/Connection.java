package ServerClient;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Connection extends Thread {
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private String username = ""; 

    public Connection(Socket socket) {
        this.socket = socket;
        try {
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getClientName() {
        return username;
    }

    public void run() {
        try {
            out.println("Veuillez entrer votre LOGIN :");
            String login = in.readLine();
            
            out.println("Veuillez entrer votre PASSWORD :");
            String password = in.readLine();

            if (login != null && Server.usersMap.containsKey(login) && Server.usersMap.get(login).equals(password)) {
                out.println("Connexion réussie ! Tapez \\quit pour partir.");
                this.username = login;
                
                synchronized (Server.connections) {
                    Server.connections.add(this);
                }
                Server.broadcast(">>>>" + username + " vient de rejoindre le chat");
            } else {
                out.println("Erreur d'identification Au revoir");
                socket.close();
                return; // arrêt du thread
            }

            String message;
            while ((message = in.readLine()) != null) {
                if (message.equals("\\quit") || message.equals("exit")) { 
                    break; // On sort de la boucle while
                }
                
                // Diffusion du message
                Server.broadcast(username + " : " + message);
            }
            
        } catch (IOException e) {
            System.out.println("connexion interrompue avec " + username);
        } 
        finally {
            Server.removeClient(this); // 
            
            
            try {
                socket.close(); 
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    public void send(String msg) {
        out.println(msg);
    }
}