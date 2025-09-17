package kademlia;

import java.net.InetAddress;
import java.net.UnknownHostException;

import static kademlia.Node.byteArrayToBitString;

public class RoutingAddress {
        private InetAddress address;
    private int port;
    private byte[] uID;

    public RoutingAddress(String address, int port, byte[] uID) throws UnknownHostException {
        if(uID.length == 20){
            this.uID = uID;
            this.address = InetAddress.getByName(address);
            this.port = port;
        }else{
            throw new IllegalArgumentException("uID must have a length of 20 bytes");
        }
    }

    public InetAddress getAddress(){
        return this.address;
    }
    public int getPort(){
        return this.port;
    }
    public byte[] getID(){
        return this.uID;
    }

    public void setuID(byte[] uID) {
        if(uID.length == 20) {
            this.uID = uID;
        }else{
            throw new IllegalArgumentException("uID must have a length of 20 bytes");
        }
    }

    public void setAddress(InetAddress address) {
        this.address = address;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public void getRoutingAddress(int i){
        System.out.println("NodeID: "+ byteArrayToBitString(this.uID) +"\n" + "NodeIP: " + this.address + " NodePort: " + this.port + " " + i);
    }

    public void printRoutingAddress(){
        System.out.println("NodeID: "+ byteArrayToBitString(this.uID) +"\n" + "NodeIP: " + this.address + " NodePort: " + this.port);
    }
}