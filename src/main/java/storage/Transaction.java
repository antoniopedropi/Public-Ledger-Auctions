package storage;

import auctionapp.Auction;
import auctionapp.Bid;
import io.grpc.ServerBuilder;
import kademlia.P2PNode;
import kademlia.RoutingAddress;

import java.io.*;
import java.util.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import static kademlia.Node.byteArrayToBitString;


public class Transaction implements Serializable {
//    private String Seller;
//    private String Buyer;
//    private String Quantity;
    private Auction auction;
    private Bid bid;

    public Transaction(){
        auction = null;
        bid = null;
    }

    public Transaction(Auction auction) {
        this.auction = auction;
        this.bid = null;
    }

    public Transaction(Bid bid){
        this.bid = bid;
        this.auction = null;
    }

    public Auction getAuction() {
        return auction;
    }

    public Bid getBid() {
        return bid;
    }

    //    public Transaction(String Seller) {
//        this.Seller = Seller;
//    }
//
//    public Transaction(String seller, String buyer, String quantity) {
//        Seller = seller;
//        Buyer = buyer;
//        Quantity = quantity;
//    }
//
//    public String getSeller() {
//        return Seller;
//    }
//
//    public String getBuyer() {
//        return Buyer;
//    }
//
//    public String getQuantity() {
//        return Quantity;
//    }


    @Override
    public String toString() {
        if(auction == null && bid == null){
            return "Transaction{}";
        }else if(auction != null && bid == null){
            return "Transaction{" + auction.getAuctionDuration() + " " + auction.getMinimalIncr() + " " + auction.getInitialValue() + "}\n";
        }else if(auction == null && bid != null){
            return "Transaction{ MUST IMPLEMENT BID }";
        }
    return "";
    }
}