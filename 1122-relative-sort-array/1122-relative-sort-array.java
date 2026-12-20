class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int max = 0;
        for (int x : arr1) if (max < x) max = x;
        int[] freq = new int[max + 1];
        for (int x : arr1) freq[x]++;
        int idx = 0;
        for (int i = 0; i < arr2.length; i++) {
            while (freq[arr2[i]]-- > 0) {
                arr1[idx++] = arr2[i];
            }
        }
        for (int i = 0; i < freq.length; i++) {
            while (freq[i]-- > 0) {
                arr1[idx++] = i;
            }
        }
        return arr1;
    }
}