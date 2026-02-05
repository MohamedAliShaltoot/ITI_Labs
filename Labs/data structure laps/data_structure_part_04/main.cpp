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

    char *getName()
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
    LinkedList()
    {
        pStart = pEnd = NULL;
    }

    void setStart(Employee *p) { pStart = p; }
    Employee *getStart() { return pStart; }
    void setEnd(Employee *p) { pEnd = p; }
    Employee *getEnd() { return pEnd; }
    void addList(Employee *pItem)
    {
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

    void Insert(Employee *pItem, int position)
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

    Employee *SearchList(int code)
    {
        Employee *pCurr = pStart;
        while (pCurr)
        {
            if (pCurr->getCode() == code)
            {
                return pCurr;
            }
            pCurr = pCurr->pNext;
        }
        return NULL;
    }

    Employee *DeleteList(){
        Employee *pCurr = pStart;

        if(pCurr){
            if(pStart == pEnd){
                pStart = pEnd = NULL;
            }else {
                pStart = pStart->pNext;
                pCurr = pCurr->pNext;
                pStart->pPrevious->pNext = NULL;
                pStart->pPrevious = NULL;

            }
        }
        return pCurr;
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

class Stack : private LinkedList
{
    public:
    Stack() : LinkedList() {}
    ~Stack() {}
    void push(Employee *pItem)
    {
        addList(pItem);
    }

    Employee* pop(){
        Employee *pCurr = pEnd;

        if(pCurr){
            if(pStart == pEnd){
                pStart = pEnd = NULL;
            }else {
                pEnd = pEnd->pPrevious;
                pCurr = pCurr->pPrevious;
                pEnd->pNext->pPrevious = NULL;
                pEnd->pNext = NULL;

            }
        }
        return pCurr;
    }

    Employee*SearchStack (int code){
        return SearchList(code);
    }

    Employee *DeleteStack(){
        return DeleteList();
    }

    Employee *DisplayStack(){
        return DisplayAll();
    }


};

int main()
{
    Stack s;
    //(int c, char *n, float s, float o)
    Employee emp1(101, (char *)"mohamed", 1000, 10);
    Employee emp2(102, (char *)"ahmed", 6000, 1);
    Employee emp3(103, (char *)"ali", 6700, 2);

    s.push(&emp1);
    s.push(&emp2);
    s.push(&emp3);
    cout << "Displaying all employees in stack:" << endl;
    s.DisplayStack();
    cout << "Popping an employee from stack:" << endl;
    s.pop();
    cout<<endl;
    cout << "Displaying all employees in stack after pop:" << endl;
    s.DisplayStack();

    return 0;
}
