#include <iostream>

using namespace std;

int main()
{
    int x=10; // read

    int *pointer; // pointer to integer
    pointer = &x;


    cout << "value of x by access it from pointer is " << *pointer << endl;
    // write
    return 0;
}


//1- pointer to integer  read & write
