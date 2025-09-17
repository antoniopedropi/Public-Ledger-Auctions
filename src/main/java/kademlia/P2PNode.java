package kademlia;

import com.google.protobuf.ByteString;
import generated.Kademlia;
import generated.KademliaServiceGrpc;
import io.grpc.*;
import io.grpc.Server;
import io.grpc.stub.StreamObserver;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static kademlia.Node.byteArrayToBitString;
import static kademlia.Node.longestcommonprefix;

public class P2PNode extends KademliaServiceGrpc.KademliaServiceImplBase {
    private static Node KademliaNode = null;
    private final ExecutorService executorService = Executors.newCachedThreadPool();


    public P2PNode(String address, int port, byte[] uID) throws NoSuchAlgorithmException, IOException {
        this.KademliaNode = new Node(address, port, uID);
    }

    public static Node getKademliaNode() {
        return KademliaNode;
    }

    @Override
    public void ping(Kademlia.PeerInfo request, StreamObserver<Kademlia.PeerInfo> responseObserver){
        executorService.submit(() -> {
            byte[] id = request.getId().toByteArray();
            String ip = request.getIp().substring(1);
            int port = request.getPort();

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
    public void findNode(Kademlia.NodeID request, StreamObserver<Kademlia.PeerList> responseObserver){
        executorService.submit(() -> {
           byte[] findId = request.getId().toByteArray();

            RoutingTable routingTable = this.KademliaNode.getRoutingTable();
           //byte[] currNodeID = this.KademliaNode.getNodesInfo().getID();

            List<RoutingAddress> nearnodes = routingTable.getNearestNodes(findId);
            // For demonstration purposes, let's create a sample list of near nodes
            List<Kademlia.PeerInfo> nearNodesList = new ArrayList<>();

            // Populate nearNodesList with some sample data (you would implement your logic here)
            // For example:
            for(RoutingAddress n : nearnodes){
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
            byte[] key = request.getKey().toByteArray();
            String value = request.getValue();

            KademliaNode.doStore(key, value);

            Kademlia.StoreResponse.Builder response = Kademlia.StoreResponse.newBuilder();
            response.setSuccess(true);

            responseObserver.onNext(response.build());
            responseObserver.onCompleted();

        });
    }

    @Override
    public void findValue(Kademlia.findValueRequest request, StreamObserver<Kademlia.findValueResponse> responseObserver)   {
        executorService.submit(() -> {
            byte[] key = request.getKey().toByteArray();

            byte[] id = request.getId().toByteArray();
            String ip = request.getIp().substring(1);
            int port = request.getPort();

            boolean contains = KademliaNode.getStorage().containsKey(key);
            Kademlia.findValueResponse.Builder response = Kademlia.findValueResponse.newBuilder();
            if(contains){
                response.setValue(KademliaNode.getStorage().get(key)).build();
            }else{

                RoutingTable routingTable = this.KademliaNode.getRoutingTable();
                List<RoutingAddress> nearnodes = routingTable.getNearestNodes(key);
                List<Kademlia.PeerInfo> nearNodesList = new ArrayList<>();

                for(RoutingAddress n : nearnodes){
                    nearNodesList.add(Kademlia.PeerInfo.newBuilder().setId(ByteString.copyFrom(n.getID())).setIp(String.valueOf(n.getAddress())).setPort(n.getPort()).build());
                }
                response.addAllNearNodes(nearNodesList).build();

            }
            responseObserver.onNext(response.build());
            responseObserver.onCompleted();
        });
    }

    public static void sendPingRequest(byte[] targetId, String targetIp, int targetPort) throws UnknownHostException {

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
        try {
            // Send the ping request and receive the response
            Kademlia.PeerInfo response = stub.ping(request);
            // Process the ping response
            // You can implement logic here to handle the response from the target node
            if (response != null) {
                // Assuming PeerInfo has additional fields indicating status or other information
                byte[] peerId = response.getId().toByteArray();
                String peerIp = response.getIp().substring(1);
                int peerPort = response.getPort();

                // Optionally, perform additional actions based on the response
                // For example, you might update your local routing table with the information received

                System.out.println("Ping response received from peer: " + byteArrayToBitString(peerId) + "\nat " + peerIp + ":" + peerPort);
                int dist = longestcommonprefix(KademliaNode.getNodesInfo().getID(), peerId);
                //KademliaNode.getRoutingTable().getList().get(dist).refreshBucket(new RoutingAddress(peerIp, peerPort, peerId));
            } else {
                // Handle the case where no response is received
                //System.out.println("No response received from the target node.");
                System.out.println("Ping request failed");
                int dist = longestcommonprefix(KademliaNode.getNodesInfo().getID(), targetId);
                KademliaNode.getRoutingTable().getList().get(dist).removeBucket(new RoutingAddress(targetIp, targetPort, targetId));
            }
        } catch (StatusRuntimeException e) {
            System.out.println("Ping request failed");
            int dist = longestcommonprefix(KademliaNode.getNodesInfo().getID(), targetId);
            KademliaNode.getRoutingTable().getList().get(dist).removeBucket(new RoutingAddress(targetIp, targetPort, targetId));
        }
        // Shutdown the channel after use
        channel.shutdown();
    }

    public void sendFindNodeRequest(byte[] targetId, String targetIp, int targetPort, byte[] findId) throws UnknownHostException {
        RoutingAddress a = KademliaNode.getInfoById(targetId);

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

        try {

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

                    System.out.println("Near node found: " + byteArrayToBitString(peerId.toByteArray()) + "\nat  " + peerIp +"  :" + peerPort);
                    peerIp = peerIp.substring(1);
                    //System.out.println("[" + peerIp + "]");
                    RoutingAddress nearNode = new RoutingAddress(peerIp, peerPort, peerId.toByteArray());
                    KademliaNode.getRoutingTable().addInfoToBucket(KademliaNode.getNodesInfo(), nearNode);
                }
            } else {
                // Handle the case where no response is received
                System.out.println("No response received from the target node.");
            }
            // Shutdown the channel after use
        }catch (StatusRuntimeException e) {
            // Handle the exception when the ping request fails
            System.out.println("FindNode request failed: ");
            // You can take appropriate action here, such as retrying the ping request
        }
        channel.shutdown();
    }

    public void sendStoreRequest(String targetIp, int targetPort, byte[] key, String value) throws UnknownHostException {

        targetIp = targetIp.substring(1);
        // Create a gRPC channel to connect to the target node
        ManagedChannel channel = ManagedChannelBuilder.forAddress(targetIp, targetPort)
                .usePlaintext()
                .build();

        // Create a stub for the Kademlia service
        KademliaServiceGrpc.KademliaServiceBlockingStub stub = KademliaServiceGrpc.newBlockingStub(channel);

        Kademlia.StoreRequest request = Kademlia.StoreRequest.newBuilder()
                .setKey(ByteString.copyFrom(key))
                .setValue(value)
                .build();

        try {
            Kademlia.StoreResponse response = stub.store(request);

            if (response != null) {
                boolean succ = response.getSuccess();
                System.out.println("Success on Storing " + key + ": " + value);
            }
        }catch (StatusRuntimeException e) {
            // Handle the exception when the ping request fails
            System.out.println("Store request failed: " + e.getStatus());
            // You can take appropriate action here, such as retrying the ping request
        }
        channel.shutdown();
    }

    public static void main(String[] args) throws IOException, InterruptedException, NoSuchAlgorithmException {
//        if (args.length != 3) {
//            System.out.println("Usage: java P2PNode <NodeID> <ServerPort> <RequestPort>");
//            System.exit(1);
//        }

        int port = 9091;
        byte[] id1 = {0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x06};
        P2PNode myNode = new P2PNode("127.0.0.1", port, id1);
        //myNode.KademliaNode.getNodesInfo().setuID(id1);
        Server sv = ServerBuilder.forPort(port).addService(myNode).build();
        sv.start();
        System.out.println("Server started at " + KademliaNode.getNodesInfo().getAddress()+":"+ sv.getPort() + "\n THIS Node ID: " + byteArrayToBitString(KademliaNode.getNodesInfo().getID()));



        RoutingAddress routing = myNode.KademliaNode.getNodesInfo();
        byte[] bootid = {0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00,
                0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00,
                0x00, 0x00, 0x00, 0x1A};

        RoutingAddress bootinfo = new RoutingAddress("127.0.0.1",7003, bootid);
        myNode.KademliaNode.getRoutingTable().addInfoToBucket(routing, bootinfo);

        byte[] id3 = {0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00, 0x03};
        byte[] id2 = {0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00, 0x02};

        //Thread.sleep(5000); // Adjust the delay time as needed
        //P2PNode p2pNode = new P2PNode();
        byte[] targetId = bootid;
        String targetIp = "127.0.0.1"; // Example IP of another node
        int targetPort = 9090; // Example port of another node


//        // Send ping request to another node in a separate thread
//        new Thread(() -> {
//            System.out.println("Sending Ping Request to: " + targetId + " " + targetIp + ":" + targetPort);
//            try {
//                myNode.sendPingRequest(targetId, targetIp, targetPort);
//            } catch (UnknownHostException e) {
//                throw new RuntimeException(e);
//            }
//        }).start();



        // Example usage of sendFindNodeRequest
        // Assuming you have the targetId, targetIp, targetPort, and findId

//        System.out.println("BEFORE FIND");
//        myNode.KademliaNode.getRoutingTable().printRoutingTable();
//
//
//        new Thread(() -> {
//            System.out.println("Sending FindNode Request to: " + targetIp + ":" + targetPort);
//            try {
//                myNode.sendFindNodeRequest(targetId, targetIp, targetPort, id1);
//            } catch (UnknownHostException e) {
//                throw new RuntimeException(e);
//            }
//
//            System.out.println("AFTER FIND");
//            myNode.KademliaNode.getRoutingTable().printRoutingTable();
//
////            for(KBucket k : myNode.KademliaNode.getRoutingTable().getList()){
////                System.out.println("KBUCKET SIZE: " + k.getKsize());
////            }
//        }).start();


//        new Thread(() -> {
//            System.out.println("Sending Store Request to: " + targetIp + ":" + targetPort);
//            try {
//                myNode.sendStoreRequest("/127.0.0.1", 9091, "KEY".getBytes(), "VALUE");
//            } catch (UnknownHostException e) {
//                throw new RuntimeException(e);
//            }
//        }).start();
        sv.awaitTermination();
    }
}
