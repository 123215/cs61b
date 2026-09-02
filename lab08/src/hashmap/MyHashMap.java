package hashmap;

import de.erichseifert.vectorgraphics2d.VectorHints;

import java.util.*;

/**
 *  A hash table-backed Map implementation.
 *
 *  Assumes null keys will never be inserted, and does not resize down upon remove().
 *  @author YOUR NAME HERE
 */
public class MyHashMap<K, V> implements Map61B<K, V> {
    /**
     * Protected helper class to store key/value pairs
     * The protected qualifier allows subclass access
     */
    protected class Node {
        K key;
        V value;

        Node(K k, V v) {
            key = k;
            value = v;
        }
    }

    /* Instance Variables */
    private Collection<Node>[] buckets;
    // You should probably define some more!
    private int initial=16;
    private double factor=0.75;
    private int actual;
    private int size=0;
    /** Constructors */
    public MyHashMap() {
        initial=16;
        factor=0.75;
        buckets=new Collection[initial];
        for (int i=0;i<=initial-1;i++){
            buckets[i]=createBucket();
        }
        actual=initial;
    }

    public MyHashMap(int initialCapacity) {
        initial=initialCapacity;
        factor=0.75;
        buckets=new Collection[initial];
        for (int i=0;i<=initial-1;i++){
            buckets[i]=createBucket();
        }
        actual=initial;
    }

    /**
     * MyHashMap constructor that creates a backing array of initialCapacity.
     * The load factor (# items / # buckets) should always be <= loadFactor
     *
     * @param initialCapacity initial size of backing array
     * @param loadFactor maximum load factor
     */
    public MyHashMap(int initialCapacity, double loadFactor) {
        initial=initialCapacity;
        factor=loadFactor;
        buckets=new Collection[initial];
        for (int i=0;i<=initial-1;i++){
            buckets[i]=createBucket();
        }
        actual=initial;
    }

    /**
     * Returns a data structure to be a hash table bucket
     *
     * The only requirements of a hash table bucket are that we can:
     *  1. Insert items (`add` method)
     *  2. Remove items (`remove` method)
     *  3. Iterate through items (`iterator` method)
     *  Note that that this is referring to the hash table bucket itself,
     *  not the hash map itself.
     *
     * Each of these methods is supported by java.util.Collection,
     * Most data structures in Java inherit from Collection, so we
     * can use almost any data structure as our buckets.
     *
     * Override this method to use different data structures as
     * the underlying bucket type
     *
     * BE SURE TO CALL THIS FACTORY METHOD INSTEAD OF CREATING YOUR
     * OWN BUCKET DATA STRUCTURES WITH THE NEW OPERATOR!
     */
    protected Collection<Node> createBucket() {
        // TODO: Fill in this method.
        return new LinkedList<>();
    }

    // TODO: Implement the methods of the Map61B Interface below
    // Your code won't compile until you do so!

    @Override
    public void put(K key, V value) {
        Node node=new Node(key,value);
        int code=Math.floorMod(node.key.hashCode(),actual);
        Collection<Node> items=buckets[code];
        int k=0;
        for (Node item : items) {
            if (item.key.equals(key)) {
                item.value = value;
                k=1;
            }
        }
        if (k==0){
            buckets[code].add(node);
            size++;
        }
        if ((double) size /actual>factor){
            actual*=2;
            Collection<Node>[] newbuckets=new Collection[actual];
            for (int n=0;n<=actual-1;n++){
                newbuckets[n]=createBucket();
            }
            for (Collection<Node> i:buckets){
                for (Node j:i){
                    int ecode=Math.floorMod(j.key.hashCode(),actual);
                    newbuckets[ecode].add(j);
                }
            }
            buckets=newbuckets;
        }
    }

    @Override
    public V get(K key) {
        int code=Math.floorMod(key.hashCode(),actual);
        Collection<Node> items=buckets[code];
        V v=null;
        for (Node item:items){
            if (item.key.equals(key)){
                v=item.value;
            }
        }
        return v;
    }

    @Override
    public boolean containsKey(K key) {
        int code=Math.floorMod(key.hashCode(),actual);
        Collection<Node> items=buckets[code];
        for (Node item:items){
            if (item.key.equals(key)){
                return true;
            }
        }
        return false;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void clear() {
        Collection<Node>[] newbuckets=new Collection[initial];
        buckets=newbuckets;
        size=0;
        actual=initial;
        for (int i=0;i<=initial-1;i++){
            buckets[i]=createBucket();
        }
    }

    @Override
    public Set<K> keySet() {
        return Set.of();
    }

    @Override
    public V remove(K key) {
        return null;
    }

    @Override
    public Iterator<K> iterator() {
        return null;
    }

}
