// public class tscomplexity {

//     public static void main(String[] args) {
//         long start = System.currentTimeMillis();
//         for(int i=0 ;i<1000000;i++){
            
//         }
//         long end = System.currentTimeMillis();
//         System.out.println(end - start);
//     }
// }  
class Solution {
    public long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {
        long ans=Long.MAX_VALUE;
        ans = Math.min(ans, ((long) cost1 * need1) + ((long) cost2 * need2));
        ans = Math.min(ans, (long) Math.max(need1, need2) * costBoth);
        long m = Math.min(need1, need2);
        long c = (m * costBoth) + ((long) (need1 - m) * cost1) + ((long) (need2 - m) * cost2);
        ans = Math.min(ans, c);
        return ans;
    }
}