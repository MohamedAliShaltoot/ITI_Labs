
#include <iostream>
using namespace std;

int main() {
     int SIZE = 100;
    char str[SIZE];
    char ch;
    int i = 0;

    cout << "Enter statement: ";


    while (cin.get(ch) && ch!= '\n' && i < SIZE - 1) {
        str[i] = ch;
        i++;
}

    str[i] = '\0';


    cout << "Reversed: ";
    for (int j = i - 1; j>= 0; j--) {
        cout << str[j];
}

    cout << endl;
    return 0;
}




//8- read string from user
///and then print it reversly

///enter statement
///My name is Ali
//ilA si eman yM

