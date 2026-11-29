class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> counter = new HashMap<>();
        counter.put(0, 1);
        int ans = 0, s = 0;
        for (int x : nums) {
            s += x;
            ans += counter.getOrDefault(s - k, 0);
            counter.merge(s, 1, Integer::sum);
        }
        return ans;
    }
}