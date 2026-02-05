#include <iostream>

using namespace std;


// doesn't work why????????
swapA1(int *left, int *right){
    int *temp;
    temp = left;
    left = right;
    right = temp;
}

swapA2(int *left, int *right){
      int temp;
    temp = *left;
    *left = *right;
    *right = temp;
}

int main()
{
    int x =3,y=4;
     cout << "Before Swapping" << endl;
      cout << "x = " << x <<"," << "y = " << y  << endl;


    cout << "SwapA1 ############# " << endl;
    swapA1(&x,&y);
     cout << "x = " << x <<"," << "y = " << y  << endl;

      cout << "SwapA2 ############# " << endl;
       swapA2(&x,&y);
       cout << "x = " << x <<"," << "y = " << y  << endl;
    return 0;
}

/*
Before Swapping
x = 3,y = 4
SwapA1 #############
x = 3,y = 4
SwapA2 #############
x = 4,y = 3

*/
