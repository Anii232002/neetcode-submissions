class Solution {
    HashMap<String,Integer> palindromeMap ;
    public int countSubstrings(String s) {
        palindromeMap = new HashMap<String,Integer>();
        int n = s.length();
        int cnt = 0;
        // for(int i = 0; i< n; i++){
        //     for(int j = i; j< n; j++){
        //         cnt += isPalindrome(i,j,s);
        //     }
        // }
        for(int i = 0; i< n; i++){
            int st = i;
            int end = i;

            while(st>=0 && end <n && s.charAt(st)==s.charAt(end)){
                cnt ++;
                st--;
                end++;
            }

            st = i;
            end = i+1;

             while(st>=0 && end <n && s.charAt(st)==s.charAt(end)){
                cnt ++;
                st--;
                end++;
            }

        }
        
        return cnt;
    }

     
}
