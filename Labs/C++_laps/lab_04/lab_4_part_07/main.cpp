#include <iostream>

using namespace std;

void passByArray(int arr[] , int size){
    for(int i=0;i<size;i++){
        cout<< "arr[" << i<< "] : " << arr[i] << endl ;
    }
}
void passByPointer(int *p ,  int size){

    for(int i=0;i<size;i++){
        cout<< "pinter[" << i<< "] : " << p[i] << endl;
    }
}
int main()
{
    int arr[5] = {51,62,387,4,5};
    passByArray(arr,5);
    cout<<"################# \n";
    passByPointer(arr,5);

    return 0;
}



//5- pass array as input param []   ,pass pointer
