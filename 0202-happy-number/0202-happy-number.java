import java.util.HashSet;

class Solution {

    private int sumOfSquareOfDigit(int n){
        int sum = 0;
        while(n > 0){
            int digit = n % 10;
            sum = sum + (digit * digit);
            n /= 10;
        }
        return sum;
    }
    public boolean isHappy(int n) {
        int slow = n;
        int fast = n;
        while(fast != 1){
            slow = sumOfSquareOfDigit(slow);
             fast = sumOfSquareOfDigit(sumOfSquareOfDigit(fast));

             if(fast == 1){
                return true;
            }
            if(slow == fast){
                return false;
            }
           
        }

        return true;
    }





    // public boolean isHappy(int n) {
    //     HashSet<Integer> seen = new HashSet<>();
        
    //     while (n != 1 && !seen.contains(n)) {
    //         seen.add(n);
    //         n = getNext(n);
    //     }
        
    //     return n == 1;
    // }
    
    // private int getNext(int n) {
    //     int sum = 0;
    //     while (n > 0) {
    //         int digit = n % 10;
    //         sum += digit * digit;
    //         n /= 10;
    //     }
    //     return sum;
    // }
}
