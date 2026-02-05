

#include <iostream>
using namespace std;

int main() {
    int arr[9] = {7, 3, 5, 6, 8, -1, -11, 33, 99};
    int size = sizeof(arr) / sizeof(arr[0]);

    int min = arr[0];
    int max = arr[0];

    for (int i = 1; i < size; i++) {
        if (arr[i] < min) {
            min = arr[i];
}
        if (arr[i]> max) {
            max = arr[i];
}
}

    cout << "Minimum value: " << min << endl;
    cout << "Maximum value: " << max << endl;

    return 0;
}




//1D Array
//1-Array min  and max value  |7|3|5|6|8|-1|-11|33|99| no built in fn
//2-Array sort    same array            |-11|-1|3|5|6||||||no built in fn
//3-search on array and return index
// |1|2|3|4|1|5|6|2|1|9|10|
