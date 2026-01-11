package tcp;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import jna.JnaManager;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {

    private final Socket clientSocket;

    public ClientHandler(Socket socket) {
        this.clientSocket = socket;
    }

    @Override
    public void run() {
        try (PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {

            Gson gson = new Gson();
            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                try {
                    // Пытаемся десериализовать входящую строку в LruData
                    LruData data = gson.fromJson(inputLine, LruData.class);
                    if (data != null && data.array_of_incoming_pages() != null) {
                        // Если успешно, вызываем LRU и отправляем результат
                        String result = JnaManager.runLruAlgorithm(
                            data.amount_of_pages_in_memory(),
                            data.array_of_incoming_pages()
                        );
                        out.println(result);
                    } else {
                        out.println("Ошибка: неверный формат данных. Ожидался JSON с полями 'amount_of_pages_in_memory' и 'array_of_incoming_pages'.");
                    }
                } catch (JsonSyntaxException e) {
                    // Если это не JSON, обрабатываем как эхо-сообщение
                    out.println("Эхо: " + inputLine);
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка в обработчике клиента: " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
            }
            System.out.println("Клиент отключился: " + clientSocket.getInetAddress());
        }
    }
}
