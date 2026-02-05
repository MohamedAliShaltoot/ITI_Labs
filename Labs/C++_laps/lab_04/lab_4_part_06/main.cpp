
#include <iostream>

using namespace std;
void SwapV(int left,int right)
{
    int tmp;
    tmp=left;
    left=right;
    right=tmp;
}
void SwapA(int* left,int* right)
{
    int tmp;
    tmp=*left;
    *left=*right;
    *right=tmp;
}
int main()
{
    int x=1,y=2;
    cout<<"Before Swaping\n";
    cout<<"x="<<x<<endl;
    cout<<"y="<<y<<endl;
    SwapV(x,y);  //pass VALUES
    SwapA(&x,&y);  //pass Addresses

    cout<<"\nAfter Swaping\n ";
    cout<<"x="<<x<<endl;
    cout<<"y="<<y<<endl;
}




//4- pass by value/address    swap
