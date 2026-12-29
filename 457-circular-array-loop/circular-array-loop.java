class Solution {
    public int nextIndex(int[] nums ,int i , boolean forward){
        boolean dir = nums[i] > 0;
        //cycle ka movement ek hi direction mein hona chaiye;
        if(dir != forward)
            return -1;
        
        int n = nums.length;
        int next = ((i + nums[i])%n + n)%n;  // calculating next index

        if(next == i)      //single element cycle not allowed
            return -1;

        return next;
    }
    public boolean circularArrayLoop(int[] nums) {
        
        int n = nums.length;

        for(int i = 0 ; i < n ; i++)
        {
            //skip already visited element
            if(nums[i] == 0)
                continue;

            int slow = i;
            int fast = i;

            //store the initial direction
            boolean forward = nums[i]>0;

            while(true)
            {
                //slow moves one step
                slow = nextIndex(nums , slow , forward);
                if(slow == -1)
                    break;

                //fast moves two step
                fast = nextIndex(nums , fast , forward);
                if(fast == -1)
                    break;

                fast = nextIndex(nums , fast , forward);
                if(fast == -1)
                    break;

                //cycle found
                if(slow == fast)
                    return true;
            }

            // Mark only elements having the same direction
            int curr = i;

            while (nums[curr] != 0 && (nums[curr] > 0) == forward) {

                int next = ((curr + nums[curr]) % n + n) % n;

                // Mark current index as visited
                nums[curr] = 0;

                // Stop if it is a self-loop
                if (next == curr) 
                    break;
                
                curr = next;
            }
        }
        return false;
    }
}