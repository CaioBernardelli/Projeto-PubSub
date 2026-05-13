package com.pubsub.client;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;
import java.io.PrintWriter;
import java.util.List;
import com.pubsub.model.Message;

import com.pubsub.broker.TopicManager;

public class ClientHandler implements Runnable  {
    
      // Socket que representa a conexão com o cliente
    private Socket socket;

    // Objeto para enviar mensagens ao cliente
    private PrintWriter writer; //Broker enviar mensagens ao cliente.


    // Construtor
    public ClientHandler(Socket socket) {
        this.socket = socket;
    }


    @Override
    public void run() {

        try {

            // Objeto responsável por ler mensagens do cliente
            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    socket.getInputStream()//pega os dados que chegam pela rede 
                            )
                    );

            // Objeto responsável por enviar mensagens ao cliente//Permite ao Broker:responder;enviar mensagens;publicar aos inscritos.
            writer = new PrintWriter(
                    socket.getOutputStream(),
                    true
            );

            String message;

            // Loop infinito esperando mensagens
            while ((message = reader.readLine()) != null) {

                System.out.println(
                        "Recebido: " + message
                );

                /*
                   Exemplo de mensagem:

                   SUBSCRIBE|chat

                   ou

                   PUBLISH|chat|{"msg":"oi"}
                 */

                // Divide a mensagem usando |
                String[] parts =
                        message.split("\\|");

                // Primeiro campo = comando
                String command = parts[0];


                // =========================
                // SUBSCRIBE
                // =========================
                if (command.equals("SUBSCRIBE")) {

                    // Nome do tópico
                    String topic = parts[1];

                    // Inscreve cliente no tópico
                    TopicManager.subscribe(
                            topic,
                            this
                    );

                    System.out.println(
                            "Cliente inscrito em: "
                                    + topic
                    );
                }
                else if (command.equals("UNSUBSCRIBE")) {

                   String topic = parts[1]; 
                    TopicManager.unsubscribe(//remove cliente 
                     topic,
                     this
                    );
                }

                // =========================
                // PUBLISH
                // =========================
                else if (command.equals("PUBLISH")) {

                    // Nome do tópico
                    String topic = parts[1];

                    // Conteúdo da mensagem
                    String content = parts[2];

                    System.out.println(
                            "Publicação no tópico: "
                                    + topic
                    );

                    // Busca inscritos no tópico
                    List<ClientHandler> clients =
                            TopicManager.getSubscribers(topic);

                    // Verifica se existe alguém inscrito
                    if (clients.isEmpty()) {

                        send(
                                "Nenhum cliente inscrito no tópico: "
                                        + topic
                        );
                    }

                    else {

                        // Envia mensagem para todos inscritos
                        Message msg =
                            new Message(
                                 topic,
                                 content           
                            );

                        TopicManager.publish(msg);
    
                    }
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Cliente desconectado."
            );
        }
    }


    // Método responsável por enviar mensagens ao cliente
    public void send(String msg) {

        writer.println(msg);
    }
}
