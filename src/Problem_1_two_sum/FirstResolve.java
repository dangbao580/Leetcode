package Problem_1_two_sum;

public class FirstResolve{
    public static void main(String[] args) {
        int[] number = Solution.twoSum(new int[]{2,1,  7, 15}, 9);
        for(int c : number ){
            System.out.println(c);
        }
    }

    static class  Solution {
        public static int[] twoSum(int[] nums, int target) {
            int[] result = new int[2];
            for (int i=0;i<nums.length-1;i++){
                for (int j=i+1;j<nums.length;j++){
                    if (nums[i]+nums[j]==target){
                        result[0] = i;
                        result[1] = j;
                    }
                }
            }
            return result;
        }
    }
}
