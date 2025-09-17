package kademlia;

import service.ServiceBS;

import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;


import static kademlia.Node.byteArrayToBitString;

public class KBucket implements Iterable<RoutingAddress> {
    private List<RoutingAddress> nodes;
    private int k;

    @Override
    public Iterator<RoutingAddress> iterator() {
        return nodes.iterator();
    }

    public KBucket(int k) {
        this.nodes = new ArrayList<>(k);
        this.k = k;
    }

    public int getKsize() {
        return nodes.size();
    }

    public boolean checkFull(List<RoutingAddress> list) {
        return list.size() == this.k;
    }

    public boolean addToBucket(RoutingAddress info){
        if(!checkFull(nodes)){
            //System.out.println("!nodes.contains(info): " + !nodes.contains(info) + "\n IP: " + info.getAddress() + " PORT: " + info.getPort() + "\n");
            if(!KBucketContains(info)){
                //System.out.println("Inside !nodes.contains(info)");
                this.nodes.add(0,info);
            }else{
                System.out.println("Already have this node -> Refreshing ...");
                return true;
                //refreshBucket(info);
            }
        }else{
            new Thread(() -> {
                for(RoutingAddress node: nodes){
                    byte[] targetId = node.getID();
                    String targetIp = String.valueOf(node.getAddress());
                    targetIp = targetIp.substring(1);
                    int targetPort = node.getPort();
                    System.out.println("Sending Ping Request to: " + targetId + " " + targetIp + ":" + targetPort);
                    try {
                        ServiceBS.sendPingRequest(targetId, targetIp, targetPort);
                    } catch (UnknownHostException e) {
                        throw new RuntimeException(e);
                    }
                 }
                if(!checkFull(nodes)){
                    if(!KBucketContains(info)) this.nodes.add(0,info);
                }else System.out.println("KBUCKET IS FULL AND ALL NODES ARE ACTIVE DISCARDING NEW NODE");
            }).start();
        }
        return false;
    }

    public boolean KBucketContains(RoutingAddress info){
        for (RoutingAddress node: nodes) {
            if(byteArrayToBitString(node.getID()).equals(byteArrayToBitString(info.getID()))) return true;
        }
        return false;
    }

    public void refreshBucket(RoutingAddress info){

        for (RoutingAddress node: nodes) {
            if(byteArrayToBitString(node.getID())
                    .equals(byteArrayToBitString(info.getID()))
                    && node.getPort() == info.getPort()
                    && node.getAddress().equals(info.getAddress())) {
                this.nodes.remove(node);
                break;
            }
        }
        //System.out.println("node: " + byteArrayToBitString(info.getID()) + " " + info.getAddress() + " " + info.getPort());
        //this.nodes.remove(index);
        this.nodes.add(0,info);
    }

    //missing condition refresh nodes in KBUCKETS

    public void removeBucket(RoutingAddress node) {
        nodes.remove(node);
    }

    public List<RoutingAddress> getKbucket(){
        return this.nodes;
    }

    public void printBucket(int i){
        for(RoutingAddress node: this.nodes){
            node.getRoutingAddress(i);
        }
    }
}
