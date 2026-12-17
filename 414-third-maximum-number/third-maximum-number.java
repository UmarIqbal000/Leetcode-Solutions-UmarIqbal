import java.util.*;

class Solution {
    public int thirdMax(int[] nums) {
        // 1. Add all elements to a Set to remove duplicates
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        // 2. Convert the Set into a List so we can sort it
        List<Integer> list = new ArrayList<>(set);
        
        // 3. Sort in descending order (largest to smallest)
        Collections.sort(list, Collections.reverseOrder());

        // 4. Return the 3rd maximum if it exists, otherwise return the 1st maximum
        if (list.size() >= 3) {
            return list.get(2);
        }
        return list.get(0);
    }
}