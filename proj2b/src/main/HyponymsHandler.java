package main;

import browser.NgordnetQuery;
import browser.NgordnetQueryHandler;
import edu.princeton.cs.algs4.In;

import java.util.List;
import java.util.Set;


public class HyponymsHandler extends NgordnetQueryHandler {

    Graph<Integer,String> graph;
    public HyponymsHandler(Graph<Integer,String> g,String file1,String file2){
        In in2=new In(file2);
        In in1=new In(file1);
        graph=g;

        while (!in1.isEmpty()){
            String nextline=in1.readLine();
            String[] splitline=nextline.split(",");
            String[] words=splitline[1].split(" ");
            g.createNode(Integer.parseInt(splitline[0]),words[0]);
                for (int i=0;i<=words.length-1;i++){
                    g.addvalue(Integer.parseInt(splitline[0]),words[i]);
                }
        }

        while (!in2.isEmpty()){
            String nextline=in2.readLine();
            String[] splitline=nextline.split(",");
            int key1=Integer.parseInt(splitline[0]);
            if (splitline.length>=2){
                for (int i=1;i<=splitline.length-1;i++){
                    int key2=Integer.parseInt(splitline[i]);
                    g.addEdge(key1,key2);
                }
            }
        }
    }

    @Override
    public String handle(NgordnetQuery q) {
        List<String> words=q.words();
        java.util.Set<String> set0=graph.getSet(graph.graph,words.get(0),0);
        for (String i:words){
            java.util.Set<String> set1=graph.getSet(graph.graph,i,0);
            set0.retainAll(set1);
        }
        return set0.toString();
    }
}
