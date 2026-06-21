class Solution {
    public int longestConsecutive(int[] nums) {
         if (nums.length==0){
       return 0;
         }
        Arrays.sort(nums);
        int count = 1;
        int longest = 1;
        for(int j=0;j< nums.length-1;j++){
           
        if (nums[j] == nums[j + 1]) {
             continue;
            }

       if(nums[j]+1==nums[j+1]){
        count++;
       }
       else {
                count = 1;
            }

            longest = Math.max(longest, count);
        }
         return longest;
       }
    
        }
       
    

