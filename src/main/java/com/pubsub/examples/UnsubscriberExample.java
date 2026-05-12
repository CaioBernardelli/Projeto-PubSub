package com.pubsub.examples;

import java.io.PrintWriter;
import java.net.Socket;

public class UnsubscriberExample {
    public static void main(String[] args) {

        try {

            Socket socket =
                    new Socket(
                            "localhost",
                            5000
                    );

            PrintWriter writer =
                    new PrintWriter(
                            socket.getOutputStream(),
                            true
                    );

            writer.println(
                    "UNSUBSCRIBE|chat"
            );

            System.out.println(
                    "Removido do tópico chat"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
