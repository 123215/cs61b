package main;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class Graph<K,V> {

    public TreeMap<K,Node> graph=new TreeMap<>();
    Set<V> s=new HashSet<>();

    private class Node{
        K key;
        Set<V> value=new HashSet<>();
        TreeMap<K,Node> nodes;

        public Node(K k,V v){
            key=k;
            value.add(v);
            nodes=new TreeMap<>();
        }

        public void add(Node node){
            nodes.put(node.key,node);
        }
    }

    public void createNode(K k,V v){
        Node node=new Node(k,v);
        graph.put(k,node);
    }

    public void addvalue(K k1,V v){
        getNode(graph,k1).value.add(v);
    }

    public void addEdge(K k1,K k2){
        getNode(graph,k1).add(getNode(graph,k2));
    }

    public Node getNode(TreeMap<K,Node> root,K k) {
        for (K i : root.keySet()) {
            TreeMap<K, Node> n = root.get(i).nodes;
            if (i.equals(k)) {
                return root.get(i);
            }
            getNode(n, k);
        }
        return null;
    }

    public Set<V> getSet(TreeMap<K,Node> root,V v,int mark){
        if (root==graph){
            s=new TreeSet<>();
        }
        for (K i:root.keySet()){
            TreeMap<K,Node> n=root.get(i).nodes;
            if (root.get(i).value.contains(v) || mark==1){
                for (V j:root.get(i).value){
                    s.add(j);
                }
                getSet(n,v,1);
            }else{
                getSet(n,v,0);
            }
        }

        return s;
    }

}
