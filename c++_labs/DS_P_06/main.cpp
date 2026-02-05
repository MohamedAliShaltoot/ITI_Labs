#include <iostream>
#include <cstring>
using namespace std;

class Employee
{
    char name[20];
    float salary;
    float oTime;
    int code;

public:
    Employee *pNext;
    Employee *pPrevious;
    Employee()
    {
        code = 0;
        strcpy(name, "no name");
        salary = oTime = 0;
        pNext = NULL;
        pPrevious = NULL;
    }
    Employee(int c, char *n, float s, float o)
    {
        code = c;
        strcpy(name, n);
        salary = s;
        oTime = o;
        pNext = NULL;
        pPrevious = NULL;
    }
        void setCode(int c)
    {
        code = c;
    }

    int getCode()
    {
        return code;
    }

    void setName(char *n)
    {
        strcpy(name, n);
    }

    char* getName()
    {
        return name;
    }

    void setSalary(float s)
    {
        salary = s;
    }

    float getSalary()
    {
        return salary;
    }

    void setOTime(float o)
    {
        oTime = o;
    }

    float getOTime()
    {
        return oTime;
    }

    void printEmployee()

    {
        cout << "Employee Code: " << code << endl;
        cout << "Employee Name: " << name << endl;

    }
};

class LinkedList
{
protected:
    Employee *pStart;
    Employee *pEnd;

public:
    LinkedList() {
         pStart = pEnd = NULL;
         }

    void setStart(Employee *p) { pStart = p; }
    Employee *getStart() { return pStart; }
    void setEnd(Employee *p) { pEnd = p; }
    Employee *getEnd() { return pEnd; }
    void addList(Employee *pItem){
        if (!pStart)

        {
            pItem->pNext = NULL;
            pItem->pPrevious = NULL;
            pStart = pEnd = pItem;
        }
        else
        {

            pEnd->pNext = pItem;
            pItem->pPrevious = pEnd;
            pItem->pNext = NULL;
            pEnd = pItem;
        }
    }




    void Insert(Employee *pItem,int position)
    {

        Employee *pPre = pStart;
        Employee *pPost = pStart->pNext;
        for (int i = 1; i < position; i++)
        {
            pPre = pPre->pNext;
            pPost = pPost->pNext;
        }
            pPre->pNext = pItem;
            pItem->pPrevious = pPre;
            pItem->pNext = pPost;
            pPost->pPrevious = pItem;


    }

    Employee *DisplayAll()
    {
        Employee *pCurr = pStart;
        while (pCurr)
        {
            pCurr->printEmployee();
            cout << "------------------" << endl;
            pCurr = pCurr->pNext;
        }
        return NULL;
    }
};


int main (){

    LinkedList list;
    // (int c, char *n, float s, float o)
    Employee e1(1,(char*) "shahd", 2000, 10);
    Employee e2(2, (char*) "mohamed", 10000, 1);
    Employee e3(3, (char*) "ali", 1000, 3);
    Employee e4(4, (char*) "amr", 9000, 5);
    Employee e5(5, (char*) "Youssef", 5000, 4);
    Employee e6(6, (char*) "nader", 100, 8);
    Employee empInserted(0, (char*) "hamed", 11000, 37);


    list.addList(&e1);
    list.addList(&e2);
    list.addList(&e3);
    list.addList(&e4);
    list.addList(&e5);
    list.addList(&e6);



    list.Insert(&empInserted,3);

    list.DisplayAll();



    return 0;
}
