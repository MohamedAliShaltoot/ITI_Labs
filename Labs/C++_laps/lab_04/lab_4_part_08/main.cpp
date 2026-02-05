#include <iostream>

using namespace std;

//int TryMe(int arr[],int s)
//{
  //   return arr;
//}

int* TryMe(int arr[],int s)
{
     return arr;
}
int main()
{
    int *pointer ;
    int arr[]={4,58,9,7,4};
    pointer =TryMe(arr,5);
    cout<<pointer[0];


    return 0;
}



//6- return [] as return type[not supported][compiler error]
    //and return pointer as a return type
