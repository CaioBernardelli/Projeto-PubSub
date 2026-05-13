package com.pubsub.broker;

import com.pubsub.client.ClientHandler;
import com.pubsub.model.Message;

import java.util.List;
import java.util.concurrent.BlockingQueue;

public class TopicWorker implements Runnable {

    private String topic;

    private BlockingQueue<Message> queue;

    public TopicWorker(
            String topic,
            BlockingQueue<Message> queue
    ) {

        this.topic = topic;
        this.queue = queue;
    }

    @Override
    public void run() {

        try {

            while (true) {

                // Espera mensagem na fila
                Message msg = queue.take();

                System.out.println(
                        "Processando mensagem do tópico: "
                                + topic
                );

                // Busca inscritos
                List<ClientHandler> clients =
                        TopicManager.getSubscribers(topic);

                // Envia para todos inscritos
                for (ClientHandler client : clients) {

                    client.send(
                            "Mensagem no tópico "
                                    + topic
                                    + ": "
                                    + msg.getContent()
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}