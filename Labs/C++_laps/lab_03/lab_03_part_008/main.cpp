
#include <iostream>
using namespace std;

int main() {

    int A[3][3] = {
        {1, 2, 3},
        {4, 5, 6},
        {7, 8, 9}};


    int B[3][2] = {
        {1, 2},
        {3, 4},
        {5, 6}};


    int result[3][2] = {0};


    for (int i = 0; i < 3; ++i) {
        for (int j = 0; j < 2; ++j) {
            for (int k = 0; k < 3; ++k) {
                result[i][j] += A[i][k] * B[k][j];}}}


    cout << "Result:\n";
    for (int i = 0; i < 3; ++i) {
        for (int j = 0; j < 2; ++j) {
            cout << result[i][j] << " ";}
        cout << endl;}

    return 0;
}


