package storage;


import auctionapp.Auction;

import java.io.*;
import java.util.*;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

//import org.bouncycastle.jcajce.provider.digest.SHA256;
public class TestBlockchainStorage {

    private static byte[] serialize(Object obj) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ObjectOutputStream os = new ObjectOutputStream(out);
        os.writeObject(obj);
        return out.toByteArray();
    }
    public static void main(String args[]){

       Blockchain crypto = new Blockchain();
        crypto.PrintBlockChain();

          Transaction b = new Transaction(new Auction(10000, 5));
          Transaction d = new Transaction(new Auction(50, 5));
//
        Block block1 = new Block(new BlockData(b), 1);
        Block block2 = new Block(new BlockData(d), 3);
//        C.addTransaction(b);
//        Block nd = new Block(C, 1); // Generate block with Data from C transaction list and give a certain difficulty
//
          crypto.addBlock(block1);
          crypto.PrintBlockChain();
//
          crypto.addBlock(block2);
          crypto.PrintBlockChain();

//
//        BlockData D = new BlockData();
//        D.addTransaction(b);
//        D.addTransaction(d);
//        Block rd = new Block(D, 3);
//
//        crypto.addBlock(rd);
//        crypto.PrintBlockChain();
        /*
        c.addTransaction(d);
        Block rd = new Block(c);

        crypto.addBlock(rd);

        crypto.PrintBlockChain();


    /*
        Transaction first = new Transaction("Initial Transaction", "Initial Transaction", "Initial Transaction");
        Transaction second = new Transaction("Antonio", "Manuca", "2k Bitcoin");
        Transaction third = new Transaction("Xico", "Manuca", "20k kuanza");
        Transaction forth = new Transaction("Santos", "Isaac", "20 tratores");


        List<Transaction> l = new ArrayList<>();
        l.add(first);
        l.add(second);
        l.add(third);
        l.add(forth);

        BlockData abc = new BlockData(l);
        abc.PrintData();
        System.out.println(abc.getMerkleHash());
*/
    }
}
