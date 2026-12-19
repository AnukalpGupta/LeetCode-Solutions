class Solution {
public:
    bool isPrefixString(string s, vector<string>& words) {
        string pucchi = "";

        for(int i = 0; i<words.size(); i++ ) {
            pucchi = pucchi + words[i];
            if(pucchi == s) {
                return true;
            }
        }
        return false;
    }
};