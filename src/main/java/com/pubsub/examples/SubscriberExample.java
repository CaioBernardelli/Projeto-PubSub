package com.pubsub.examples;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class SubscriberExample {

    public static void main(String[] args) {

        try {

            // Conecta ao broker
            Socket socket =
                    new Socket(
                            "localhost",
                            5000
                    );

            // Objeto para enviar mensagens
            PrintWriter writer =
                    new PrintWriter(
                            socket.getOutputStream(),
                            true
                    );

            // Objeto para receber mensagens
            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    socket.getInputStream()
                            )
                    );

            // Inscreve no tópico "chat"
            writer.println(
                    "SUBSCRIBE|chat"
            );

            System.out.println(
                    "Inscrito no tópico chat"
            );

            String msg;

            // Fica esperando mensagens do broker
            while ((msg = reader.readLine()) != null) {

                System.out.println(
                        "Mensagem recebida: "
                                + msg
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}