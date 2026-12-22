class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums); // Keeps output subsets in clean order (optional for HashSet logic)
        backtrack(0, nums, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int start, int[] nums, List<Integer> current, List<List<Integer>> result) {
        result.add(new ArrayList<>(current));

        Set<Integer> usedAtLevel = new HashSet<>(); // Fresh per recursion depth

        for (int i = start; i < nums.length; i++) {
            if (!usedAtLevel.add(nums[i])) {
                continue; // Already branched on this value at this level
            }

            current.add(nums[i]);
            backtrack(i + 1, nums, current, result);
            current.remove(current.size() - 1);
        }
    }
}