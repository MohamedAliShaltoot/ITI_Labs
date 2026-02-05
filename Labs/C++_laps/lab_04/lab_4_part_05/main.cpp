#include <iostream>

using namespace std;

int main()
{
    int x =10;
    int *p1=&x; // p1 = 0x10
    int **p2=&p1; // p2 = 0x30


    cout << "value of x from p to p to integer is : " << **p2 << endl;
    return 0;
}









//3- pointer to pointer of integer Write ONLY
