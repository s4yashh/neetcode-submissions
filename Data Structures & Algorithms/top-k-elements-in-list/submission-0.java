class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        ArrayList<int[]> list = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];

        for (int i = 0; i < nums.length; i++) {
            if (visited[i]) continue;
            int c = 0;
            for (int j = i; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    c++;
                    visited[j] = true; 
                }
            }
            list.add(new int[]{nums[i], c});
        }
        list.sort((a, b) -> b[1] - a[1]);
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = list.get(i)[0];
        }

        return result;
    }
}
