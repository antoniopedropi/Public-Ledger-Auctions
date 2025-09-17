package service;

import auctionapp.Auction;
import com.google.protobuf.ByteString;
import generated.Kademlia;
import generated.KademliaServiceGrpc;
import io.grpc.*;
import io.grpc.Server;
import io.grpc.stub.StreamObserver;
import kademlia.*;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.digests.SHA256Digest;
import storage.*;
import org.json.JSONObject;

import java.io.IOException;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static kademlia.Node.byteArrayToBitString;
import static kademlia.Node.longestcommonprefix;
import static org.bouncycastle.math.ec.rfc8032.Ed25519.verify;
import static org.bouncycastle.pqc.crypto.xmss.XMSSUtil.serialize;


import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.bouncycastle.crypto.signers.RSADigestSigner;
import org.bouncycastle.crypto.generators.RSAKeyPairGenerator;
import org.bouncycastle.crypto.params.RSAKeyGenerationParameters;

import javax.sound.midi.SysexMessage;
import java.security.SecureRandom;
import java.security.MessageDigest;
import java.security.Security;

public class ServiceBS extends KademliaServiceGrpc.KademliaServiceImplBase{
    private static Blockchain blockchain;
    private static Node KademliaNode;
    private final ExecutorService executorService = Executors.newCachedThreadPool();
    static AsymmetricCipherKeyPair keyPair;

    public ServiceBS(Node node, Blockchain blockchain) {
        this.KademliaNode = node;
        this.blockchain = blockchain;
    }


    public ServiceBS() throws IOException, NoSuchAlgorithmException {
        byte[] id = {0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x1A};
        this.blockchain = new Blockchain();
        this.KademliaNode = new Node("127.0.0.1", 6999, id);

        byte[] bs = {0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x2A};
        RoutingAddress nodebs = new RoutingAddress("127.0.0.1", 9000, bs);


        byte[] bs1 = {0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x3A};
        RoutingAddress nodebs1 = new RoutingAddress("127.0.0.1", 9090, bs1);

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

        RoutingAddress routing = KademliaNode.getNodesInfo();

        KademliaNode.getRoutingTable().addInfoToBucket(routing, node1);
        KademliaNode.getRoutingTable().addInfoToBucket(routing, node2);
        KademliaNode.getRoutingTable().addInfoToBucket(routing, node3);
        KademliaNode.getRoutingTable().addInfoToBucket(routing, node4);
        KademliaNode.getRoutingTable().addInfoToBucket(routing, nodebs);
        KademliaNode.getRoutingTable().addInfoToBucket(routing, nodebs1);

    }

    public static Blockchain getBlockchain() {
        return blockchain;
    }

    @Override
    public void ping(Kademlia.PeerInfo request, StreamObserver<Kademlia.PeerInfo> responseObserver){
        executorService.submit(() -> {
            byte[] id = request.getId().toByteArray();
            String ip = request.getIp();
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
            byte[] recievedid = request.getId().toByteArray();
            String recievedIp = request.getIp();
            int recievedport = request.getPort();
            boolean need2refresh;
            try {
                RoutingAddress newrt = new RoutingAddress(recievedIp, recievedport, recievedid);
                need2refresh = KademliaNode.getRoutingTable().addInfoToBucket(KademliaNode.getNodesInfo(), newrt);
            } catch (UnknownHostException e) {
                throw new RuntimeException(e);
            }

            byte[] key = request.getKey().toByteArray();
            String value = request.getValue();
            byte[] publickey = request.getPubkey().toByteArray();
            byte[] signature = request.getSignature().toByteArray();
//            System.out.println("PUBLIC KEY: " + byteArrayToBitString(publickey));
//            System.out.println("PUBLIC KEY: " + signature);


            Block recievedBlock = deserializeBlock(key, value);
//            System.out.println("[RECIEVED BLOCK: " + recievedBlock.getHeader().toString() + "]");
            //System.out.println("[Headaer Hash: " + recievedBlock.getHeaderHash());
            //System.out.println("[Headaer Hash: " + sha1(recievedBlock.getHeader().toString()));
            boolean valid = true;


            String stringheader = recievedBlock.getHeader().toString();
//            System.out.println("stringheader: " + stringheader +"]");


            if(!byteArrayToBitString(recievedid).equals(byteArrayToBitString(this.KademliaNode.getNodesInfo().getID()))){
                //valid = this.blockchain.validate(recievedBlock);
                valid = this.blockchain.validate(recievedBlock);
                System.out.println("valid: " + valid);
            }

            Kademlia.StoreResponse.Builder response = Kademlia.StoreResponse.newBuilder();
            boolean trusted = verify(stringheader.getBytes(), signature, publickey);
            System.out.println("THE SIGNATURE MATCHES!");
            if(valid && trusted){
                System.out.println("Both Signature and Validation of the block done with success!");
                KademliaNode.doStore(key, value);
                this.blockchain.addRecievedBlock(recievedBlock);

                response.setSuccess(true);
                response.setNeed2Refresh(need2refresh);
            }else{
                response.setSuccess(false);
                response.setNeed2Refresh(need2refresh);
            }
            responseObserver.onNext(response.build());
            responseObserver.onCompleted();

        });
    }

    public static Block deserializeBlock(byte[] headerHash, String value){

        JSONObject jsonObject = new JSONObject(value);
        JSONObject blockHeader = jsonObject.getJSONObject("BlockHeader");
        //System.out.println("JSON blockHeader: " + blockHeader);

        String version = blockHeader.getString("version");
        StringBuilder previousHash = new StringBuilder(blockHeader.getString("previousHash"));
        StringBuilder merkleRootHash = new StringBuilder(blockHeader.getString("MerkleRootHash"));
        String timestampStr = blockHeader.getString("timestamp");
        SimpleDateFormat dateFormat = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy", Locale.ENGLISH);
        Date timestamp = null;
        try {
            timestamp = dateFormat.parse(timestampStr);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        String nonceStr = blockHeader.getString("Nonce");
        long nonce = Long.parseLong(nonceStr);
        int difficulty = blockHeader.getInt("difficulty");

        BlockHeader recievedHeader = new BlockHeader(version, previousHash, merkleRootHash, timestamp, nonce, difficulty);


        JSONObject blockData = jsonObject.getJSONObject("BlockData");


        int minimalIncr = blockData.getInt("AuctionMinIncr");
        int auctionDuration = blockData.getInt("Auctionduration");
        int initialValue = blockData.getInt("AuctionInitialValue");

        Transaction recieved = new Transaction(new Auction(initialValue, minimalIncr));
        BlockData recievedData = new BlockData(recieved);
        Block recievedBlock = new Block(binaryToHex(byteArrayToBitString(headerHash)) ,recievedHeader, recievedData);

        return recievedBlock;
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


    @Override
    public void getStorage(Kademlia.PeerInfo request, StreamObserver<Kademlia.getResponse> responseObserver) {
        executorService.submit(() -> {
            byte[] id = request.getId().toByteArray();
            String ip = request.getIp();
            int port = request.getPort();


            List<Kademlia.KeyValuePair> Storage = new ArrayList<>();

            for (Map.Entry<byte[], String> entry : this.KademliaNode.getStorage().entrySet()) {
                byte[] key = entry.getKey();
                String value = entry.getValue();
                Storage.add(Kademlia.KeyValuePair.newBuilder()
                        .setKey(ByteString.copyFrom(key))
                        .setValue(value)
                        .build());
            }
            Kademlia.getResponse response = Kademlia.getResponse.newBuilder()
                    .addAllKeyValues(Storage)
                            .build();


            responseObserver.onNext(response);
            responseObserver.onCompleted();
        });
    }

    public static void sendPingRequest(byte[] targetId, String targetIp, int targetPort) throws UnknownHostException {

        targetIp = targetIp.substring(1);
        System.out.println("[" + targetIp + " " + targetPort + "]");

        // Create a gRPC channel to connect to the target node
        ManagedChannel channel = ManagedChannelBuilder.forAddress(targetIp, targetPort)
                .usePlaintext()
                .build();
        System.out.println(channel);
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
            System.out.println(response);
            // Process the ping response
            // You can implement logic here to handle the response from the target node
            if (response != null) {
                // Assuming PeerInfo has additional fields indicating status or other information
                byte[] peerId = response.getId().toByteArray();
                String peerIp = response.getIp().substring(1);
                int peerPort = response.getPort();

                RoutingAddress RequestNode = new RoutingAddress(peerIp, peerPort, peerId);

                // Optionally, perform additional actions based on the response
                // For example, you might update your local routing table with the information received

                System.out.println("Ping response received from peer: " + byteArrayToBitString(peerId) + "\nat " + peerIp + ":" + peerPort);
                //int dist = longestcommonprefix(KademliaNode.getNodesInfo().getID(), peerId)-1;
                KademliaNode.getRoutingTable().addInfoToBucket(KademliaNode.getNodesInfo(), RequestNode);
//                System.out.println("DISTANCE IN PINGREQUEST: " + dist);
                //KademliaNode.getRoutingTable().getList().get(dist).refreshBucket(new RoutingAddress(peerIp, peerPort, peerId));
            } else {
                // Handle the case where no response is received
                //System.out.println("No response received from the target node.");
                System.out.println("Ping request failed");
                int dist = longestcommonprefix(KademliaNode.getNodesInfo().getID(), targetId);
                KademliaNode.getRoutingTable().getList().get(dist).removeBucket(new RoutingAddress(targetIp, targetPort, targetId));
            }
        } catch (StatusRuntimeException e) {
            System.out.println("Ping request failed - StatusRuntimeException " + e.getStatus());
            //int dist = longestcommonprefix(KademliaNode.getNodesInfo().getID(), targetId);
            //KademliaNode.getRoutingTable().getList().get(dist).removeBucket(new RoutingAddress(targetIp, targetPort, targetId));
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

    public static boolean sendStoreRequest(byte[] myId, String targetIp, int targetPort, byte[] key, String value, byte[] sig, byte[] pubkey) throws UnknownHostException {

        targetIp = targetIp.substring(1);
        System.out.println("targetIp: " + targetIp + " TargetPort: " + targetPort);
        // Create a gRPC channel to connect to the target node


        ManagedChannel channel = ManagedChannelBuilder.forAddress(targetIp, targetPort)
                .usePlaintext()
                .build();

        int myport = KademliaNode.getNodesInfo().getPort();
        InetAddress myIp = KademliaNode.getNodesInfo().getAddress();
        String myIpStr = myIp.toString();
        myIpStr = myIpStr.substring(1);
        //System.out.println("[myIpStr])" + myIpStr);
        // Create a stub for the Kademlia service
        KademliaServiceGrpc.KademliaServiceBlockingStub stub = KademliaServiceGrpc.newBlockingStub(channel);

        Kademlia.StoreRequest request = Kademlia.StoreRequest.newBuilder()
                .setId(ByteString.copyFrom(myId))
                .setIp(myIpStr)
                .setPort(myport)
                .setKey(ByteString.copyFrom(key))
                .setValue(value)
                .setPubkey(ByteString.copyFrom(pubkey))
                .setSignature(ByteString.copyFrom(sig))
                .build();

        try {
            Kademlia.StoreResponse response = stub.store(request);
            boolean need2refresh = response.getNeed2Refresh();
            //boolean succ = response.getSuccess();
            System.out.println("[Success on Storing " + key + ": " + value + "\nOn node: "+ targetIp + " " + targetPort + "]");
            channel.shutdown();
            return true;
        }catch (StatusRuntimeException e) {
            System.out.println("[Store request failed on node: " + targetIp + " " + targetPort + "] - Node is Down\n" /*+ e.getStatus()*/);
            // You can take appropriate action here, such as retrying the ping request
            channel.shutdown();
            return false;
        }
    }

    public static byte[] hexStringToByteArray(String hexString) {
        int len = hexString.length();
        byte[] byteArray = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            byteArray[i / 2] = (byte) ((Character.digit(hexString.charAt(i), 16) << 4)
                    + Character.digit(hexString.charAt(i + 1), 16));
        }
        return byteArray;
    }

    public static StringBuilder binaryToHex(String binaryString) {
        StringBuilder hexStringBuilder = new StringBuilder();
        for (int i = 0; i < binaryString.length(); i += 4) {
            String group = binaryString.substring(i, i + 4);
            int decimal = Integer.parseInt(group, 2);
            hexStringBuilder.append(Integer.toHexString(decimal));
        }
        return hexStringBuilder;
    }


//    public StringBuilder computeSha1(BlockHeader a) {
//        StringBuilder hexString = new StringBuilder();
//        try {
//            // Serialize the BlockHeader object to bytes
//            byte[] objectBytes = serialize(a);
//
//            // Create a MessageDigest instance for SHA-1
//            MessageDigest digest = MessageDigest.getInstance("SHA-1");
//            digest.update(objectBytes);
//
//            // Compute the hash
//            byte[] hash = digest.digest();
//
//            // Convert the byte array to a hexadecimal string
//            for (byte i : hash) {
//                String hex = Integer.toHexString(0xff & i);
//                if (hex.length() == 1) {
//                    hexString.append('0');
//                }
//                hexString.append(hex);
//            }
//
//        } catch (NoSuchAlgorithmException | IOException e) {
//            e.printStackTrace();
//        }
//        return hexString;
//    }

    public static StringBuilder sha1(String input) {
        StringBuilder hexString = new StringBuilder();
        try {
            // Create MessageDigest instance for SHA-1
            MessageDigest digest = MessageDigest.getInstance("SHA-1");

            // Apply SHA-1 hashing to the input string
            byte[] hashBytes = digest.digest(input.getBytes());

            // Convert byte array to hexadecimal format
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xFF & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }

        } catch (NoSuchAlgorithmException e) {
            // Handle NoSuchAlgorithmException
            e.printStackTrace();
        }
        return hexString;
    }

    public static boolean verify(byte[] data, byte[] signature, byte[] publicKey) {
        RSAKeyParameters rsaPublicKey = new RSAKeyParameters(false, new BigInteger(1, publicKey), BigInteger.valueOf(65537));
        RSADigestSigner signer = new RSADigestSigner(new SHA256Digest());
        signer.init(false, rsaPublicKey);
        signer.update(data, 0, data.length);
        return signer.verifySignature(signature);
    }


    public static AsymmetricCipherKeyPair generateKeyPair() throws Exception {
        RSAKeyPairGenerator generator = new RSAKeyPairGenerator();
        SecureRandom secureRandom = new SecureRandom();
        RSAKeyGenerationParameters keyGenerationParameters = new RSAKeyGenerationParameters(
                /* PublicExponent */ BigInteger.valueOf(65537),
                /* SecureRandom */ secureRandom,
                /* Strength */ 2048,
                /* Certainty */ 80
        );
        generator.init(keyGenerationParameters);
        return generator.generateKeyPair();
    }

    public static byte[] sign(byte[] data, AsymmetricKeyParameter privateKey) throws CryptoException {
        RSADigestSigner signer = new RSADigestSigner(new SHA256Digest());
        signer.init(true, privateKey);
        signer.update(data, 0, data.length);
        return signer.generateSignature();
    }

    public static void createAuction() throws Exception {
        Random rand = new Random();
//        Thread.sleep(1);
        int randomInt1 = rand.nextInt(1000);
        int randomInt2 = rand.nextInt(100);

        Auction a = new Auction(randomInt1, randomInt2);
        Transaction b = new Transaction(a);
        Block block1 = new Block(new BlockData(b), 3);
        blockchain.addBlock(block1);
        // Propagate through кадемлиа

        Block minedblock = blockchain.getLastBlock();
        StringBuilder shaofblock = minedblock.getHeaderHash();

        //System.out.println("shaofblock: " + shaofblock);
        byte[] key = hexStringToByteArray(shaofblock.toString());
        String value = minedblock.toString();

        String minedHeader = minedblock.getHeader().toString();
        byte[] signature = sign(minedHeader.getBytes(), keyPair.getPrivate());
        byte[] publicKey = ((RSAKeyParameters) keyPair.getPublic()).getModulus().toByteArray();

//        System.out.println("SecretKey: " + keyPair.getPrivate());
//        System.out.println("PublicKey: " + keyPair.getPublic());
//
//        System.out.println("minedHeader: " + minedHeader);
//        System.out.println("signature: " + signature);
//        System.out.println("signatureToString: " + byteArrayToBitString(signature));


        //For testing:
//        byte[] publicKey1 = ((RSAKeyParameters) keyPair.getPublic()).getModulus().toByteArray();
//        System.out.println("PUBLIC KEY: " + publicKey);
//        System.out.println("PUBLIC KEY1: " + publicKey);
//        boolean isValid = verify(minedHeader.getBytes(), signature, publicKey);
//        System.out.println("PUBLIC KEY: " + byteArrayToBitString(publicKey));
//        System.out.println("ISVALID: " + isValid);


//        keyPair = generateKeyPair();
//
//        byte[] publicKey1 = ((RSAKeyParameters) keyPair.getPublic()).getModulus().toByteArray();
//        boolean isValid1 = verify(minedHeader.getBytes(), signature, publicKey1);
//        System.out.println("ISVALID1: " + isValid1);


        System.out.println("key: " + byteArrayToBitString(key));
        System.out.println("value: " + value);

        KademliaNode.getRoutingTable().printRoutingTable();

//        boolean need2refresh;
//            for(KBucket bucket : KademliaNode.getRoutingTable().getList()){
//                for(RoutingAddress address : bucket.getKbucket()){
//                    need2refresh = sendStoreRequest(KademliaNode.getNodesInfo().getID() ,address.getAddress().toString(), address.getPort(), key, value);
//                    System.out.println("NEED2REFRESH: " + need2refresh);
//                }
//            }

        // this is for safe deletion
        boolean need2refresh;
        System.out.println("\nSENDING STORE REQUEST TO ALL NODES IN THE ROUTING TABLE:\n");
        for (KBucket bucket : KademliaNode.getRoutingTable().getList()) {
            ListIterator<RoutingAddress> iterator = bucket.getKbucket().listIterator();
            while (iterator.hasNext()) {
                RoutingAddress address = iterator.next();
                need2refresh = sendStoreRequest(KademliaNode.getNodesInfo().getID() ,address.getAddress().toString(), address.getPort(), key, value, signature, publicKey);
                // If a node responds, refresh the KBucket by moving the node information to the front of the list
                // Assuming a method called 'refreshKBucket' to handle this operation
                if (need2refresh) { // You need to implement logic to check if a response was received
                    iterator.remove(); // Remove the current element
                    iterator.add(address); // Add the address at the beginning of the list
                }
            }
        }

        KademliaNode.printStorage();

    }

    public static void main(String[] args) throws Exception {
        ServiceBS myService = new ServiceBS();

        Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());

        keyPair = generateKeyPair();


        KademliaNode.getRoutingTable().printRoutingTable();
        blockchain.PrintBlockChain();
        Server sv =  ServerBuilder.forPort(KademliaNode.getNodesInfo().getPort()).addService(myService).build();
        sv.start();
        System.out.println("Server started at " + KademliaNode.getNodesInfo().getAddress()+":"+ sv.getPort() + "\n THIS Node ID: " + byteArrayToBitString(KademliaNode.getNodesInfo().getID()));

        boolean i = true;
        while(i){
            System.out.println("1 - Create Auction");
            System.out.println("2 - Join Auction");
            System.out.println("3 - Print Kademlia Storage");
            System.out.println("4 - Print BC State");
            System.out.println("5 - Print this routing table");
            System.out.println("6 - Exit");
            System.out.print("Choice: ");
            Scanner scanner = new Scanner(System.in);
            switch(scanner.nextInt()){
                case 1:
                    createAuction();
                    break;
                case 2:
                    break;
                case 3:
                    KademliaNode.printStorage();
                    break;
                case 4:
                    blockchain.PrintBlockChain();
                    break;
                case 5:
                    KademliaNode.getRoutingTable().printRoutingTable();
                    break;
                default:
                    i = false;
                    break;
            }
        }
        sv.awaitTermination();
    }
}