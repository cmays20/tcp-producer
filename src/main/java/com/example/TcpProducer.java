package com.example;

import io.quarkus.scheduler.Scheduled;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.io.OutputStream;
import java.io.PrintStream;
import java.net.Socket;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicLong;

@ApplicationScoped
public class TcpProducer {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
    private static final PrintStream OUT = System.out;

    @ConfigProperty(name = "tcp.producer.host")
    String host;

    @ConfigProperty(name = "tcp.producer.port")
    int port;

    private final AtomicLong messageCount = new AtomicLong(0);

    @Scheduled(every = "1s")
    void sendMessage() {
        long seq = messageCount.incrementAndGet();
        String timestamp = LocalDateTime.now().format(FORMATTER);
        String message = "Message #" + seq + " at " + timestamp;

        try (Socket socket = new Socket(host, port)) {
            OutputStream os = socket.getOutputStream();
            os.write((message + "\n").getBytes());
            os.flush();
            OUT.println("[SUCCESS] Sent: " + message + " -> " + host + ":" + port);
        } catch (Exception e) {
            OUT.println("[FAILURE] Could not send: " + message + " -> " + host + ":" + port + " | " + e.getMessage());
        }
    }
}
