import java.util.*;

class Solution {

    public void findCombinations(
        int index,
        int[] arr,
        int target,
        ArrayList<Integer> current,
        List<List<Integer>> ans
    ) {

        // Target achieved
        if (target == 0) {
            ans.add(new ArrayList<>(current));
            return;
        }

        // No candidates left
        if (index == arr.length) {
            return;
        }

        // Pick the current element
        if (arr[index] <= target) {
            current.add(arr[index]);

            findCombinations(
                index, arr, target - arr[index],
                current, ans
            );

            current.remove(current.size() - 1);
        }

        // Skip the current element
        findCombinations(
            index + 1, arr, target,
            current, ans
        );
    }

    public List<List<Integer>> combinationSum(
        int[] candidates, int target
    ) {
        List<List<Integer>> ans = new ArrayList<>();

        findCombinations(
            0, candidates, target,
            new ArrayList<>(), ans
        );

        return ans;
    }
}