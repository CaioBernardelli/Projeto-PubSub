package com.pubsub.broker;

import java.net.ServerSocket;
import java.net.Socket;

import com.pubsub.client.ClientHandler;

public class BrokerServer {
    public static void main(String[] args) {

        try {

            ServerSocket serverSocket =
                    new ServerSocket(5000);

            System.out.println(
                    "Broker iniciado na porta 5000"
            );

            while (true) {

                Socket socket =
                        serverSocket.accept();

                System.out.println(
                        "Novo cliente conectado"
                );

                ClientHandler clientHandler =
                        new ClientHandler(socket);

                Thread thread =
                        new Thread(clientHandler);

                thread.start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
