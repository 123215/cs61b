import java.util.Iterator;
import java.util.Set;

public class BSTMap<K extends Comparable<K>,V> implements Map61B<K,V>{

    private class Node {
        public Node left;
        public Node right;
        public V value;
        public K key;

        public Node(K k,V v,Node l,Node r){
            left=l;
            right=r;
            value=v;
            key=k;
        }

    }

    public Node initial=new Node(null,null,null,null);
    public int size;

    @Override
    public void put(K key, V value) {
        if (initial.key==null){
            initial=new Node(key,value,null,null);
            size+=1;
            return;
        }
        Node tnode=initial;
        Node node=tnode;
        while (node!=null){
            if (key.compareTo(node.key)<0){
                tnode=node;
                node=node.left;
            }else if (key.compareTo(node.key)>0){
                tnode=node;
                node=node.right;
            }else{
                node.value=value;
                return;
            }
        }
        if (tnode.key.compareTo(key)>0){
            tnode.left=new Node(key,value,null,null);
        }else if (tnode.key.compareTo(key)<0){
            tnode.right=new Node(key,value,null,null);
        }
        size+=1;
    }

    @Override
    public V get(K key) {
        Node node=initial;
        while (node.key!=null && !node.key.equals(key)){
            if (key.compareTo(node.key)<0){
                node=node.left;
            }else if (key.compareTo(node.key)>0){
                node=node.right;
            }
        }
        return node.value;
    }

    @Override
    public boolean containsKey(K key) {
        Node node=initial;
        if (initial.key==null){
            return false;
        }
        while (node!=null && !node.key.equals(key)){
            if (key.compareTo(node.key)<0){
                node=node.left;
            }else if (key.compareTo(node.key)>0){
                node=node.right;
            }
        }
        if (node==null){
            return false;
        }else{
            return true;
    }}


    @Override
    public int size() {
        return size;
    }

    @Override
    public void clear() {
        initial=new Node(null,null,null,null);
        size=0;
    }

    @Override
    public Set<K> keySet() {
        return Set.of();
    }

    public void sub(Node node1,Node node2){
        Node node=initial;
        Node tnode=node;
        while (node.key!=null && !node.key.equals(node1.key)){
            if (node1.key.compareTo(node.key)<0){
                tnode=node;
                node=node.left;
            }else if (node1.key.compareTo(node.key)>0){
                tnode=node;
                node=node.right;
            }
        }
        if (tnode.left.key.compareTo(node1.key)==0){
            tnode.left=node2;
            node2.left=node.left;
            node2.right=node.right;
        }else if (tnode.right.key.compareTo(node1.key)==0){
            tnode.right=node2;
            node2.left=node.left;
            node2.right=node.right;
        }
    }
    @Override
    public V remove(K key) {
        Node node=initial;
        Node tnode=node;
        while (node.key!=null && !node.key.equals(key)){
            if (key.compareTo(node.key)<0){
                tnode=node;
                node=node.left;
            }else if (key.compareTo(node.key)>0){
                tnode=node;
                node=node.right;
            }
        }
        Node root=node;
        node=node.right;
        while (node!=null && node.left!=null){
            node=node.left;
        }
        if (node==null){
            if (key.compareTo(tnode.left.key)==0){
                tnode.left=null;
            }else if (key.compareTo(tnode.left.key)==0){
                tnode.right=null;
            }
        }else{
            sub(root,node);
        }
        return root.value;
    }

    @Override
    public Iterator<K> iterator() {
        return null;
    }
}
