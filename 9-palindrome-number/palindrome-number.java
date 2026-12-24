class Solution {
    public boolean isPalindrome(int x) {
        boolean result = false;
        int number = x;
        int reverse = 0;

        while(number>0){
            int rem = 0;
            rem = number % 10;
            reverse = reverse * 10 + rem;
            number /=10;
        }
        if(reverse == x){
            result = true;
        }
        return result;
    }
}