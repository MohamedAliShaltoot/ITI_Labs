#include <iostream>
#include <cstring>
using namespace std;

class Employee {
    char name[20];
    float salary;
    float oTime;
    int code;

public:
    Employee *pNext;
    Employee *pPrevious;

    Employee() {
        code = 0;
        strcpy(name, "no name");
        salary = oTime = 0;
        pNext = pPrevious = NULL;
}

    Employee(int c, const char *n, float s, float o) {
        code = c;
        strcpy(name, n);
        salary = s;
        oTime = o;
        pNext = pPrevious = NULL;
}

    int getCode() { return code;}

    void printEmployee() {
        cout << "Code: " << code << ", Name: " << name
             << ", Salary: " << salary << ", Overtime: " << oTime << endl;
}
};

class LinkedList {
protected:
    Employee *pStart;
    Employee *pEnd;

public:
    LinkedList() { pStart = pEnd = NULL;}

    void addList(Employee *pItem);
    void insertList(Employee *pItem);
    Employee *searchList(int Code);
    int deleteList(int Code);
    void freeList();
    void displayAll();
    ~LinkedList() { freeList();}
};

void LinkedList::addList(Employee *pItem) {
    if (!pStart) {
        pItem->pNext = NULL;
        pItem->pPrevious = NULL;
        pStart = pEnd = pItem;
} else {
        pEnd->pNext = pItem;
        pItem->pPrevious = pEnd;
        pItem->pNext = NULL;
        pEnd = pItem;
}
}

Employee *LinkedList::searchList(int key) {
    Employee *pItem = pStart;
    while (pItem && pItem->getCode()!= key) {
        pItem = pItem->pNext;
}
    return pItem;
}

void LinkedList::displayAll() {
    Employee *pItem = pStart;
    while (pItem) {
        pItem->printEmployee();
        pItem = pItem->pNext;
}
}

int LinkedList::deleteList(int Code) {
    Employee *pItem = searchList(Code);
    int RetFlag = 1;

    if (!pItem) {
        RetFlag = 0;
} else {
        if (pStart == pEnd) {
            pStart = pEnd = NULL;
} else if (pItem == pStart) {
            pStart = pStart->pNext;
            if (pStart) pStart->pPrevious = NULL;
} else if (pItem == pEnd) {
            pEnd = pEnd->pPrevious;
            if (pEnd) pEnd->pNext = NULL;
} else {
            pItem->pPrevious->pNext = pItem->pNext;
            pItem->pNext->pPrevious = pItem->pPrevious;
}
        delete pItem;
}

    return RetFlag;
}

void LinkedList::freeList() {
    Employee *pItem;
    while (pStart) {
        pItem = pStart;
        pStart = pStart->pNext;
        delete pItem;
}
    pEnd = NULL;
}

int main() {
    LinkedList list;

    Employee* e1 = new Employee(1, "Ahmed", 7000, 2);
    Employee* e2 = new Employee(2, "Sara", 12000, 3);

    list.addList(e1);
    list.addList(e2);

    list.displayAll();

    return 0;
}
