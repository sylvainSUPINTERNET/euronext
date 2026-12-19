package com.k.prep;

import com.k.prep.aspects.LRUCache;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.*;

@SpringBootApplication
public class PrepApplication {

    public static void main(String[] args) {
        SpringApplication.run(PrepApplication.class, args);

        //mergeIntervals();
        lruCache();

    }


    static void mergeIntervals() {
        /*
        input  : [[1, 3], [8, 10], [2, 6], [15, 18]]
        output : [[1, 6], [8, 10], [15, 18]]
        */
        int[][] intervals = {
                {1,3},
                {8,10},
                {2,6},
                {15,18}
        };

        // Step 1 : sort interval on the first value
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));


        List<int[]> list = new ArrayList<>();
        // Step 2: merge
        int[] prev = null;
        for ( int[] interval : intervals ) {

            if ( prev != null ) {
                if ( prev[1] >= interval[0] ) {
                    prev[1] = Math.max(prev[1], interval[1]);
                } else {
                    list.add(prev);
                }
            }
            prev = interval;
        }
        if (prev != null) {
            list.add(prev);
        }

        for (int[] interval : list) {
            System.out.println(Arrays.toString(interval));
        }
    }

    static void lruCache() {
        LRUCache lruCache = new LRUCache(3);
        lruCache.put(1, "OK");
        lruCache.put(2, "ok");
        lruCache.put(3, "ok");
        lruCache.put(4, "ok");

    }

}
