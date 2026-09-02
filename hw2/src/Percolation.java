import edu.princeton.cs.algs4.WeightedQuickUnionUF;
import static java.lang.Math.abs;


public class Percolation {
    // TODO: Add any necessary instance variables.
    public int[][] grid;
    public int[][] directionx= {{0,1},{0,-1}};
    public int[][] directiony={{1,0},{-1,0}};
    WeightedQuickUnionUF set;
    WeightedQuickUnionUF full;
    int l;
    int vlp;
    int s=0;
    int vmp;

    public Percolation(int N) {
        // TODO: Fill in this constructor.
        grid = new int[N][N];
        l=N;
        vlp=N*N+1;
        vmp=N*N+2;
        set=new WeightedQuickUnionUF(N*N+2);
        full=new WeightedQuickUnionUF(N*N+3);
        for (int i = 0; i <= grid.length - 1; i++) {
            for (int j = 0; j <= grid.length - 1; j++) {
                grid[i][j]=0;
            }
        }
    }


    public void open(int row, int col) {
        // TODO: Fill in this method.
        if (row >= grid.length || col >= grid.length || row < 0 || col < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (grid[row][col] == 0) {
            s++;
            if (row == 0) {
                set.union(row*l+col,vlp);
                full.union(row*l+col,vlp);
            }
                grid[row][col] = 1;
        }

        for (int[] i:directionx){
            if (col+i[1]>=0 && col+i[1]<=l-1 && is_Connected(row,col,row+i[0],col+i[1])){
                int id1=row*l+col;
                int id2=(row+i[0])*l+col+i[1];
                set.union(id1,id2);
                full.union(id1,id2);
            }
        }

            for (int[] i:directiony){
                if (row+i[0]>=0 && row+i[0]<=l-1 && is_Connected(row,col,row+i[0],col+i[1])){
                    int id1=row*l+col;
                    int id2=(row+i[0])*l+col+i[1];
                    set.union(id1,id2);
                    full.union(id1,id2);
                }
            }

        if (row==l-1){
            full.union(row*l+col,vmp);
        }
    }

    public boolean isOpen(int row, int col) {
        // TODO: Fill in this method.
        if (row >= grid.length || col >= grid.length || row < 0 || col < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (grid[row][col]==1){
            return true;
        }
        return false;
    }

    public boolean isFull(int row, int col) {
        // TODO: Fill in this method.
        if (row >= grid.length || col >= grid.length || row < 0 || col < 0) {
            throw new IndexOutOfBoundsException();
        }
        int id=row*l+col;
        if (set.connected(id,vlp)){
            return true;
        }
        return false;
    }

    public int numberOfOpenSites() {
        // TODO: Fill in this method.
        return s;
    }

    public boolean percolates() {
        if (full.connected(vmp,vlp)){
            return true;
        }else {
            return false;
        }
    }
    // TODO: Add any useful helper methods (we highly recommend this!).
    // TODO: Remove all TODO comments before submitting.

    public boolean is_Connected(int row,int col,int trow,int tcol){
        if ((abs(trow-row)==1 && col==tcol) || (abs(tcol-col)==1 && trow==row)){
            if (isOpen(trow,tcol)){
                return true;
            }else{
                return false;
            }
        }else{
            return false;
        }
    }


}