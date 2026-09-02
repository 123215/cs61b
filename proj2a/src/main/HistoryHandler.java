package main;

import browser.NgordnetQuery;
import browser.NgordnetQueryHandler;
import ngrams.NGramMap;
import ngrams.TimeSeries;
import org.knowm.xchart.XYChart;
import plotting.Plotter;

import java.util.ArrayList;
import java.util.List;

public class HistoryHandler extends NgordnetQueryHandler {
    public NGramMap ngp;
    public HistoryHandler(NGramMap nmp){
        ngp=nmp;
    }

    @Override
    public String handle(NgordnetQuery q) {
        List<TimeSeries> lts=new ArrayList<>();
        for (String word:q.words()){
            lts.add(ngp.weightHistory(word,q.startYear(), q.endYear()));
        }
        XYChart chat= Plotter.generateTimeSeriesChart(q.words(),lts);
        String s=Plotter.encodeChartAsString(chat);
        return s;
    }
}
