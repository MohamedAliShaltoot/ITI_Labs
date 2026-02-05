#include <iostream>
#include <string.h>
using namespace std;
struct Employee
{
    int id;
    char name[12];
    int age;
};
int main()
{
    Employee e1;

    Employee *empPtr;

    empPtr=&e1;


    empPtr->id=5;


    strcpy(empPtr->name," Mohamed_Ali");

    empPtr->age=23;

    cout<<"Employee name is :";
    cout<<e1.name << endl;

    cout<<"Employee id is :";
     cout<<e1.id << endl;

     cout<<"Employee age is :";
      cout<<e1.age << endl;


    return 0;
}



//7- pointer to struct of employee   ->




//7- pointer to struct of employee   ->
