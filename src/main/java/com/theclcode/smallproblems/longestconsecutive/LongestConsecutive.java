package com.theclcode.smallproblems.longestconsecutive;

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutive {

    static void main() {
        int[] arr = {100, 4, 100, 200, 1, 3, 2};
        System.out.println(longestConsecutive(arr));

    }

    public static int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int i : nums) {
            set.add(i);
        }
        int best = 0;
        for(int i : set) {
            if(set.contains(i - 1)) {
                continue;
            }
            int curr = 1;
            int copy = i;
            while(set.contains(copy + 1)) {
                curr++;
                copy++;
            }
            best = Math.max(best, curr);
        }
        return best;

    }
}
