
#include <iostream>
using namespace std;

int main()
{
    int arr[3][4];
    float columnAvg[4] = {0};


    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 4; j++) {
            cout << "Enter value of arr[" << i << "][" << j << "]: ";
            cin>> arr[i][j];
}
}


    for (int j = 0; j < 4; j++) {
        int sum = 0;
        for (int i = 0; i < 3; i++) {
            sum += arr[i][j];
}
        columnAvg[j] = static_cast<float>(sum) / 3;
}


    cout << "\nAverage of each column:\n";
    for (int j = 0; j < 4; j++) {
        cout << "Column " << j << " average: " << columnAvg[j] << endl;
}

    return 0;
}






//5-2D Array
//array [3][4]
//calculate average of columns



