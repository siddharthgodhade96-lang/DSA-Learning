class Solution {
    public int houseRobber(ArrayList<Integer>al) {
        int n = al.size();
        int prev1 = al.get(0);
        int prev2 = 0;

        for(int i=1;i<n;i++) {
            int pick = prev2 + al.get(i);
            int notPick = prev1;
            int current = Math.max(pick, notPick);
            prev2 = prev1;
            prev1 = current;
        }
    return prev1;
    }

    public int rob(int[] nums) {
        if(nums.length<2) return nums[0];
        ArrayList<Integer>temp1 = new ArrayList<>();
        ArrayList<Integer>temp2 = new ArrayList<>();
        for(int i = 0;i < nums.length; i++) {
            if(i != 0)temp1.add(nums[i]);
            if(i != nums.length-1)temp2.add(nums[i]);
        }
        int res1 = houseRobber(temp1);
        int res2 = houseRobber(temp2);
        return Math.max(res1,res2);
    }
}