package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class UDPServer {

    private static final Logger logger = LogManager.getLogger(UDPServer.class);
    private static final int PORT = 5000;
    private static final int THREAD_POOL_SIZE = 5;

    public static void main(String[] args) {

        ExecutorService executorService = Executors.newFixedThreadPool(THREAD_POOL_SIZE);

        try (DatagramSocket socket = new DatagramSocket(PORT)) {

            logger.info("UDP Server started on port {}", PORT);
            byte[] buffer = new byte[1024];

            while (true) {

                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);

                logger.info("New request received from {}:{}",
                        packet.getAddress(), packet.getPort());

                executorService.execute(new UDPRequestHandler(socket, packet));
            }

        } catch (Exception e) {
            logger.error("Server error", e);
        }
    }
}
