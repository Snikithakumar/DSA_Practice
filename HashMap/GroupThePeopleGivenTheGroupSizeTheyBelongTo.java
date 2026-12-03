package HashMap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode 1282: Group the People Given the Group Size They Belong To
 * https://leetcode.com/problems/group-the-people-given-the-group-size-they-belong-to/
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class GroupThePeopleGivenTheGroupSizeTheyBelongTo {
    public List<List<Integer>> groupThePeople(int[] groupSizes) {
        Map<Integer, List<Integer>> buckets = new HashMap<>();
        List<List<Integer>> result = new ArrayList<>();

        for (int id = 0; id < groupSizes.length; id++) {
            int size = groupSizes[id];
            List<Integer> bucket = buckets.computeIfAbsent(size, k -> new ArrayList<>());
            bucket.add(id);

            if (bucket.size() == size) {
                result.add(bucket);
                buckets.remove(size);
            }
        }
        return result;
    }
}
