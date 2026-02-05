#include <iostream>

using namespace std;

class Stack
{
    private:
    int *arr;
    int tos;
    int size;

    static int counter;
    public:

    static int GetCounter()
    {
        return counter;
    }
    //
    Stack()
    {
        counter++;
        tos=0;
        size=5;
        arr=new int[size];
        cout<<"Default Constructor called";
    }
    Stack(int _size)
    {

        counter++;

        tos=0;
        size=_size;
        arr=new int[size];
        cout<<"Parameter Constructor called \n";
    }
    ~Stack()
    {

        counter--;

        for (int i = 0; i < size; i++)
        {
            arr[i]=-1;
        }

        delete[] arr;
        cout<<" \nDestructor called \n";
    }


    void Push(int value)
    {

        if (!this->IsFull())
        {
            arr[tos]=value;
            tos++;
        }
        else
        {
            cout<<"FULL !!!\n";
        }
    }

    int Pop()
    {
        int result=-1234;

        if (!IsEmpty())
        {
            tos--;
            result=arr[tos];

        }
        else
        {
            cout<<"EMPTY!!!\n";

        }
        return result;
    }

    int IsFull(){return tos==size;}
    int IsEmpty(){return tos==0;}

    friend void ViewStack(Stack param);

};
//Standalone fn to view Stack content
void ViewStack(Stack param)
{
    for (int i = 0; i < param.tos;  i++)
    {
        cout<<param.arr[i]<<",";
    }
}

//initialization for any class variable even if it is private
int Stack::counter=0;
//
int main()
{
    Stack s1(10);
    s1.Push(6);
    s1.Push(2);
    s1.Push(1);
    s1.Push(8);
    s1.Push(7);
    s1.Push(9);




ViewStack(s1); //runs successfully
ViewStack(s1); //fail print rubbish numbers



}

