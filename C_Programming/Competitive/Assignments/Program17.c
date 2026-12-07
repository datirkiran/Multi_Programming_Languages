//////////////////////////////////////////////////////////////////////////////////////////////
// write a program which accept string from user and copy the contents of that string into 
// another string. (Implement strcpy() funtion)
//
// Input: "Marvellous Multi OS"
//         10
// Output: "Marvellous "     
//
// Note: If third Parameter is greater then the size of source string then copy
// whole string into destination.
//////////////////////////////////////////////////////////////////////////////////////////////

#include<stdio.h>

void StrNCpyX(char *src, char *dest, int iCnt)
{
    if(src == NULL || dest == NULL || iCnt <= 0)
    {
        return;
    }
    while((*src !='\0') && (iCnt != 0))
    {
        *dest = *src;
        src++;
        dest++;
        iCnt--;
    }

        *dest = '\0';
}

int main()
{
    char Arr[30] = {'\0'};
    char Brr[30];

    printf("Enter string : \n");
    scanf("%[^'\n']s",Arr);     // Empty string

    StrNCpyX(Arr,Brr,10);

    printf("Copied String : %s\n", Brr);

    return 0;
} 


