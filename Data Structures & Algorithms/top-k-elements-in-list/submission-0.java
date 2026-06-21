class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Arrays.sort(nums);
        HashMap<Integer, Integer> map = new HashMap<>();
        for( int num: nums){
            if(map.containsKey(num)){
                map.put(num, map.get(num)+1);
            }else{
            map.put(num,1);
            }
        
            }
        List<Integer>[]bucket= new ArrayList[nums.length+1];
        for (int num: map.keySet()){
            int frequency = map.get(num);
            if(bucket[frequency]== null){
                bucket[frequency]= new ArrayList<>();
            }
        bucket[frequency].add(num);

        }
        int[] answer= new int[k];
        int index = 0;
       for(int i = nums.length;i>=0;i--){
        if(bucket[i]!= null){
            for (int num:bucket[i]){
                answer[index]= num;
                index++;
                if(index==k){
                    return answer;
                }
            }
        }
        
       }
       return answer;
        }
}
    

