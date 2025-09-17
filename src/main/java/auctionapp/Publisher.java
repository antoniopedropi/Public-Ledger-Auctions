package auctionapp;

import org.bouncycastle.jce.provider.BouncyCastleProvider;
import storage.Transaction;

import java.security.*;

public class Publisher {
    private final String name;
    private final int port;
    private KeyPair keyPair;
    private Auction auction;

    public Publisher(String name, int port){
        this.name = name;
        this.port = port;
        this.keyPair = generateKeyPair();
    }

    // Method to generate public/private key pair
    private KeyPair generateKeyPair() {
        Security.addProvider(new BouncyCastleProvider());
        try {
            KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA", "BC");
            generator.initialize(2048); // You can change the key size as needed
            return generator.generateKeyPair();
        } catch (NoSuchAlgorithmException | NoSuchProviderException e) {
            e.printStackTrace();
            return null;
        }
    }

    public PublicKey getPublicKey() {
        return keyPair.getPublic();
    }

    public PrivateKey getPrivateKey() {
        return keyPair.getPrivate();
    }

    public void createAuctionTransaction(Auction auction) {
        // Create a new transaction object with auction details
        Transaction transaction = new Transaction(auction);

        // Add more fields as needed

        // Pass the transaction to the Blockchain module

    }

    public static void main(String[] args){
        Publisher publisher = new Publisher("Manuel", 6969);
        publisher.auction = new Auction(1000, 5);


    }
}
