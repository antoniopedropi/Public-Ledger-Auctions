package kademlia;

import com.google.protobuf.ByteString;
import generated.Kademlia;
import generated.KademliaServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Server;
import io.grpc.ServerBuilder;
import io.grpc.stub.StreamObserver;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static kademlia.Node.byteArrayToBitString;

public class Server4Test extends KademliaServiceGrpc.KademliaServiceImplBase {
    private final Node KademliaNode;
    private final ExecutorService executorService = Executors.newCachedThreadPool();

    public Server4Test(String address, int port, byte[] uID) throws NoSuchAlgorithmException, UnknownHostException {
        this.KademliaNode = new Node(address, port, uID);
    }

    @Override
    public void ping(Kademlia.PeerInfo request, StreamObserver<Kademlia.PeerInfo> responseObserver) {
        executorService.submit(() -> {
            byte[] id = request.getId().toByteArray();
            String ip = request.getIp();
            int port = request.getPort();
            //System.out.println("Request id: " + byteArrayToBitString(id));
            //System.out.println("MY id: " + byteArrayToBitString(KademliaNode.getNodesInfo().getID()));
            if(byteArrayToBitString(id).equals(byteArrayToBitString(KademliaNode.getNodesInfo().getID()))){
                System.out.println("MATCH");
            }else{
                System.out.println("NO MATCH");
            }

            //System.out.println("Ping Request received from:  " + byteArrayToBitString(id) + "\n" + ip + " " + port);


            byte[] myid = KademliaNode.getNodesInfo().getID();
            int myport = KademliaNode.getNodesInfo().getPort();
            String myip = KademliaNode.getNodesInfo().getAddress().toString();
            Kademlia.PeerInfo.Builder response = Kademlia.PeerInfo.newBuilder()
                    .setId(ByteString.copyFrom(myid))
                    .setIp(myip)
                    .setPort(myport);

            responseObserver.onNext(response.build());
            responseObserver.onCompleted();
        });
    }

    @Override
    public void findNode(Kademlia.NodeID request, StreamObserver<Kademlia.PeerList> responseObserver) {
        executorService.submit(() -> {
            //System.out.println("HELLO FROM SV");
            ByteString findId = request.getId();

            System.out.println(byteArrayToBitString(findId.toByteArray()));

            RoutingTable routingTable = this.KademliaNode.getRoutingTable();
            //byte[] currNodeID = this.KademliaNode.getNodesInfo().getID();
            //System.out.println("HELLO FROM SV2");

            List<RoutingAddress> nearnodes = routingTable.getNearestNodes(findId.toByteArray());
            //System.out.println("HELLO FROM SV3");

            for(RoutingAddress addr : nearnodes){
                addr.printRoutingAddress();
            }
            // For demonstration purposes, let's create a sample list of near nodes
            List<Kademlia.PeerInfo> nearNodesList = new ArrayList<>();

            // Populate nearNodesList with some sample data (you would implement your logic here)
            // For example:
            for (RoutingAddress n : nearnodes) {
                nearNodesList.add(Kademlia.PeerInfo.newBuilder().setId(ByteString.copyFrom(n.getID())).setIp(String.valueOf(n.getAddress())).setPort(n.getPort()).build());
            }
            //nearNodesList.add(Kademlia.PeerInfo.newBuilder().setId("node1").setIp("192.168.1.1").setPort(9090).build());
            //nearNodesList.add(Kademlia.PeerInfo.newBuilder().setId("node2").setIp("192.168.1.2").setPort(9091).build());

            // Build the response containing the list of near nodes
            Kademlia.PeerList response = Kademlia.PeerList.newBuilder().addAllNearNodes(nearNodesList).build();

            // Send the response back to the client
            responseObserver.onNext(response);
            responseObserver.onCompleted();
        });
    }

    @Override
    public void store(Kademlia.StoreRequest request, StreamObserver<Kademlia.StoreResponse> responseObserver) {
        executorService.submit(() -> {
            System.out.println("BEFORE STORAGE RPC:");
            KademliaNode.printStorage();
    
            byte[] key = request.getKey().toByteArray();
            String value = request.getValue();

            KademliaNode.doStore(key, value);

            Kademlia.StoreResponse.Builder response = Kademlia.StoreResponse.newBuilder();
            response.setSuccess(true);

            responseObserver.onNext(response.build());
            responseObserver.onCompleted();

            System.out.println("AFTER STORAGE RPC:");
            KademliaNode.printStorage();

        });
    }

    public void sendPingRequest(byte[] targetId, String targetIp, int targetPort) {

        // Create a gRPC channel to connect to the target node
        ManagedChannel channel = ManagedChannelBuilder.forAddress(targetIp, targetPort)
                .usePlaintext()
                .build();

        // Create a stub for the Kademlia service
        KademliaServiceGrpc.KademliaServiceBlockingStub stub = KademliaServiceGrpc.newBlockingStub(channel);

        // Create a ping request
        Kademlia.PeerInfo request = Kademlia.PeerInfo.newBuilder()
                .setId(ByteString.copyFrom(targetId))
                .setIp(targetIp)
                .setPort(targetPort)
                .build();

        // Send the ping request and receive the response
        Kademlia.PeerInfo response = stub.ping(request);

        // Process the ping response
        // You can implement logic here to handle the response from the target node
        if (response != null) {
            // Assuming PeerInfo has additional fields indicating status or other information
            ByteString peerId = response.getId();
            String peerIp = response.getIp();
            int peerPort = response.getPort();

            // Optionally, perform additional actions based on the response
            // For example, you might update your local routing table with the information received

            System.out.println("Ping response received from peer: " + peerId + " at " + peerIp + ":" + peerPort);
        } else {
            // Handle the case where no response is received
            System.out.println("No response received from the target node.");
        }
        // Shutdown the channel after use
        channel.shutdown();
    }

    public void sendFindNodeRequest(byte[] targetId, String targetIp, int targetPort, byte[] findId) {

        // Create a gRPC channel to connect to the target node
        ManagedChannel channel = ManagedChannelBuilder.forAddress(targetIp, targetPort)
                .usePlaintext()
                .build();

        // Create a stub for the Kademlia service
        KademliaServiceGrpc.KademliaServiceBlockingStub stub = KademliaServiceGrpc.newBlockingStub(channel);

        // Create a findNode request
        Kademlia.NodeID request = Kademlia.NodeID.newBuilder()
                .setId(ByteString.copyFrom(findId))
                .build();

        // Send the findNode request and receive the response
        Kademlia.PeerList response = stub.findNode(request);

        // Process the findNode response
        if (response != null) {
            // Assuming PeerList has a list of near nodes
            List<Kademlia.PeerInfo> nearNodesList = response.getNearNodesList();

            // Process the list of near nodes received
            for (Kademlia.PeerInfo peerInfo : nearNodesList) {
                // Extract information about each near node
                ByteString peerId = peerInfo.getId();
                String peerIp = peerInfo.getIp();
                int peerPort = peerInfo.getPort();

                // Optionally, perform additional actions based on the response
                // For example, you might update your local routing table with the information received

                System.out.println("Near node found: " + peerId + " at " + peerIp + ":" + peerPort);
            }
        } else {
            // Handle the case where no response is received
            System.out.println("No response received from the target node.");
        }

        // Shutdown the channel after use
        channel.shutdown();
    }


    public static void main(String[] args) throws IOException, InterruptedException, NoSuchAlgorithmException {
        byte[] id = {0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00,
                0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00,
                0x00, 0x00, 0x00, 0x1A};

        Server4Test myNode = new Server4Test("127.0.0.1", 9090, id);
        myNode.KademliaNode.printStorage();
        //myNode.KademliaNode.getNodesInfo().setuID(id);

        RoutingAddress routing = myNode.KademliaNode.getNodesInfo();


        byte[] id1 = {0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00,
                0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00,
                0x00, 0x00, 0x00,  0x02};
        RoutingAddress node1 = new RoutingAddress("127.0.0.1",7000, id1);

        byte[] id2 = {0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00,
                0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00,
                0x00, 0x00, 0x00, 0x03};
        RoutingAddress node2 = new RoutingAddress("127.0.0.1",7001, id2);

        byte[] id3 = {0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00,
                0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00,
                0x00, 0x00, 0x00, 0x07};
        RoutingAddress node3 = new RoutingAddress("127.0.0.1",7002, id3);

        byte[] id4 = {0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00,
                0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00,
                0x00, 0x00, 0x00, 0x0A};
        RoutingAddress node4 = new RoutingAddress("127.0.0.1",7003, id4);



        myNode.KademliaNode.getRoutingTable().addInfoToBucket(routing, node1);
        myNode.KademliaNode.getRoutingTable().addInfoToBucket(routing, node2);
        myNode.KademliaNode.getRoutingTable().addInfoToBucket(routing, node3);
        myNode.KademliaNode.getRoutingTable().addInfoToBucket(routing, node4);

        myNode.KademliaNode.getRoutingTable().printRoutingTable();

        Server server = ServerBuilder.forPort(9090).addService(myNode).build();
        server.start();
        System.out.println("\n\nServer started at " + myNode.KademliaNode.getNodesInfo().getAddress()+":"+server.getPort() + "\n THIS Node ID: " + byteArrayToBitString(myNode.KademliaNode.getNodesInfo().getID()) + "\n");


        RoutingAddress a = new RoutingAddress("127.0.0.1", 20000, id1);

        server.awaitTermination();
    }
}