class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int f = -1;
        int sc = -1;

        if(n == 0){
            return 0;
        }

        for(int i =0; i<n; i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int num = ch - '0';

                if(num > f){
                    sc = f;
                    f = num;
                }else if(num < f && num > sc){
                    sc = num;
                }
            }
        }
        return sc;
    }
}