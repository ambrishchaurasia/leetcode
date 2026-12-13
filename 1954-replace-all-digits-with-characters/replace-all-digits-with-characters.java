class Solution {
    public String replaceDigits(String s) {
        char str[]=s.toCharArray();
        StringBuilder sb=new StringBuilder();
        for(int i=1;i<s.length();i+=2)
        {
        
            sb.append(str[i-1]);
            sb.append((char)(str[i-1]+(str[i]-'0')));
        }
        if(s.length()%2!=0)
        sb.append(str[str.length-1]);
        return sb.toString();
        

    }
}