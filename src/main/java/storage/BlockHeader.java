package storage;


import java.io.*;
import java.util.*;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
public class BlockHeader extends BlockData implements Serializable{
    private String version;
    private StringBuilder previousHash;
    private StringBuilder MerkleRootHash;
    private Date timestamp;
    private long Nonce;
    private int difficulty;

    public BlockHeader(){
        timestamp = new java.util.Date();
    }


    public BlockHeader(String version, StringBuilder merkleRootHash, Date timestamp, int difficulty) {
        this.version = version;
        MerkleRootHash = merkleRootHash;
        this.timestamp = timestamp;
        this.Nonce = 0L;
        this.difficulty = difficulty;
    }

    public BlockHeader(String version, StringBuilder previousHash, StringBuilder merkleRootHash, Date timestamp, long nonce, int difficulty) {
        this.version = version;
        this.previousHash = previousHash;
        MerkleRootHash = merkleRootHash;
        this.timestamp = timestamp;
        Nonce = nonce;
        this.difficulty = difficulty;
    }

    public String getVersion() {
        return version;
    }

    public StringBuilder getPreviousHash() {
        return previousHash;
    }

    public StringBuilder getMerkleRootHash() {
        return MerkleRootHash;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public long getNonce() {
        return Nonce;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public void setPreviousHash(StringBuilder previousHash) {
        this.previousHash = previousHash;
    }

    public void setMerkleRootHash(StringBuilder merkleRootHash) {
        MerkleRootHash = merkleRootHash;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    public void setNonce(long nonce) {
        Nonce = nonce;
    }

    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

    public void PrintHeader(){
        System.out.println("--- [BLOCKHEADER] ---");
        System.out.println("Version: " + version + " | Nonce: " + Nonce + " | Difficulty: " + difficulty + "\n" +
                "Timestamp: " + timestamp + "\n" + "PreviousHash: " + previousHash + "\n" +
                "MerkleRootHash: " + MerkleRootHash);
    }

    @Override
    public String toString() {
        return "\"BlockHeader\":{" +
                "\"version\":\"" + version + "\"" +
                ", \"previousHash\":\"" + previousHash + "\"" +
                ", \"MerkleRootHash\":\"" + MerkleRootHash + "\"" +
                ", \"timestamp\":\"" + timestamp + "\"" +
                ", \"Nonce\":\"" + Nonce + "\"" +
                ", \"difficulty\":" + difficulty +
                "}";
    }
}
