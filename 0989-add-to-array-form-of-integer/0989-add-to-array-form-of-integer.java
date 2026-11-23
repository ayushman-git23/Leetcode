import java.math.BigInteger;
import java.util.*;

class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        BigInteger combined = BigInteger.ZERO;
        for (int n : num) {
            combined = combined.multiply(BigInteger.TEN).add(BigInteger.valueOf(n));
        }
        
        BigInteger sum = combined.add(BigInteger.valueOf(k));
        String sumStr = String.valueOf(sum);
        
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < sumStr.length(); i++) {
            res.add(sumStr.charAt(i) - '0');
        }
        return res;
    }
}
