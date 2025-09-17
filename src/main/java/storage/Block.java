package storage;

import java.io.*;
import java.util.*;
import java.io.Serializable;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
public class Block {
    private StringBuilder headerHash;
    private BlockHeader header;
    private BlockData data;

    private static byte[] serialize(Object obj) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ObjectOutputStream os = new ObjectOutputStream(out);
        os.writeObject(obj);
        return out.toByteArray();
    }

    public Block() {
        Transaction gen = new Transaction();
        this.data = new BlockData(gen);
        this.header = null;
        this.headerHash = sha1("");
    }

    public Block(StringBuilder headerHash, BlockHeader header, BlockData data) {
        this.headerHash = headerHash;
        this.header = header;
        this.data = data;
    }

    public Block(BlockData data, int difficulty) {
        this.data = data;
        this.header = createHeader(data, difficulty);
        this.headerHash = new StringBuilder();
    }



    public StringBuilder getHeaderHash() {
        return headerHash;
    }

    public BlockHeader getHeader() {
        return header;
    }

    public BlockData getData() {
        return data;
    }

    public void setData(BlockData data) {
        this.data = data;
    }

    private BlockHeader createHeader(BlockData data, int difficulty){
        BlockHeader abc = new BlockHeader("123", data.getMerkleHash(), new Date(), difficulty);
//        abc.setVersion("123");
//        abc.setMerkleRootHash(data.getMerkleHash());
//        //abc.setTimestamp(new Date());
//        abc.setNonce(0L);
//        abc.setDifficulty(difficulty);
        return abc;
    }

    public void mine(){
        int dif = this.header.getDifficulty();
        System.out.println("Dif for minning: " + dif);
        String prefix = "";
        for(int i=0;i<dif;i++) prefix+="0";
        String hashStr = headerHash.toString();

        while(!hashStr.startsWith(prefix)){
            long newnonce = this.header.getNonce() + 1;
            this.header.setNonce(newnonce);
            this.headerHash = sha1(this.header.toString());
            hashStr = headerHash.toString();
        }
    }

    public StringBuilder computeSha256(BlockHeader a){
        StringBuilder hexString = new StringBuilder();
        try {
            byte[] objectBytes = serialize(a);

            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            digest.update(objectBytes);
            // Compute the hash
            byte[] hash = digest.digest();
            // Convert the byte array to a hexadecimal string

            for (byte i : hash) {
                String hex = Integer.toHexString(0xff & i);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }

        } catch (NoSuchAlgorithmException | IOException e) {
            e.printStackTrace();
        }
        return hexString;
    }


    public StringBuilder computeSha1(BlockHeader a) {
        StringBuilder hexString = new StringBuilder();
        try {
            // Serialize the BlockHeader object to bytes
            byte[] objectBytes = serialize(a);

            // Create a MessageDigest instance for SHA-1
            MessageDigest digest = MessageDigest.getInstance("SHA-1");
            digest.update(objectBytes);

            // Compute the hash
            byte[] hash = digest.digest();

            // Convert the byte array to a hexadecimal string
            for (byte i : hash) {
                String hex = Integer.toHexString(0xff & i);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }

        } catch (NoSuchAlgorithmException | IOException e) {
            e.printStackTrace();
        }
        return hexString;
    }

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

    @Override
    public String toString() {
        return "{" +  header.toString() + "," +data.toString()  + "}";
    }
}
