#include <iostream>

using namespace std;

int main()
{
    int arr[5]={1,2,3,4,5};
    int *ptr;
    ptr =arr;
    *(ptr+0)=10;
    *(ptr+1)=20;
    *(ptr+2)=30;
    *(ptr+3)=40;
    *(ptr+4)=50;
    cout<<*(ptr+0);



    return 0;
}
