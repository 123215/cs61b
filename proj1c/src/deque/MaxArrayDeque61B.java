package deque;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.lang.Math;

public class MaxArrayDeque61B<T> implements Deque61B<T>{

    private T[] items;
    private int size;
    private int pointer=0;
    public int capcity=8;
    public Comparator<T> cop;

    public MaxArrayDeque61B(){
        items = (T[]) new Object[capcity];
        size=0;
    }

    public MaxArrayDeque61B(Comparator<T> c){
        items = (T[]) new Object[capcity];
        size=0;
        cop=c;
    }



    public T max(){
        if (size!=0){
            int maxindex=0;
            int index=0;
            for (T i : toList()){
                int c=cop.compare(get(index),get(maxindex));
                if (c>0){
                    maxindex=index;
                }
                index+=1;
            }
            return get(maxindex);
        }else{
            return null;
        }
    }

    public T max(Comparator<T> c){
        if (size!=0){
            int maxindex=0;
            int index=0;
            for (T i : items){
                int cp=c.compare(items[index],items[maxindex]);
                if (cp>0){
                    maxindex=index;
                }
            }
            return items[maxindex];
        }else{
            return null;
        }
    }

    @Override
    public void addFirst(T x) {
        if (size>=capcity){
            int newcapcity=capcity*2;
            resize(newcapcity);
            capcity=newcapcity;
        }
        if (size==0){
            items[size]=x;
            size+=1;
        }else{
            pointer-=1;
            int index=Math.floorMod(pointer,capcity);
            items[index]=x;
            size+=1;
        }}

    @Override
    public void addLast(T x) {
        if (size>=capcity){
            int newcapcity=capcity+1;
            resize(newcapcity);
            capcity=newcapcity;
        }
        int lastIndex = Math.floorMod(pointer + size , capcity);
        items[lastIndex]=x;
        size+=1;
    }

    public void resize(int x){
        T[] a=(T[]) new Object[x];
        int index=0;
        while (index<size){
            a[index]=get(index);
            index+=1;
        }
        items=a;
        pointer=0;
    }

    @Override
    public List<T> toList() {
        List<T> list=new ArrayList<>();
        int index=0;
        for (T i:items){
            list.add(get(index));
            index+=1;
            if (get(index)==null){
                break;
            }
        }
        return list;
    }

    @Override
    public boolean isEmpty() {
        if (size==0){
            return true;
        }else{
            return false;
        }
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public T removeFirst() {
        int index=Math.floorMod(pointer,capcity);
        T first=items[index];
        items[index]=null;
        size-=1;
        pointer+=1;
        if (size<capcity/2){
            resize(capcity/2);
            capcity=capcity/2;
        }
        return first;
    }

    @Override
    public T removeLast() {
        int lastIndex = Math.floorMod(pointer + size - 1, capcity);
        T last=items[lastIndex];
        items[lastIndex]=null;
        size-=1;
        if (size<=capcity/2){
            resize(capcity/2);
            capcity=capcity/2;
        }
        return last;
    }

    @Override
    public T get(int index) {
        int i=Math.floorMod(pointer+index,capcity);
        return items[i];
    }

    @Override
    public T getRecursive(int index) {
        return null;
    }

    public Iterator<T> iterator(){
        return new ArrayIterator();
    }

    private class ArrayIterator implements Iterator<T>{
        public int index;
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
            T item = items[index];
            index+=1;
            return item;
        }

    }

    public boolean equals(Object x){
        int index=0;
        if (x instanceof MaxArrayDeque61B o){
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

    public String toString() {
        List<T> a=this.toList();
        return a.toString();
    }
}
