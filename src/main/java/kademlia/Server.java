package kademlia;

import io.grpc.ServerBuilder;

import java.io.IOException;

public class Server {
    public static void main(String[] args) throws IOException, InterruptedException {
        io.grpc.Server server = ServerBuilder.forPort(9090).addService(new KademliaNode()).build();

        server.start();

        System.out.println("Server started at port: " + server.getPort());

        server.awaitTermination();
    }
}
