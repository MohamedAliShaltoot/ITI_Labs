
#include <iostream>
using namespace std;

int main() {
    int arr[] = {1, 2, 3, 4, 1, 5, 6, 2, 1, 9, 10};
    int size = sizeof(arr) / sizeof(arr[0]);

    int target;
    cout << "Enter the number to search for: ";
    cin>> target;

    bool found = false;

    for (int i = 0; i < size; i++) {
        if (arr[i] == target) {
            cout << "Found at index: " << i << endl;
            found = true;
            break;
}
}

    if (!found) {
        cout << "Not found in the array." << endl;
}

    return 0;
}


