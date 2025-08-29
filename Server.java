import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    //listens for incoming connections and clients and creates a socket object to communicate
    private ServerSocket serverSocket;

    //responsible for keeping server running
    public Server(ServerSocket serverSocket) {
        this.serverSocket = serverSocket;
    }

    public void startServer() {

        try {

            //while loop that waits for a connection and displays a confirmation message once connection is established
            while (!serverSocket.isClosed()) {

                Socket socket = serverSocket.accept();
                System.out.println("Client connected");
                //client handler is responsible for communicating with the client
                ClientHandler clientHandler = new ClientHandler(socket);

                Thread thread = new Thread(clientHandler);
                thread.start();
            }
        } catch (IOException e) {

        }
    }

    public void closeServerSocket(){
        try {
            if (serverSocket != null) {
                serverSocket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws IOException {

        //will have to change the port number to match what I need
        ServerSocket serverSocket = new ServerSocket(1234);
        Server server = new Server(serverSocket);
        server.startServer();
    }
}
