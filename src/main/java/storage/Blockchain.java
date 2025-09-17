package storage;

import java.io.*;
import java.util.*;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
public class Blockchain implements Serializable{
    private List<Block> blocks;
    public Blockchain() {
        blocks = new ArrayList<>();
        GenesisBlock();
    }

    private void GenesisBlock(){
        Block genesisBlock = new Block();
        blocks.add(genesisBlock);
    }

    // Add a new block to the blockchain
    public void addBlock(Block newblock) {
        //if(blocks.size() < 1) blocks.add(block);
        //else{
            StringBuilder b = blocks.get(blocks.size()-1).getHeaderHash();
            //StringBuilder hexString = computePreviousHash(b);

            newblock.getHeader().setPreviousHash(b);
            //System.out.println("PREVIOUS HASH CALCULATED: "+ hexString);
            //System.out.println("validate(newblock) = " + validate(newblock));
            newblock.mine();
            System.out.println(newblock.toString());
            if(validate(newblock)){
                blocks.add(newblock);
            }
            else System.out.println("\n[[[[ERROR ADDING BLOCK]]]]\n\n");
        //}
    }

    public boolean addRecievedBlock(Block newblock) {
        boolean bool;
        if(bool = validate(newblock)){
            blocks.add(newblock);
        }
        return bool;
    }

    public boolean validate(Block newblock){
        // Checks if hash from previous newblock's hearder is the same has lastblock hash_header
        System.out.println("BC SIZE: "+blocks.size());
        Block last = getLastBlock();
        if(blocks.size() > 1) {

            // Confirma se o campo do Previous Hash do novo bloco é igual à HASH do cabeçado do ultimo bloco na BC
            if (!(last.getHeaderHash().toString().equals(newblock.getHeader().getPreviousHash().toString()))) {
                //System.out.println("last.getHeaderHash() = " + last.getHeaderHash());
                //System.out.println("newblock.getHeader().getPreviousHash() = " + newblock.getHeader().getPreviousHash());
                //System.out.println(last.getHeaderHash().toString().equals(newblock.getHeader().getPreviousHash().toString()));
                //System.out.println(last.getHeaderHash().toString() == newblock.getHeader().getPreviousHash().toString());
                System.out.println("FALSO1");
                return false;
            }
        }


            // Confirma se realmente o campo "Hash do cabeçalho" representa a Hash do cabeçalho do novo bloco
            if(!(newblock.getHeaderHash().toString()).equals(sha1(newblock.getHeader().toString()).toString())){
                System.out.println(newblock.getHeaderHash().toString());
                System.out.println(sha1(newblock.getHeader().toString()));
                System.out.println((newblock.getHeaderHash().toString()).equals(sha1(newblock.getHeader().toString())));
                System.out.println((newblock.getHeaderHash().toString()).equals(sha1(newblock.getHeader().toString()).toString()));
                System.out.println("FALSO2");
                return false;
            }
            // Verifica se o numero de zeros no inicio da Hash do cabeçalho é igual à dificuldade
            if(!checkPoW(newblock.getHeaderHash(), newblock.getHeader().getDifficulty())) return false;

//        System.out.println("Falta chekar Mekle");
//        System.out.println(newblock.getData().getMerkleHash().toString());
//        System.out.println(newblock.getHeader().getMerkleRootHash().toString());
//            System.out.println(newblock.getData().getMerkleHash().toString());
//            System.out.println(last.getData().getMerkleHash().toString());
            // Verifica se a MerkleRoot está correta (representa a Hash256 das transações)
            if(!(newblock.getData().getMerkleHash().toString().equals(newblock.getHeader().getMerkleRootHash().toString()))) return false;

        return true;
    }

    public boolean checkPoW(StringBuilder hash, int difficulty){
        String prefix = hash.substring(0, difficulty);
        String zeroes = "0".repeat(difficulty);
//        System.out.println(prefix);
//        System.out.println(zeroes);
//        System.out.println(prefix.equals(zeroes));
        return prefix.equals(zeroes);
    }


    // Get the last block in the blockchain
    public Block getLastBlock() {
        return blocks.get(blocks.size() - 1);
    }

    // Get the size of the blockchain
    public int getSize() {
        return blocks.size();
    }

    // Get the blockchain
    public List<Block> getBlockChain() {
        return blocks;
    }

    public void PrintBlockChain(){
        int i = 0;
        for(Block block : blocks){
            if(i == 0) {
                System.out.print("[GENESIS BLOCK] - ");
                System.out.println(block.getHeaderHash() + "\n");
            }
            else {
                System.out.println("Header's Hash: " + block.getHeaderHash());
                block.getHeader().PrintHeader();
                block.getData().PrintData();
            }
            i++;
        }
    }

    private static byte[] serialize(Object obj) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ObjectOutputStream os = new ObjectOutputStream(out);
        os.writeObject(obj);
        return out.toByteArray();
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


    public StringBuilder computePreviousHash(BlockHeader a){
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
}
