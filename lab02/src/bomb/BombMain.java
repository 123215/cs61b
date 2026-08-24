package bomb;

import common.IntList;

import java.util.ArrayList;
import java.util.List;

public class BombMain {
    public static void answers(String[] args) {
        int phase = 2;
        IntList myintlist=IntList.of(0,9,3,0,8);
        if (args.length > 0) {
            phase = Integer.parseInt(args[0]);
        }
        // TODO: Find the correct inputs (passwords) to each phase using debugging techniques
        Bomb b = new Bomb();
        if (phase >= 0) {
            b.phase0("39291226");
        }
        if (phase >= 1) {
            b.phase1(myintlist); // Figure this out too
        }
        if (phase >= 2) {
            b.phase2("-81201430");
        }
    }
}
