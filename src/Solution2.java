import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution2 {
    public List<int[]> twoSumAll(int[] nums, int target) {

    List<int[]> pares = new ArrayList<>();

    for (int i = 0; i < nums.length; i++) {
        for (int j = i + 1; j < nums.length; j++) {
            if (nums[i] + nums[j] == target) {
                pares.add(new int[]{i, j});
            }
        }
    }

    return pares;
}

    public static void main(String[] args) {

        Solution2 sol = new Solution2();

        int[] nums = {2, 7, 3, 6};
        int target = 9;

       List<int[]> resultado = sol.twoSumAll(nums, target);
       
       for(int[] par :resultado){
       System.out.println(Arrays.toString(par));
       }

    }
}