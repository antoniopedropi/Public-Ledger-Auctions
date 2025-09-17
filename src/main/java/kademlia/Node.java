package kademlia;

import generated.KademliaServiceGrpc;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import java.math.BigInteger;

public class Node extends KademliaServiceGrpc.KademliaServiceImplBase{
    private RoutingAddress nodesInfo;
    private RoutingTable routingTable;
    private Map<byte[], String> storage;

    public Node(String address, int port) throws NoSuchAlgorithmException, UnknownHostException {
        byte[] uID = randID(address, port);
        this.nodesInfo = new RoutingAddress(address, port, uID);
        this.routingTable = new RoutingTable();
        this.routingTable.addInfoToBucket(nodesInfo, nodesInfo);
        this.storage = new HashMap<>();
    }

    public Node(String address, int port, byte[] uID) throws UnknownHostException {
        //byte[] uID = randID(address, port);
        this.nodesInfo = new RoutingAddress(address, port, uID);
        this.routingTable = new RoutingTable();
        this.routingTable.addInfoToBucket(nodesInfo, nodesInfo);
        this.storage = new HashMap<>();
    }

    public RoutingAddress getNodesInfo() {
        return nodesInfo;
    }

    public static int longestcommonprefix(byte[] id1, byte[] id2){
        int prefixLength = 0;
        String a1 = byteArrayToBitString(id1);
        String a2 = byteArrayToBitString(id2);
        //String a2 = byteArrayToBitString(b.nodesInfo.getID());

        for(int i=0; i<a1.length(); i++){
           if(a1.charAt(i) == a2.charAt(i)){
               prefixLength++;
           }else break;
        }

        return prefixLength;
    }

    public byte[] randID(String address, int port) throws NoSuchAlgorithmException {
        String a = String.valueOf(port);
        Random random = new Random(System.currentTimeMillis());
        String rand = String.valueOf(random.nextInt(Integer.MAX_VALUE));

        rand = rand + address + a;
        return calculateSHA1(rand);
    }

    public static byte[] calculateSHA1(String input) throws NoSuchAlgorithmException {
        // Get an instance of MessageDigest for SHA-1 hashing
        MessageDigest md = MessageDigest.getInstance("SHA-1");

        // Update the digest with the input string
        md.update(input.getBytes());

        // Complete the hash computation
        byte[] digest = md.digest();

        return digest;
    }



    public void Storage(byte[] str, String sha){
        this.storage.put(str, sha);
    }

    public Map<byte[], String> getStorage(){
        return this.storage;
    }

    public static BigInteger xordist(byte[] id1, byte[] id2){
    String a = byteArrayToBitString(id1);
    String b = byteArrayToBitString(id2);

    String c = "";
    for(int i = 0; i < 160; i++){
        char ch = a.charAt(i);
        char ch2 = b.charAt(i);
        c = c + xor(ch, ch2);
    }
        return new BigInteger(c, 2);
    }

    public static String xor(char a, char b){
        if(a == b) return "0";
        return "1";
    }

    public static String byteArrayToBitString(byte[] byteArray) {
        StringBuilder bitString = new StringBuilder();
        for (byte b : byteArray) {
            // Convert each byte to an unsigned integer to ensure leading zeros are preserved
            int unsignedByte = b & 0xFF;
            // Convert the byte to a binary string
            String binaryString = Integer.toBinaryString(unsignedByte);
            // Append leading zeros if necessary to ensure each byte is represented by 8 bits
            String paddedBinaryString = String.format("%8s", binaryString).replace(' ', '0');
            // Append the binary string to the result
            bitString.append(paddedBinaryString);
        }
        return bitString.toString();
    }

    public RoutingTable getRoutingTable() {
        return routingTable;
    }

    public RoutingAddress getInfoById(byte[] id) {
        String a = byteArrayToBitString(id);
        for (KBucket k : routingTable.getList()){
            for (RoutingAddress addr : k.getKbucket()){
                if(byteArrayToBitString(addr.getID()).equals(a)){
                    return addr;
                }
            }
        }
        return null;
    }

    public void doStore(byte[] key, String value){
        this.storage.put(key, value);
    }


    public void printStorage(){
        System.out.println("\nTHIS KADEMLIA NODE STORAGE:\n{");
        for (Map.Entry<byte[], String> entry : storage.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
        System.out.println("}");
    }

    public static void main(String[] args) throws UnknownHostException, NoSuchAlgorithmException {
        //byte[] id1 = {0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00, 0x00};
        //byte[] id2 = {0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x01, 0x02};
        Node i = new Node("localhost", 6700);

        //byte[] id3 = {(byte) 0xff, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF};
        Node j = new Node("localhost", 6701);
/*
        byte[] id3 = {0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x03};
        Node k = new Node(InetAddress.getByName("192.168.1.102"), 6700, id3);
*/

        System.out.println("i.nodesInfo.getAddress(): " + i.nodesInfo.getAddress());
        System.out.println("i.nodesInfo.getPort(): " + i.nodesInfo.getPort());

        System.out.println(byteArrayToBitString(i.nodesInfo.getID()));
        System.out.println("----");

        System.out.println(byteArrayToBitString(j.nodesInfo.getID()));
        System.out.println("----");

        System.out.println(longestcommonprefix(i.nodesInfo.getID(),j.nodesInfo.getID()));
        /*System.out.println(byteArrayToBitString(id3));
        System.out.println("----");


        //System.out.println(xordist(i.nodesInfo.getID(), j.nodesInfo.getID()));
        BigInteger a = xordist(id1,id3);
        System.out.println("[" + a + "]");
        BigInteger b = a;
        System.out.println(a.compareTo(b));
    */
        //System.out.println("----");

  //      System.out.println(xordist(i,k));
    //    System.out.println("----");
      //  System.out.println(xordist(j,k));
    }

}