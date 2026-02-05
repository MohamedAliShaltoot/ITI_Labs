#include <iostream>

using namespace std;

int main()
{

    int arr1[3][2] = {{1,2},{3,4},{1,2}};
    int arr2[2][1] = {{8}, {5}};
    int arrSum [3][1] = {0};
    for(int i =0;i<3;i++){

        for(int j=0;j<1;j++){
           for(int k=0;k<2;k++){

            arrSum [i][j] += arr1[i][k] * arr2[k][j];
        }

        }
    }

for(int i=0;i<3;i++){
  for(int j=0;j<1;j++){
   cout << arrSum[i][j] << endl;
}
}

    return 0;
}
