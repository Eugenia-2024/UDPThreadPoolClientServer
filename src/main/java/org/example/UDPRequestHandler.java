package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;

public class UDPRequestHandler implements Runnable {

    private static final Logger logger = LogManager.getLogger(UDPRequestHandler.class);

    private final DatagramSocket socket;
    private final DatagramPacket packet;

    public UDPRequestHandler(DatagramSocket socket, DatagramPacket packet) {
        this.socket = socket;
        this.packet = packet;
    }

    @Override
    public void run() {

        try {
            String received = new String(packet.getData(), 0, packet.getLength(), StandardCharsets.UTF_8);

            logger.info("Processing message: {}", received);

            // Simulación de procesamiento
            String response = "Server response: " + received.toUpperCase();

            byte[] responseBytes = response.getBytes(StandardCharsets.UTF_8);

            DatagramPacket responsePacket = new DatagramPacket(
                    responseBytes,
                    responseBytes.length,
                    packet.getAddress(),
                    packet.getPort()
            );

            socket.send(responsePacket);

            logger.info("Response sent to client");

        } catch (Exception e) {
            logger.error("Error handling request", e);
        }
    }
}
