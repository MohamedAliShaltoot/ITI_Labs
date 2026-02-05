#include <iostream>
#include <cstring>
using namespace std;

class Employee {
public:
    int id;
    char name[50];
    double salary;
};

void printEmployees(Employee employees[], int size) {
    cout << "ID\tName\tSalary\n";
    for (int i = 0; i < size; i++) {
        cout << employees[i].id << "\t" << employees[i].name << "\t" << employees[i].salary << endl;
}
    cout << "----------------------\n";
}

void sortByID(Employee employees[], int size) {
    for (int i = 1; i < size; i++) {
        Employee key = employees[i];
        int j = i - 1;
        while (j>= 0 && employees[j].id > key.id) {
            employees[j + 1] = employees[j];
            j--;
}
        employees[j + 1] = key;
}
}

void sortBySalary(Employee employees[], int size) {
    for (int i = 1; i < size; i++) {
        Employee key = employees[i];
        int j = i - 1;
        while (j>= 0 && employees[j].salary> key.salary) {
            employees[j + 1] = employees[j];
            j--;
}
        employees[j + 1] = key;
}
}

int main() {
     int size = 4;
    Employee employees[size];


    employees[0].id = 103;
    strcpy(employees[0].name, "Ali");
    employees[0].salary = 5000;

    employees[1].id = 101;
    strcpy(employees[1].name, "Sara");
    employees[1].salary = 7000;

    employees[2].id = 105;
    strcpy(employees[2].name, "Omar");
    employees[2].salary = 4500;

    employees[3].id = 102;
    strcpy(employees[3].name, "Laila");
    employees[3].salary = 6000;

    cout << "Before sorting\n";
    printEmployees(employees, size);

    sortByID(employees, size);
    cout << "After sorting according to ID:\n";
    printEmployees(employees, size);

    sortBySalary(employees, size);
    cout << "After sorting according to Salary:\n";
    printEmployees(employees, size);

    return 0;
}
