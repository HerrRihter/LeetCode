package org.trinogin;

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> list = new ArrayList<>();

        list.add(new ArrayList<>());

        for (int num : nums) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                List<Integer> next = new ArrayList<>(list.get(i));
                next.add(num);
                list.add(next);
            }
        }
        return list;
    }
}