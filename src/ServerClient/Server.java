package ServerClient;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;

public class Server {
    public static ArrayList<Connection> connections = new ArrayList<>();

    
    public static HashMap<String, String> usersMap = new HashMap<>();

    public static void main(String[] args) {
        int port = 8080;
        
        loadUsers("users.txt");

        System.out.println("Lancement du serveur sur le port " + port);

        try (ServerSocket serv = new ServerSocket(port)) {
            while (true) {
                Socket clientSocket = serv.accept();
                System.out.println("Nouvelle tentative de connexion...");

                Connection c = new Connection(clientSocket);
                	c.start();
            }
        } 
        
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadUsers(String filepath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filepath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(":");
                
                if (parts.length == 2) {
                    usersMap.put(parts[0], parts[1]);
                }
            }
            System.out.println("Utilisateurs chargés : " + usersMap.size());
        } catch (IOException e) {
            System.err.println("Erreur : Impossible de lirs users.txt !");
        }
    }

    public static void broadcast(String message) {
        synchronized (connections) { 
            for (Connection c : connections) {
                c.send(message);
            }
        }
    }

    
    
    public static void removeClient(Connection c) {
        synchronized (connections) {
            connections.remove(c);
            System.out.println("Client retiré de la liste");
        }
        broadcast(">>> " + c.getClientName() + " a quitté le chat");
    }
}