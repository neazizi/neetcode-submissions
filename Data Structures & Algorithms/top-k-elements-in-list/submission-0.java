class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map <Integer, Integer> map=new HashMap<>();

        //count frequencies
        for(int num:nums){
            map.put(num, map.getOrDefault(num,0)+1);
        }

        //get unique numbers
        List<Integer> result=new ArrayList<>(map.keySet());

        //sort by frequency
        result.sort((a,b)-> map.get(b)-map.get(a));
        

        //create answer array
        int[] answer =new int[k];

        //take the first k numbers
        for(int i=0;i<k;i++){
            answer[i]=result.get(i);
        }

        return answer;

        
        
    }
}
