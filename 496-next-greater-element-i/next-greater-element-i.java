class Solution {

    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> s = new Stack<>();
        HashMap<Integer, Integer> H = new HashMap<>();

        for (int num : nums2) {
            while (!s.isEmpty() && num > s.peek()) {
                H.put(s.pop(), num);
            }
            s.push(num);
        }

        while (!s.isEmpty()) {
            H.put(s.pop(), -1);
        }

        int ans[] = new int[nums1.length];
        for (int i = 0; i < ans.length; i++) {
            ans[i] = H.get(nums1[i]);
        }

        return ans;
    }
}
