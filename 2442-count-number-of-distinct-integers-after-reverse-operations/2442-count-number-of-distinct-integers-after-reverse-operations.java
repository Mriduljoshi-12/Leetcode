class Solution {
    public int countDistinctIntegers(int[] nums) {
        HashSet<Integer> hash = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            int rev=0;
            int temp=nums[i];
            hash.add(temp);
            while(temp!=0){
                int dig=temp%10;
                rev=rev*10+dig;
                temp/=10;
            }
            hash.add(rev);
        }
        return hash.size();
    }
}