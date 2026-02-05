
#include <iostream>
#include <windows.h>
using namespace std;


void gotoxy(int column, int row) {
    COORD coord;
    coord.X = column;
    coord.Y = row;
    SetConsoleCursorPosition(GetStdHandle(STD_OUTPUT_HANDLE), coord);
}

int main() {
    int size;


    do {
        cout << "plz enter odd size > 1\n";
        cin>> size;
} while (size <= 1 || size % 2 == 0);

    system("cls");

    int row = 1;
    int col = size / 2 + 1;

    for (int i = 1; i <= size * size; i++) {
        gotoxy(col * 4, row);
        cout << i;

        if (i % size!= 0) {
            row--;
            col--;
            if (col < 1) col = size;
            if (row < 1) row = size;
} else {
            row++;
}
}

    return 0;
}

