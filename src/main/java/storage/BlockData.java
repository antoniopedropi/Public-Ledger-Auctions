package storage;

import java.io.*;
import java.util.*;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class BlockData implements Serializable{
    private List<Transaction> transactions;

    public BlockData(){
        transactions = new ArrayList<>();
    }

    public BlockData(Transaction t){
        transactions = new ArrayList<>();
        transactions.add(t);
    }

    public BlockData(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    public void addTransaction(Transaction a){
        transactions.add(a);
    }

    private byte[] serialize(Object obj) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ObjectOutputStream os = new ObjectOutputStream(out);
        os.writeObject(obj);
        return out.toByteArray();
    }

    public StringBuilder computeSha256(Transaction t){
        StringBuilder hexString = new StringBuilder();
        try {
            byte[] objectBytes = serialize(t);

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

            // Print the hash
            //System.out.println("SHA-256 hash of the transaction: " + hexString.toString());
        } catch (NoSuchAlgorithmException | IOException e) {
            e.printStackTrace();
        }
        return hexString;
    }

    public StringBuilder computeSha256ofHash(StringBuilder t){
        StringBuilder hexString = new StringBuilder();
        try {
            byte[] objectBytes = serialize(t);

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

            // Print the hash
            //System.out.println("SHA-256 hash of the transaction: " + hexString.toString());
        } catch (NoSuchAlgorithmException | IOException e) {
            e.printStackTrace();
        }
        return hexString;
    }

    public static StringBuilder computeSha256ofString(String input) {
        StringBuilder hexString = new StringBuilder();
        try {
            // Convert the input string to bytes
            byte[] inputBytes = input.getBytes("UTF-8");

            // Create a MessageDigest instance for SHA-256
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            digest.update(inputBytes);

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

    public StringBuilder getMerkleHash(){
        if(transactions.size() == 1) return computeSha256ofString(transactions.get(0).toString());
        List<StringBuilder> hashlist = new ArrayList<>();
        for (int i = 0; i < transactions.size(); i=i+2) {
            if(i+1 < transactions.size()){
                StringBuilder hash1 = computeSha256(transactions.get(i));
                StringBuilder hash2 = computeSha256(transactions.get(i+1));
                hash1.append(hash2);
                StringBuilder concat = computeSha256ofHash(hash1);
                hashlist.add(concat);
            }else{
                StringBuilder hash1 = computeSha256(transactions.get(i));
                hashlist.add(hash1);
            }
        }
        while(hashlist.size() != 1){
            StringBuilder hash1 = hashlist.get(0);
            StringBuilder hash2 = hashlist.get(1);
            hashlist.remove(0);
            hashlist.remove(0);
            hash1.append(hash2);
            StringBuilder concat = computeSha256ofHash(hash1);
            hashlist.add(concat);
        }
        return hashlist.get(0);
    }

    public void PrintData(){
        System.out.println("[BLOCKDATA]");
        for (Transaction t : transactions) {
            System.out.println("Auction Duration: " + t.getAuction().getAuctionDuration() + " | Initial Value: " + t.getAuction().getInitialValue() + " | Minimal Increment: " + t.getAuction().getMinimalIncr());
        }
        System.out.println("---------------------------------------\n");
    }

    @Override
    public String toString() {
        return "\"BlockData\":{" +
                "\"Auctionduration\":\"" + transactions.get(0).getAuction().getAuctionDuration() + "\"" +
                ", \"AuctionInitialValue\":\"" + transactions.get(0).getAuction().getInitialValue() + "\"" +
                ", \"AuctionMinIncr\":\"" + transactions.get(0).getAuction().getMinimalIncr() + "\"" +
                "}";
    }

}
