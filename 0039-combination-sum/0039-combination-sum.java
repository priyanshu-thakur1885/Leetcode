import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> answer = new ArrayList<>();

        backtrack(candidates, target, 0,
                  new ArrayList<>(), answer);

        return answer;
    }

    private void backtrack(int[] candidates, int target,
                           int index,
                           List<Integer> current,
                           List<List<Integer>> answer) {

        // Target reached
        if (target == 0) {
            answer.add(new ArrayList<>(current));
            return;
        }

        // Target exceeded
        if (target < 0) {
            return;
        }

        for (int i = index; i < candidates.length; i++) {

            // Choose
            current.add(candidates[i]);

            // Explore
            backtrack(candidates,
                      target - candidates[i],
                      i,
                      current,
                      answer);

            // Undo
            current.remove(current.size() - 1);
        }
    }
}