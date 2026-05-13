package com.pubsub.broker;

import java.net.ServerSocket;
import java.net.Socket;

import com.pubsub.client.ClientHandler;

public class BrokerServer {
    public static void main(String[] args) {

        try {
//Abre servidor TCP na porta 5000.
            ServerSocket serverSocket =
                    new ServerSocket(5000);

            System.out.println(
                    "Broker iniciado na porta 5000"
            );
//esperando clientes / Loop infinito.;
            while (true) {
//Espera cliente conectar.
   System.out.println(
                        "esperando cliente se conectar"
                );
                  System.out.println("\n==============================");
                Socket socket =
                        serverSocket.accept();//quando o cliente se connecta retorna um socket

                System.out.println(
                        "Novo cliente conectado \n=============================="
                );
//chama a class que vai conversar com um cliente - objeto 
                ClientHandler clientHandler =
                        new ClientHandler(socket);
// Cria processamento paralelo. cliente 1 threda 1
                Thread thread =
                        new Thread(clientHandler); 

                thread.start(); //run() do ClientHandler começa executar.
                System.out.println("\n==============================");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
