class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Arrays.sort(nums);
        int n = nums.length;
        HashMap<Integer, Integer> hash = new HashMap<>();
        int[] ans = new int[k];
        for(int arr : nums){
            hash.put(arr, hash.getOrDefault(arr, 0) + 1);
        }
        for(int i  = 0; i < k ; i++){
            int maxfreq = 0;
            int maxelement = 0;
            for(Map.Entry<Integer,Integer> entry : hash.entrySet()){
                if(entry.getValue() > maxfreq){
                    maxfreq = entry.getValue();
                    maxelement = entry.getKey();
                }
            }
        
        ans[i] = maxelement;
        hash.remove(maxelement);
        }

      return ans;
    }
}
