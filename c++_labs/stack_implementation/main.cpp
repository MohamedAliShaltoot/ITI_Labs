#include <iostream>

using namespace std;


class Stack {

private:
    int *arr;
    int tos;
    int size;
friend  void ViewStack( Stack newObj)
;
public:

   Stack(){
   tos=0;
   size=5;
   arr=new int[size];
   }

   Stack(int _size){
   tos=0;
   size=_size;
   arr=new int[size];
   }

   ~Stack(){
   delete [] arr;
   }

    void push(int number){
    if(!IsFull()){
        arr[tos]=number;
        tos++;
    } else {
    cout<<"Sorry the stack is full now, try later. \n";
    }

    }

int pop(){
    int num;
    if(!IsEmpty()){
            tos--;
        num=arr[tos];


    } else {
    cout<<"Sorry the stack is empty now, try later. \n";
    }
     return num;

    }

    Stack(const Stack& oldObj){
        this->tos=oldObj.tos;
        this->size=oldObj.size;
        this->arr = new int[size];
        for(int i=0;i<oldObj.tos;i++){
            this->arr[i]=oldObj.arr[i];
        }
    }

Stack Reverse() {
    Stack result(size);
    result.tos = this->tos;

    for(int i = 0; i < this->tos; i++){
        result.arr[i] = this->arr[this->tos - i - 1];
    }

    return result;
}




void printElements(){

for(int i=0;i<tos;i++){
    cout<<"Element num "<<i << " is "<<this->arr[i] << endl;
};
}

int IsFull(){ return tos==size;}
int IsEmpty(){ return tos==0;}



};

// stand alone
void ViewStack(Stack newObj)
//void ViewStack(const Stack &newObj)

{
cout<<"ViewStack " ;
for(int i=0;i<newObj.tos;i++){
    cout<<"Element num "<<i << " is "<<newObj.arr[i] << endl;
};
}
int main()
{
    Stack s(6),s1;
    int temp;

    for(int i=0;i<6;i++){
      cout<<"Enter element " <<i<<" :";
      cin>>temp;
      s.push(temp);
    }

   // cout<<"Enter element";
   // s.push(1);
   // s.push(2);
   // s.push(3);
   // s.push(4);
   // s.push(5);
   // s.push(6);
    s.printElements();
    cout<<"first pop :";
  // cout<< s.pop();
    cout << "#################" << endl;
   // s.pop();
cout << "#################" << endl;
s.printElements();
// s.pop();
   // s.pop();
   // s.pop();
   // s.pop();
    //cout << "Hello world!" << endl;
    cout << "#################" << endl;
    ViewStack(s);
    cout << "#################" << endl;
    cout << "Starting reverse stack" << endl;
    s1=s.Reverse();
cout << "#################" << endl;
cout << "S1 values are :" << endl;
   s1.printElements();
 // s.printElements();
    return 0;
}

/*
Enter element 0 :1
Enter element 1 :23
Enter element 2 :4
Enter element 3 :5
Enter element 4 :6
Enter element 5 :7
Element num 0 is 1
Element num 1 is 23
Element num 2 is 4
Element num 3 is 5
Element num 4 is 6
Element num 5 is 7
first pop :#################
#################
Element num 0 is 1
Element num 1 is 23
Element num 2 is 4
Element num 3 is 5
Element num 4 is 6
Element num 5 is 7
#################
ViewStack Element num 0 is 1
Element num 1 is 23
Element num 2 is 4
Element num 3 is 5
Element num 4 is 6
Element num 5 is 7
#################
Starting reverse stack
#################
S1 values are :
Element num 0 is 7477704
Element num 1 is 7471296
Element num 2 is 4
Element num 3 is 5
Element num 4 is 6
Element num 5 is 201330558
*/
