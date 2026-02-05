
#include <iostream>
using namespace std;

int getDaysInMonth(int month, int year) {
    switch(month) {
        case 2:
            return (year % 4 == 0 && (year % 100!= 0 || year % 400 == 0))? 29: 28;
        case 4: case 6: case 9: case 11:
            return 30;
        default:
            return 31;
}
}

int main() {
    int currentday = 3;
    int currentmonth = 11;
    int currentyear = 2025;

    int day, month, year;


    do {
        cout << "plz enter your year from 1973->2023\n";
        cin>> year;
} while (year < 1973 || year> 2023);


    do {
        cout << "plz enter your month 1-12\n";
        cin>> month;
} while (month < 1 || month> 12);


    int maxDay;
    do {
        maxDay = getDaysInMonth(month, year);
        cout << "plz enter your day (1-" << maxDay << ")\n";
        cin>> day;
} while (day < 1 || day> maxDay);


    int ageYear = currentyear - year;
    int ageMonth = currentmonth - month;
    int ageDay = currentday - day;

    if (ageDay < 0) {
        ageMonth--;
        int prevMonth = (currentmonth == 1)? 12: currentmonth - 1;
        int prevYear = (currentmonth == 1)? currentyear - 1: currentyear;
        ageDay += getDaysInMonth(prevMonth, prevYear);
}

    if (ageMonth < 0) {
        ageYear--;
        ageMonth += 12;
}

    cout << "\n you're " << ageYear << "year " << ageMonth << " months and " << ageDay << " days\n";

    return 0;
}


