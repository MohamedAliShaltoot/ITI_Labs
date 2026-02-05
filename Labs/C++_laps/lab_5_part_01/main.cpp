#include <iostream>

using namespace std;

int main()
{
     cout<<"Way 1 ###################### \n ";
     int size;
      cout<<"Enter array size : ";
  cin>> size;

    int *ptr=new int [size];

 for (int i = 0; i < size; i++)
    {
       *(ptr+i)=10 *(i+1);
    }

    cout<<"Printing values of Way 1  \n ";
    for (int i = 0; i < size; i++)
    {
      cout << "*(ptr+" << i <<")" << "="<< *(ptr+i) << endl;
    }

 //cout<< endl;



   cout<<"Way 2 ###################### \n ";

    for (int i = 0; i < size; i++)
    {
        ptr[i]=10 *(i+1) ;
    }

 //cout<< endl;

     cout<<"Printing values of Way 2  \n ";
    for (int i = 0; i < size; i++)
    {
      cout<< "*ptr[" << i <<"]" << "="<<  ptr[i] << endl;
    }
    return 0;
}


///1- try dynamic allocation
// for pointer to integer read and write  2ways
