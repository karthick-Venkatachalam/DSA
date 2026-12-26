

char* longestCommonPrefix(char** strs, int strsSize) {
    if (strsSize == 0) return "";
    
    char* prefix = strdup(strs[0]); // make a copy of first string
    
    for (int i = 1; i < strsSize; i++) {
        int j = 0;
        while (prefix[j] && strs[i][j] && prefix[j] == strs[i][j]) {
            j++;
        }
        prefix[j] = '\0';
        if (prefix[0] == '\0') break;
    }
    
    return prefix;
}