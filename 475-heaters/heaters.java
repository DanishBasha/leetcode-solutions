class Solution {
    public int findRadius(int[] houses, int[] heaters) {
    //  HashMap <Integer,Integer> map = new HashMap<>();
    //   for (int i = 0;i<heaters.length;i++){
    //     for (int j  = 0;j<houses.length;j++){
    //         if(i == 0){
    //           map.put(houses[j],Math.abs(heaters[i]-houses[j]));
    //         }else {
    //            int poss  = Math.abs(heaters[i]-houses[j]);
    //            if (map.get(houses[j]) > poss){
    //             map.put(houses[j],poss);
    //            }
    //         }
    //     }
    //   }
    //   int maximumPoss = Integer.MIN_VALUE;
    //   for(int i = 0;i<houses.length;i++){
    //       maximumPoss = Math.max(maximumPoss,map.get(houses[i]));
    //   }
    //   return maximumPoss; 
    Arrays.sort(heaters);
    int ans =  0;
    for (int house : houses){
     int left = 0;
     int right =  heaters.length-1;
     int minDist = Integer.MAX_VALUE;
     while(left<= right ){
        int mid = left + (right-left)/2;
        int dist =  Math.abs(heaters[mid]-house);
        minDist = Math.min(minDist,dist);
        if (heaters[mid] < house){
            left = mid+1;
        }else {
            right = mid-1;
        }
     }
      ans = Math.max(ans,minDist);
    }
    return ans;
    }
}