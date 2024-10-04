class Solution {
    public String reformat(String s) {
        int a = 0, b = 0;
        List<Character> chars = new ArrayList<>();
        List<Character> digits = new ArrayList<>();
        for(int i = 0; i < s.length(); i++){
            if((int)(s.charAt(i)) > 96 && (int)(s.charAt(i)) < 123){
                a++;
                chars.add(s.charAt(i));
            }else{
                b++;
                digits.add(s.charAt(i));
            }
        }
        StringBuilder ans = new StringBuilder();
        if(Math.abs(a - b) == 1 || (a - b) == 0){
            if(a - b >= 0){
                for(int i = 0; i < chars.size(); i++){
                    ans.append(chars.get(i));

                    if(i < digits.size()){
                        ans.append(digits.get(i));
                    }
                }
            }else{
                for(int i = 0; i < digits.size(); i++){
                    ans.append(digits.get(i));

                    if(i < chars.size()){
                        ans.append(chars.get(i));
                    }
                }
            }
        }else{
            return "";
        }
        return ans.toString();
    }
}