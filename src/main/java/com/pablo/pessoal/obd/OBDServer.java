package com.pablo.pessoal.obd;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;


public class OBDServer {

    private final ServerSocket serverSocket;
    private final InputWriter inputStream;
    private final OutputRead outputStream;
    private final List<Socket> sockets = new ArrayList<>();

    public OBDServer(int port) throws IOException {
        serverSocket = new ServerSocket(port);

        this.inputStream = new InputWriter();
        this.outputStream = new OutputRead();

        // thread que aceita conexões
        new Thread(() -> {
            while (true) {
                try {
                    Socket socket = serverSocket.accept();
                    sockets.add(socket);
                    accept(socket);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }).start();
    }

    public InputStream getInputStream(){
        return inputStream.getInputStream();
    }

    public OutputStream getOutputStream(){
        return outputStream.getOutputStream();
    }

    private void accept(Socket socket) {
        new Thread(() -> {
            try (InputStream input = socket.getInputStream()) {
                byte[] buff = new byte[1024];
                int bytes;
                while ((bytes = input.read(buff)) > -1) {
                    inputStream.write(buff, 0, bytes);
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }).start();
    }


    private static class InputWriter{

        private final PipedInputStream inputStream;
        private final PipedOutputStream outputStream;

        public InputWriter() throws IOException {
            this.inputStream = new PipedInputStream();
            this.outputStream = new PipedOutputStream(this.inputStream);
        }

        public InputStream getInputStream() {
            return inputStream;
        }

        public void write(byte[] bytes, int s, int l) throws IOException {
            this.outputStream.write(bytes, s, l);
            this.outputStream.flush();
        }
    }


    private static class OutputRead{

        private final PipedInputStream inputStream;
        private final PipedOutputStream outputStream;

        public OutputRead() throws IOException {
            this.outputStream = new PipedOutputStream();
            this.inputStream = new PipedInputStream(this.outputStream);
        }

        public OutputStream getOutputStream() {
            return outputStream;
        }

        public int read(byte[] bytes) throws IOException {
            return this.inputStream.read(bytes);
        }
    }
}
