#include <iostream>
#include <cstring>
using namespace std;

class Employee {
    public :
    int id;
    char name[10];
};


Employee BSearch(Employee* employees , int goal , int size){
    int low=0,high=size-1;
    int med =(low+high)/2;
Employee emp;
//emp.id=-1;
    while(low<=high){
        if(goal == employees[med].id){
         return employees[med];
        } else {
           if(goal > employees[med].id){
        low=med+1;
        med =(low+high)/2;

        } else {
            high=med-1;
            med =(low+high)/2;
        }
        }
    }
    return emp;
}
int main() {

    int size = 6;
    Employee employees[size];

    employees[0].id = 101;
    strcpy(employees[0].name, "Ali");

    employees[1].id = 102;
    strcpy(employees[1].name, "Sara");

    employees[2].id = 103;
    strcpy(employees[2].name, "Omar");

    employees[3].id = 104;
    strcpy(employees[3].name, "Laila");

    employees[4].id = 105;
    strcpy(employees[4].name, "Mohamed");

    employees[5].id = 106;
    strcpy(employees[5].name, "Hema");

   Employee res = BSearch( employees, employees[4].id  , size);

   cout <<"Name"<< "\t" <<"ID \t" << "Found / Not" <<  "\n"  ;
   cout <<"---------------------------- \n";
   if(res.id>0 ){
       cout <<res.name << "\t" <<res.id << "\t"<< " Found \n \n";
   } else {
       cout <<res.name << "\t" <<res.id << "\t" << "Not found \n \n";
   }


    return 0;
}
