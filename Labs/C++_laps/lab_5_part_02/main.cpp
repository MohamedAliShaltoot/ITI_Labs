#include <iostream>

using namespace std;

int main()
{
    int size;
    cout<<"Enter size of array: ";
    cin>> size;
    int *ptr = new int[size];

/// Read and write using ptr[i]:
    for(int i=0; i<size; i++){
        cout<<"enter element "<<i<<": ";
        cin>> ptr[i];
    }
    for(int i=0; i<size; i++){
        cout<<"element "<<i<<" is: "<<*(ptr + i)<<endl;
    }

/// Read and write using *(ptr+i):
//    for(int i=0; i<size; i++){
//        cout<<"enter element "<<i<<": ";
//        cin>> ptr[i];
//    }
//    for(int i=0; i<size; i++){
//        cout<<"element "<<i<<" is: "<<*(ptr + i)<<endl;
//    }
    return 0;
}


///2- try dynamic allocation for Array
// of pointers to integers read and write
//// int *arr[3] -> int arr[3][4]

