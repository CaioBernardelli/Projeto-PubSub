package com.pubsub.examples;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class SubscriberChat {

    public static void main(String[] args) {

        try {

            // Conecta ao broker
            Socket socket =
                    new Socket(
                            "localhost",
                            5000
                    );

            // Envia mensagens
            PrintWriter writer =
                    new PrintWriter(
                            socket.getOutputStream(),
                            true
                    );

            // Recebe mensagens
            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    socket.getInputStream()
                            )
                    );

            // Inscreve no tópico
            writer.println(
                    "SUBSCRIBE|chat"
            );

            System.out.println(
                    "Inscrito no tópico chat"
            );

            // Thread para receber mensagens
            Thread receiver =
                    new Thread(() -> {

                        try {

                            String msg;

                            while ((msg = reader.readLine()) != null) {

                                System.out.println(
                                        "Mensagem recebida: "
                                                + msg
                                );
                            }

                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    });

            receiver.start();

            // Espera ENTER para sair
            System.out.println(
                    "Pressione ENTER para cancelar inscrição..."
            );

            System.in.read();

            // Remove inscrição
            writer.println(
                    "UNSUBSCRIBE|chat"
            );

            System.out.println(
                    "Inscrição removida."
            );

            socket.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}