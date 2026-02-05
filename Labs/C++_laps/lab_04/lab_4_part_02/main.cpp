#include <iostream>

using namespace std;

int main()
{
     int arr[5]={1,2,3,4,5};
    int *ptr;
    ptr =arr;


    *ptr=10;
    ptr++;
    *ptr=20;
    ptr++;
    *ptr=30;
    ptr++;
    *ptr=40;
    ptr++;
    *ptr=50;
    ptr++;

    ptr=arr;
    cout<<*ptr << endl;
    ptr++;
    cout<<*ptr << endl;
    ptr++;
    cout<<*ptr << endl;
    ptr++;
    cout<<*ptr << endl;
    ptr++;
    cout<<*ptr << endl;
    ptr++;

    ptr=arr;

    return 0;
}










//2- pointer to array  read and write   3 ways
// way 1
