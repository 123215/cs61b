import java.util.concurrent.DelayQueue;

import static org.junit.Assert.fail;

public class UnionFind {
    // TODO: Instance variables

    /* Creates a UnionFind data structure holding N items. Initially, all
       items are in disjoint sets. */
    int[] un;
    public UnionFind(int N) {
        // TODO: YOUR CODE HERE
        un=new int[N];
        for (int i=0;i<un.length;i++){
            un[i]=-1;
        }
    }

    /* Returns the size of the set V belongs to. */
    public int sizeOf(int v) {
        // TODO: YOUR CODE HERE
        return -un[find(v)];
    }

    /* Returns the parent of V. If V is the root of a tree, returns the
       negative size of the tree for which V is the root. */
    public int parent(int v) {
        // TODO: YOUR CODE HERE
        if (un[v]==-1){
            return -1;
        }else {
            return un[v];
        }
    }

    /* Returns true if nodes/vertices V1 and V2 are connected. */
    public boolean connected(int v1, int v2) {
        // TODO: YOUR CODE HERE
        if (find(v1)==find(v2)){
            return true;
        }else{
            return false;
        }
    }

    /* Returns the root of the set V belongs to. Path-compression is employed
       allowing for fast search-time. If invalid items are passed into this
       function, throw an IllegalArgumentException. */
    public int find(int v)  throws IllegalArgumentException{
        // TODO: YOUR CODE HERE
        if (v>un.length-1){
            throw new IllegalArgumentException("");
        }
        int s=v;
        int f=v;
        while (un[s]>0){
            s=un[s];
        }
        while (f!=s){
            int t=un[f];
            un[f]=s;
            f=t;
        }
        return s;
    }

    /* Connects two items V1 and V2 together by connecting their respective
       sets. V1 and V2 can be any element, and a union-by-size heuristic is
       used. If the sizes of the sets are equal, tie break by connecting V1's
       root to V2's root. Union-ing an item with itself or items that are
       already connected should not change the structure. */
    public void union(int v1, int v2) throws IllegalArgumentException{
        // TODO: YOUR CODE HERE
        if (v1>un.length-1 || v2>un.length-1){
            throw new IllegalArgumentException("");
        }
        int root1=find(v1);
        int root2=find(v2);
        int size=un[root1]+un[root2];
        if (-un[root1]>-un[root2]){
            un[root2]=root1;
            un[root1]=size;
        }else if(-un[root1]<-un[root2]){
            un[root1]=root2;
            un[root2]=size;
        }else{
            if (root2<root1){
                un[root2]=root1;
                un[root1]=size;
            }else{
                un[root1]=root2;
                un[root2]=size;
            }
        }
    }

}
