void reverseString(char* s, int sSize) {

int n=sSize-1;
int l=0;
char temp;
    while(l<n)
    {
        temp=s[l];
        s[l]=s[n];
        s[n]=temp;
        n--;
        l++;
    }
}