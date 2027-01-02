class Solution {
    public int secondHighest(String s) {
        List<Integer>digit=new ArrayList<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(Character.isDigit(c)){
                int num=c-'0';
                if(!digit.contains(num)){
                digit.add(num);
                }
            }  
        }
        Collections.sort(digit);
        if(digit.size()>=2){
            return digit.get(digit.size()-2);
        }
        return -1;
    }
}