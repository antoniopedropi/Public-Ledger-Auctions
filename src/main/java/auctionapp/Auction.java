package auctionapp;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Auction implements Serializable {
    private final int auctionDuration = 3600*1000; // ONE HOUR IN mmsec
    private byte[] auctionKeyid;
    private String auctionName;
    private final int initialValue;
    private final int minimalIncr;
    private final long startTime;
    private final long endTime;
    //private List<Subscriber> subs;
    private List<Bid> bids;


    public Auction(int initialValue, int minimalIncr){
        this.initialValue = initialValue;
        this.minimalIncr = minimalIncr;
        this.startTime = System.currentTimeMillis();
        this.endTime = this.startTime + this.auctionDuration;
        //List<Subscriber> subs = new ArrayList<>();
        List<Bid> bids = new ArrayList<>();
    }

    public int getAuctionDuration() {
        return auctionDuration;
    }

    public int getInitialValue() {
        return initialValue;
    }

    public int getMinimalIncr() {
        return minimalIncr;
    }
}
