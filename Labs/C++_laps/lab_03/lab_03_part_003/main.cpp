
#include <iostream>
using namespace std;

int main() {
    int arr[] = {7, 3, 5, 6, 8, -1, -11, 33, 99};
    int size = sizeof(arr) / sizeof(arr[0]);


    for (int i = 0; i < size - 1; i++) {
        for (int j = 0; j < size - 1 - i; j++) {
            if (arr[j]> arr[j + 1]) {

                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
}
}
}


    cout << "Sorted array: ";
    for (int i = 0; i < size; i++) {
        cout << arr[i] << " ";
}

    return 0;
}

