
#include <iostream>
using namespace std;


double add(double a, double b) {
    return a + b;
}

double sub(double a, double b) {
    return a - b;
}

double mul(double a, double b) {
    return a * b;
}

double divide(double a, double b) {
    if (b == 0) {
        cout << "Can't divide on 0" << endl;
        return 0;
}
    return a / b;
}

int main() {
    double num1, num2, result;
    char op;
    char cont;

    do {
        cout << "plz enter #1\n";
        cin>> num1;

        cout << "plz enter #2\n";
        cin>> num2;

        bool validOp = false;
        do {
            cout << "plz enter operator ( +, -, *, /)\n";
            cin>> op;

            if (op == '+' || op == '-' || op == '*' || op == '/') {
                validOp = true;
} else {
                cout << "Invalid operator! Please enter a valid operator.\n";
}
} while (!validOp);

        switch(op) {
            case '+':
                result = add(num1, num2);
                break;
            case '-':
                result = sub(num1, num2);
                break;
            case '*':
                result = mul(num1, num2);
                break;
            case '/':
                result = divide(num1, num2);
                break;
            default:
                cout << "Invalid Operator" << endl;
                continue;
}

        cout << "\n" << num1 << op << num2 << "=" << result << endl;

        cout << "\nContinue? y or n\n";
        cin>> cont;

} while (cont == 'y' || cont == 'Y');

    cout << "\n program end\n";
    return 0;
}







