package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class UDPClient {

    private static final Logger logger = LogManager.getLogger(UDPClient.class);
    private static final String SERVER_ADDRESS = "localhost";
    private static final int SERVER_PORT = 5000;

    public static void main(String[] args) {

        try (DatagramSocket socket = new DatagramSocket();
             Scanner scanner = new Scanner(System.in)) {

            logger.info("UDP Client started");

            while (true) {

                System.out.print("Enter message (or 'exit'): ");
                String message = scanner.nextLine();

                if (message.equalsIgnoreCase("exit")) {
                    break;
                }

                byte[] buffer = message.getBytes(StandardCharsets.UTF_8);

                DatagramPacket packet = new DatagramPacket(
                        buffer,
                        buffer.length,
                        InetAddress.getByName(SERVER_ADDRESS),
                        SERVER_PORT
                );

                socket.send(packet);
                logger.info("Message sent to server");

                byte[] responseBuffer = new byte[1024];
                DatagramPacket responsePacket = new DatagramPacket(responseBuffer, responseBuffer.length);

                socket.receive(responsePacket);

                String response = new String(responsePacket.getData(), 0,
                        responsePacket.getLength(), StandardCharsets.UTF_8);

                logger.info("Response received: {}", response);
                System.out.println("Server says: " + response);
            }

        } catch (Exception e) {
            logger.error("Client error", e);
        }
    }
}
