#include <iostream>
using namespace std;

void swap(int &a, int &b) {
    int temp = a;
    a = b;
    b = temp;
}



int main() {
    int size;


    cout << "Enter the number of elements: ";
    cin>> size;


    int* arr = new int[size];


    cout << "Enter " << size << " integers:\n";
    for (int i = 0; i < size; i++) {
        cin>> arr[i];
}


    for (int i = 1; i < size; i++) {
        int j = i;
        while (j > 0 && arr[j] < arr[j - 1]) {
            swap(arr[j], arr[j - 1]);
            j--;
}
}


    cout << "Sorted array: ";
    for (int i = 0; i < size; i++) {
        cout << arr[i] << " ";
}
    cout << endl;


    delete[] arr;

    return 0;
}
