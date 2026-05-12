package com.pubsub.examples;

import java.io.PrintWriter;
import java.net.Socket;

import java.io.PrintWriter;
import java.net.Socket;

public class PublisherExample {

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

            // Publica mensagem no tópico "chat"
            writer.println(
                    "PUBLISH|chat|{\"msg\":\"Olá pessoal\"}"
            );

            System.out.println(
                    "Mensagem publicada"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}