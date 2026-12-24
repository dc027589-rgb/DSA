class Solution {
    public void combination(int indx, int[] candidates ,int target,List<Integer> list, List<List<Integer>> ans) {
        if (target == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }
        if (indx == candidates.length || target < 0) {
            return;
        }

       
        if (candidates[indx] <= target) {
            list.add(candidates[indx]);
            combination(indx + 1, candidates, target - candidates[indx], list, ans); 
            list.remove(list.size() - 1);
        }

       
        int next = indx + 1;
        while (next < candidates.length && candidates[next] == candidates[indx]) {
            next++;
        }
        combination(next, candidates, target, list, ans);
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> ans = new ArrayList<>();
        combination(0, candidates, target, ans, res);
        return res;
    }
}