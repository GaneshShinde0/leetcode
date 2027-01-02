class Solution {
    public int secondHighest(String s) {
        int largest = -1, secondLargest = -1;
        for(char c:s.toCharArray()){
            if(c>='a' && c<='z') continue;
            int curr = c-'0';
            if(curr>largest){
                secondLargest = largest;
                largest = curr;
            }else if(curr<largest && curr>secondLargest){
                secondLargest = curr;
            }
        }
        return secondLargest;
    }
}