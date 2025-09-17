package kademlia;

import com.google.protobuf.ByteString;
import generated.Kademlia;
import generated.KademliaServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;

public class KademliaNode extends KademliaServiceGrpc.KademliaServiceImplBase {
    private Node kademliaNode;


    @Override
    public void ping(Kademlia.PeerInfo request, StreamObserver<Kademlia.PeerInfo> responseObserver) {


        ByteString id;
        id = request.getId();
        String ip = request.getIp();
        int port = request.getPort();


        System.out.println("Ping received from Id: " +  id  + " Ip: " + ip + ", Port: " + port);

        Kademlia.PeerInfo.Builder response = Kademlia.PeerInfo.newBuilder()
            .setId(id)
            .setIp(ip)
            .setPort(port);

        responseObserver.onNext(response.build());
        responseObserver.onCompleted();
    }
 /*
    public void sendPingRequest(String targetIp, int targetPort) {

        // Create a gRPC channel to connect to the target node
        ManagedChannel channel = ManagedChannelBuilder.forAddress(targetIp, targetPort)
                .usePlaintext()
                .build();

        // Create a stub for the Kademlia service
        KademliaServiceGrpc.KademliaServiceBlockingStub stub = KademliaServiceGrpc.newBlockingStub(channel);

        // Create a ping request
        Kademlia.PingRequest request = Kademlia.PingRequest.newBuilder()
                .setId(//your node ID
                )
                .setIp(targetIp)
                .setPort(targetPort)
                .build();

        // Send the ping request and receive the response
        Kademlia.PingResponse response = stub.ping(request);

        // Process the ping response
        // You can implement logic here to handle the response from the target node

        // Shutdown the channel after use
        channel.shutdown();
    }
        */

}
