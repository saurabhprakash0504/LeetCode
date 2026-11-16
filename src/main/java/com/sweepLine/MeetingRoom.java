package com.sweepLine;

import java.util.ArrayList;
import java.util.Collections;

public class MeetingRoom {

    public static void main(String[] args) {
        int[][] arr = {{0, 30}, {5, 10}, {15, 20}};
        System.out.println(canAttend(arr));
    }

    static boolean canAttend(int[][] arr) {
        ArrayList<Temp7> al = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            al.add(new Temp7(arr[i][0], arr[i][1]));
        }

        Collections.sort(al, (a, b) -> a.s - b.s);

        int start = al.get(0).s;
        int end = al.get(0).e;

        for (int i = 1; i < al.size(); i++) {
            if (end <= al.get(i).s) {
                start = al.get(i).s;
                end = al.get(i).e;
            } else {
                return false;
            }
        }

        return true;
    }
}

class Temp7 {
    int s;
    int e;

    Temp7(int ss, int ee) {
        s = ss;
        e = ee;
    }
}
}
