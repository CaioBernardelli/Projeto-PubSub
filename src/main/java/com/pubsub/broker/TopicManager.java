package com.pubsub.broker;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.pubsub.model.Message;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import com.pubsub.client.ClientHandler;

public class TopicManager {

     // Lista de inscritos por tópico
    private static final Map<String,
            List<ClientHandler>> subscribers
            = new HashMap<>();//Banco de inscritos em memória.


    // Filas de mensagens por tópico
    private static final Map<String,
            BlockingQueue<Message>> queues
            = new HashMap<>();


    // Workers por tópico
    private static final Map<String,
            Thread> workers
            = new HashMap<>();


    // =========================
    // SUBSCRIBE
    // =========================
    public static synchronized void subscribe(
            String topic,
            ClientHandler client
    ) {

        // Cria tópico se não existir
        subscribers.putIfAbsent(
                topic,
                new ArrayList<>()
        );

        // Cria fila do tópico
        queues.putIfAbsent(
                topic,
                new LinkedBlockingQueue<>()//Quando tópico é criado: fila também é criada.
        );

        

        // Adiciona cliente
        subscribers.get(topic).add(client);

        System.out.println(
                "Cliente inscrito no tópico: "
                        + topic
        );

        // Cria worker do tópico
        if (!workers.containsKey(topic)) {

            TopicWorker worker =
                    new TopicWorker(
                            topic,
                            queues.get(topic)
                    );

            Thread workerThread =
                    new Thread(worker);

            workerThread.start();

            workers.put(
                    topic,
                    workerThread
            );

            System.out.println(
                    "Worker criado para tópico: "
                            + topic
            );
        }
    }


    // =========================
    // GET SUBSCRIBERS
    // =========================
    public static synchronized
    List<ClientHandler> getSubscribers(
            String topic
    ) {

        return subscribers.getOrDefault(
                topic,
                new ArrayList<>()
        );
    }


    // =========================
    // PUBLISH
    // =========================
    public static synchronized void publish(
            Message message
    ) {

        String topic = message.getTopic();

        // Verifica se tópico existe
        if (!queues.containsKey(topic)) {

            System.out.println(
                    "Mensagem descartada. "
                            + "Sem inscritos no tópico: "
                            + topic
            );

            return;
        }

        try {

            // Coloca mensagem na fila
            queues.get(topic).put(message);

            System.out.println(
                    "Mensagem adicionada na fila: "
                            + topic
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // =========================
    // UNSUBSCRIBE
    // =========================
    public static synchronized void unsubscribe(
            String topic,
            ClientHandler client
    ) {
//verificar se topico existe 
        if (subscribers.containsKey(topic)) {

            // Remove cliente
            subscribers.get(topic).remove(client);

            System.out.println(
                    "Cliente removido do tópico: "
                            + topic
            );

            // Remove tópico vazio
            if (subscribers.get(topic).isEmpty()) {

                subscribers.remove(topic);

                queues.remove(topic);

                workers.remove(topic);

                System.out.println(
                        "Tópico removido: "
                                + topic
                );
            }
        }
    }
}