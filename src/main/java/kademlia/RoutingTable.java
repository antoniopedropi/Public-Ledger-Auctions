package kademlia;

import java.util.*;

import static kademlia.Node.byteArrayToBitString;
import static kademlia.Node.longestcommonprefix;

public class RoutingTable {
    private List<KBucket> list;

    public RoutingTable() {
        list = new ArrayList<>(160);
        for (int i = 0; i < 160; i++) {
            list.add(new KBucket(100));
        }
    }
    public boolean addInfoToBucket(RoutingAddress MyNode, RoutingAddress NodeInfo){
        int prefix = longestcommonprefix(MyNode.getID(), NodeInfo.getID())-1;
        //System.out.println("prefix: " + prefix);
        return list.get(prefix).addToBucket(NodeInfo);
    }

    public void setList(List<KBucket> list) {
        this.list = list;
    }

    public List<RoutingAddress> getNearestNodes(byte[] idOrkey){

        HashMap<RoutingAddress, Integer> map = new HashMap<>();

        for(KBucket k : this.list){
            for(RoutingAddress address : k.getKbucket()){
                //address.getRoutingAddress();
                int distance = longestcommonprefix(idOrkey, address.getID());
                //System.out.print("Distance for node: " + byteArrayToBitString(address.getID()));
                //System.out.println(" Distance: " + distance + "\n\n");
                map.put(address, distance);
            }
        }

//        System.out.println("Map");
//        for (Map.Entry<RoutingAddress, Integer> entry : map.entrySet()) {
//            System.out.println(entry.getKey() + ": " + entry.getValue());
//        }

        HashMap<RoutingAddress, Integer> sortedMap = sortByValue(map);

//        System.out.println("Sorted Map");
//        for (Map.Entry<RoutingAddress, Integer> entry : sortedMap.entrySet()) {
//            System.out.println(entry.getKey() + ": " + entry.getValue());
//        }

        List<RoutingAddress> near = new ArrayList<>();

        for (Map.Entry<RoutingAddress, Integer> entry : sortedMap.entrySet()) {
//            RoutingAddress address = entry.getKey();
//            int distance = entry.getValue();
            near.add(entry.getKey());
            if(near.size() >= 3) break;
        }

        return near;
    }

    public void printRoutingTable(){
       int i = 0;
        System.out.println("\n{ROUTING TABLE:");
        for(KBucket bucket : list){
            bucket.printBucket(i);
            i++;
        }
        System.out.println("}");
    }

    public static HashMap<RoutingAddress, Integer> sortByValue(HashMap<RoutingAddress, Integer> hashMap) {
        // Convert HashMap into List of Map.Entry objects
        List<Map.Entry<RoutingAddress, Integer>> list = new LinkedList<>(hashMap.entrySet());

        // Sort the list based on values in descending order
        Collections.sort(list, new Comparator<Map.Entry<RoutingAddress, Integer>>() {
            public int compare(Map.Entry<RoutingAddress, Integer> o1, Map.Entry<RoutingAddress, Integer> o2) {
                return o2.getValue().compareTo(o1.getValue()); // Compare values in descending order
            }
        });

        // Convert the sorted list back to a LinkedHashMap to preserve the order
        HashMap<RoutingAddress, Integer> sortedMap = new LinkedHashMap<>();
        for (Map.Entry<RoutingAddress, Integer> entry : list) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }
        return sortedMap;
    }

    public List<KBucket> getList() {
        return list;
    }
}
