import java.util.*;

class Solution {

    public void generate(
        int[] arr,
        boolean[] visited,
        ArrayList<Integer> current,
        List<List<Integer>> ans
    ) {

        // A complete permutation is generated
        if (current.size() == arr.length) {
            ans.add(new ArrayList<>(current));
            return;
        }

        // Try every element
        for (int i = 0; i < arr.length; i++) {

            // Skip already selected elements
            if (visited[i]) {
                continue;
            }

            // Choose
            visited[i] = true;
            current.add(arr[i]);

            // Explore
            generate(arr, visited, current, ans);

            // Undo the choice
            current.remove(current.size() - 1);
            visited[i] = false;
        }
    }

    public List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();

        boolean[] visited = new boolean[nums.length];

        generate(nums, visited, new ArrayList<>(), ans);

        return ans;
    }
}