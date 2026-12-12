class Solution {
    public int[] singleNum(int[] arr) {
        // Code here
        int ans[]=new int[2];
        int index=0;
        Arrays.sort(arr);
        HashMap<Integer, Integer> map=new HashMap<>();
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        
        for (int num : arr) {
                   if (map.get(num) == 1) {
                       ans[index]=num;
                       index++;
                   }
               }
        
        return ans;
    }
}