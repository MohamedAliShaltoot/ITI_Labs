#include <iostream>

using namespace std;


class Stack
{
    private:
    int* arr;
    int size;
    int tos;
    public:
    Stack()
    {
        tos=0;
        size=5;
        arr=new int[size];

    }
    Stack(int _size)
    {
        tos=0;
        this->size=_size;
        arr=new int[size];

    }


    ~Stack()
    {

        for (int i = 0; i < size; i++)
        {
            arr[i]=-1;
        }
        delete[] arr;

    }

    Stack(const Stack& oldObject)
    {
        tos=oldObject.tos;
        this->size=oldObject.size;
        this->arr=new int[size];
        for (int i = 0; i < tos; i++)
        {
            this->arr[i]=oldObject.arr[i];
        }

    }



    void Push(int value)
    {
        if(!IsFull())
        {
            arr[tos]=value;
            tos++;
        }
        else
        {
            cout<<"the Stack is full"<<endl;
        }
    }
    int Pop()
    {
        int result=-123;
        if(!this->IsEmpty())
        {
            tos--;
            result=arr[tos];
        }
        else
        {
            cout<<"the Stack is empty"<<endl;
        }
        return result;
    }

    int IsFull(){return tos==size;}
    int IsEmpty(){return tos==0;}


    friend void ViewStack(Stack param);



    Stack Reverse()
    {
        Stack result(size);
        result.tos = tos ;

        for (int i = 0; i <tos; i++)
        {
            result.arr[i]=arr[tos-i-1];
        }
        return result;
    }
    //

    //s2=s1
    Stack& operator=(const Stack& right)
    {
        delete[] arr;
        tos=right.tos;
        size=right.size;
        arr=new int[size];
        for (int i = 0; i < tos; i++)
        {
            arr[i]=right.arr[i];
        }
        return *this;
    }

};
void ViewStack(Stack param)
{
    for (int  i = 0; i < param.tos; i++)
    {
        cout<<param.arr[i]<<" ";

    }
    cout << endl ;
}



int main()
{
     Stack s1(10), s2(5);
    s1.Push(1);
    s1.Push(2);
    s1.Push(3);
    s1.Push(4);
    s1.Push(5);
     s2 = s1 ;

    Stack s3=s1.Reverse();
    cout << "s1 = ";
    ViewStack(s1);
     cout << "s2 = s3 -->> ";
    ViewStack(s2);
     cout << "s1 reverse " ;
    ViewStack(s3);


    return 0;
}
