//////////////////////////////////////////////////////////////////////////////////////////////
// write a program which accept string from user and copy the contents of that string into 
// another string. (Implement strcpy() funtion)
//
// Input: "Marvellous Multi OS"
// Output: "Marvellous Multi OS"       in Another String
//////////////////////////////////////////////////////////////////////////////////////////////

#include<stdio.h>

void StrCpyX(char *src, char *dest)
{
    if(src == NULL || dest == NULL)
    {
        return;
    }
    while (*src !='\0')
    {
        *dest = *src;
        src++;
        dest++;
    }

        *dest = '\0';
}

int main()
{
    char Arr[30] = {'\0'};
    char Brr[30];

    printf("Enter string : \n");
    scanf("%[^'\n']s",Arr);     // Empty string

    StrCpyX(Arr,Brr);

    printf("Copied String : %s\n", Brr);

    return 0;
}


