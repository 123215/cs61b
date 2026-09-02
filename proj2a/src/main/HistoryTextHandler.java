package main;

import browser.NgordnetQuery;
import browser.NgordnetQueryHandler;
import ngrams.NGramMap;
import ngrams.TimeSeries;

public class HistoryTextHandler extends NgordnetQueryHandler {

    public NGramMap ngp;
    public HistoryTextHandler(NGramMap nmp){
        ngp=nmp;
    }

    @Override
    public String handle(NgordnetQuery q) {
        String response="";
        for (String word:q.words()){
            response+=word+":"+" "+ngp.weightHistory(word, q.startYear(), q.endYear()).toString()+"\n";
        }
        return response;
    }
}
