class Solution {
public:
    string removeTrailingZeros(string num) {
        int  y =num.length()-1;
        while(y>0&&num[y]=='0')
        {
            num.pop_back();
            y--;
        }
      
        return num;
    }
};