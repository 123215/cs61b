package deque;

import java.util.Iterator;
import java.util.List;
import java.util.ArrayList; // import the ArrayList class

public class LinkedListDeque61B<T> implements Deque61B<T> {

    private Node sentinel;
    private int size;

    public LinkedListDeque61B(){
        sentinel=new Node(null,null,null);
        sentinel.next=sentinel;
        sentinel.previous=sentinel;
    }



    private class Node{
        public T item;
        public Node next;
        public Node previous;

        public Node(T i,Node n,Node p){
            item=i;
            next=n;
            previous=p;
        }
    }

    @Override
    public void addFirst(T x) {
        Node p=new Node(x,null,sentinel);
        Node first=sentinel.next;
        first.previous=p;
        p.next=first;
        sentinel.next=p;
        size+=1;
    }

    @Override
    public void addLast(T x) {
        Node p=new Node(x,sentinel,null);
        Node last=sentinel.previous;
        last.next=p;
        p.previous=last;
        sentinel.previous=p;
        size+=1;
    }

    @Override
    public List<T> toList() {
        Node next=sentinel.next;
        T item=next.item;
        List<T> list=new ArrayList<>(){};
        while (item!=null){
            list.add(item);
            next=next.next;
            item= next.item;
        }
        return list;
    }

    @Override
    public boolean isEmpty() {
        if (sentinel.next==sentinel){
            return true;
        }else {
            return false;
        }
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public T removeFirst() {
        T item= sentinel.next.item;
        Node snn=sentinel.next.next;
        sentinel.next=snn;
        snn.previous=sentinel;
        return item;
    }

    @Override
    public T removeLast() {
        T item= sentinel.previous.item;
        Node spp=sentinel.previous.previous;
        spp.next=sentinel;
        sentinel.previous=spp;
        return item;
    }

    @Override
    public T get(int index) {
        T gitem;
        Node node=sentinel;
        if (index>=0 && index<=size-1){
            while (index>=0){
                node=node.next;
                index-=1;
            }
            gitem=node.item;
            return gitem;
        }else {
            return null;
        }
    }

    @Override
    public T getRecursive(int index) {
        class recursvie{
            Node node=sentinel.next;
            public Node helper(int index){
                if (index==0){
                    return node;
                }
                if (index>=size || index<0){
                    return null;
                }
                node=node.next;
                return helper(index-1);
            }
        }
        recursvie h=new recursvie();
        Node a = h.helper(index);
        if (a==null){
            return null;
        }
        return a.item;
    }

    public Iterator<T> iterator(){
        return new ArrayIterator();
    }

    private class ArrayIterator implements Iterator<T>{
        public int index;
        private Node node=sentinel.next;
        public ArrayIterator(){
            index=0;
        }
        public boolean hasNext(){
            if (index==size){
                return false;
            }else{
                return true;
            }
        }

        public T next(){
            T item = node.item;
            node=node.next;
            index+=1;
            return item;
        }

    }

    public boolean equals(Object x){
        int index=0;
        if (x instanceof LinkedListDeque61B o){
            if (o.size!=this.size){
                return false;
            }
            for (T i:this){
                if (!(o.get(index).equals(i))){
                    return false;
                }
                index+=1;
            }
        }
        return true;
    }

    @Override
    public String toString() {
        List<T> a=this.toList();
        return a.toString();
    }
}