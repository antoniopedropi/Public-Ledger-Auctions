package auctionapp;

import org.bouncycastle.jce.provider.BouncyCastleProvider;

import java.security.*;

public class Subscriber {
    private String name;
    private int port;
    private KeyPair keyPair;

    public Subscriber(String name, int port, KeyPair keyPair) {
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
}
