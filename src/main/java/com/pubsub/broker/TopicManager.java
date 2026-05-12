package com.pubsub.broker;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.pubsub.client.ClientHandler;

public class TopicManager {

    private static final Map<String,
            List<ClientHandler>> subscribers
            = new HashMap<>();


    public static synchronized void subscribe(
            String topic,
            ClientHandler client
    ) {

        subscribers.putIfAbsent(
                topic,
                new ArrayList<>()
        );

        subscribers.get(topic).add(client);

        System.out.println(
                "Cliente inscrito no tópico: "
                        + topic
        );
    }


    public static synchronized List<ClientHandler>
    getSubscribers(String topic) {

        return subscribers.getOrDefault(
                topic,
                new ArrayList<>()
        );
    }
    public static synchronized void unsubscribe(
        String topic,
        ClientHandler client
) {

    // Verifica se tópico existe
    if (subscribers.containsKey(topic)) {

        // Remove cliente da lista
        subscribers.get(topic).remove(client);

        System.out.println(
                "Cliente removido do tópico: "
                        + topic
        );

        // Verifica se lista ficou vazia
        if (subscribers.get(topic).isEmpty()) {

            // Remove tópico
            subscribers.remove(topic);

            System.out.println(
                    "Tópico removido: "
                            + topic
            );
        }
    }
}
}
