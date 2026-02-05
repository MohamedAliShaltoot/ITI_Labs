#include <iostream>
#include <string.h>
using namespace std;

int main()
{
    char fname[15]="Mohamed";
    char lname[15]="Ali";
    char fullName[30];

    strcpy(fullName,fname);
    strcat(fullName," ");
    strcat(fullName,lname);
    cout<<fullName;
    return 0;
}

//8- fname, lname -> fullname
