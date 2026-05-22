import java.util.*;

class Solution {
    public static ArrayList<Integer> findUnion(int[] a, int[] b) {
        // Use a TreeSet if you want the union to be sorted (common in this problem)
        // Use a HashSet if order doesn't matter
        Set<Integer> set = new TreeSet<>(); 

        for (int num : a) {
            set.add(num);
        }
        for (int num : b) {
            set.add(num);
        }

        // Convert the set back to an ArrayList to match the return type
        return new ArrayList<>(set);
    }
}
