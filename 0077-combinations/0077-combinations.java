import java.util.*;

class Solution {

    public void generate(
        int start,
        int n,
        int k,
        ArrayList<Integer> current,
        List<List<Integer>> ans
    ) {

        // We have selected exactly k elements
        if (current.size() == k) {
            ans.add(new ArrayList<>(current));
            return;
        }

        // Try every available number
        for (int i = start; i <= n; i++) {

            // Choose
            current.add(i);

            // Explore next choices
            generate(i + 1, n, k, current, ans);

            // Undo the choice
            current.remove(current.size() - 1);
        }
    }

    public List<List<Integer>> combine(int n, int k) {

        List<List<Integer>> ans = new ArrayList<>();

        generate(1, n, k, new ArrayList<>(), ans);

        return ans;
    }
}