#include <iostream>
#include <cstring>
using namespace std;

class Employee {
private:
    int Code;
    char name[20];

public:
    Employee *pRight;
    Employee *pLeft;

    Employee() {
        Code = 0;
        pRight = pLeft = NULL;
        strcpy(name, "undefined");
    }

    void setCode(int c) { Code = c; }
    void setName(const char *n) { strncpy(name, n, 19); name[19] = '\0'; }
    int getCode() const { return Code; }
    const char* getName() const { return name; }
};


class BinaryTree {
private:
    Employee *pParent;


    Employee* insert(Employee *root, Employee *data) {
        if (root == NULL) return data;

        if (data->getCode() < root->getCode())
            root->pLeft = insert(root->pLeft, data);

        else if (data->getCode() > root->getCode())
            root->pRight = insert(root->pRight, data);

        else
            cout << "Warning: Employee code already exists. Insertion skipped.\n";

        return root;
    }


    Employee* deleteT(Employee *root, int key) {
        if (root == NULL) return NULL;

        if (key < root->getCode()) {
            root->pLeft = deleteT(root->pLeft, key);
        }
        else if (key > root->getCode()) {
            root->pRight = deleteT(root->pRight, key);
        }
        else {
            if (root->pLeft == NULL) {
                Employee *temp = root->pRight;
                delete root;
                return temp;
            }
            else if (root->pRight == NULL) {
                Employee *temp = root->pLeft;
                delete root;
                return temp;
            }

            Employee *temp = root->pRight;
            while (temp->pLeft != NULL)
                temp = temp->pLeft;

            root->setCode(temp->getCode());
            root->setName(temp->getName());

            root->pRight = deleteT(root->pRight, temp->getCode());
        }

        return root;
    }


    void inOrder(Employee *root) {
        if (!root) return;
        inOrder(root->pLeft);
        cout << root->getCode() << " - " << root->getName() << endl;
        inOrder(root->pRight);
    }


    void printSimpleTree(Employee *root, string prefix, bool isLeft) {
        if (root == NULL) return;

        cout << prefix;
        cout << (isLeft ? "|-- LEFT:  " : "`-- RIGHT: ");
        cout << root->getCode() << " (" << root->getName() << ")\n";

        if (root->pLeft != NULL || root->pRight != NULL) {
            if (root->pLeft != NULL)
                printSimpleTree(root->pLeft, prefix + (isLeft ? "|        " : "         "), true);
            else {
                cout << prefix + (isLeft ? "|        " : "         ") << "|-- LEFT:  (empty)\n";
            }

            if (root->pRight != NULL)
                printSimpleTree(root->pRight, prefix + (isLeft ? "|        " : "         "), false);
            else {
                cout << prefix + (isLeft ? "|        " : "         ") << "`-- RIGHT: (empty)\n";
            }
        }
    }

    int height(Employee* node) {
        if (node == NULL) return -1;
        int leftH = height(node->pLeft);
        int rightH = height(node->pRight);
        return 1 + max(leftH, rightH);
    }


    int countLeaves(Employee* node) {
        if (node == NULL) return 0;

        if (node->pLeft == NULL && node->pRight == NULL)
            return 1;

        return countLeaves(node->pLeft) + countLeaves(node->pRight);
    }


    void printLeaves(Employee* node) {
        if (node == NULL) return;

        if (node->pLeft == NULL && node->pRight == NULL) {
            cout << node->getCode() << " - " << node->getName() << endl;
            return;
        }

        printLeaves(node->pLeft);
        printLeaves(node->pRight);
    }

public:
    BinaryTree() { pParent = NULL; }

    void insertNode(Employee *data) {
        pParent = insert(pParent, data);
    }

    void deleteNode(int key) {
        pParent = deleteT(pParent, key);
    }

    Employee* searchTree(int code) {
        Employee *root = pParent;
        while (root && root->getCode() != code) {
            if (code < root->getCode()) root = root->pLeft;
            else root = root->pRight;
        }
        return root;
    }

    bool isEmpty() { return pParent == NULL; }

    void inOrderTraverse() {
        cout << "\n--- InOrder Traversal ---\n";
        inOrder(pParent);
    }

    void printTreeStructure() {
        cout << "\n=========== Tree Structure ===========\n";
        if (pParent == NULL) {
            cout << "(Empty tree)\n";
        } else {
            cout << "ROOT: " << pParent->getCode() << " (" << pParent->getName() << ")\n";
            if (pParent->pLeft != NULL || pParent->pRight != NULL) {
                if (pParent->pLeft != NULL)
                    printSimpleTree(pParent->pLeft, "", true);
                else
                    cout << "|-- LEFT:  (empty)\n";

                if (pParent->pRight != NULL)
                    printSimpleTree(pParent->pRight, "", false);
                else
                    cout << "`-- RIGHT: (empty)\n";
            }
        }
        cout << "======================================\n";
    }

    int getHeight() {
        return height(pParent);
    }

    int getLeavesCount() {
        return countLeaves(pParent);
    }

    void displayLeaves() {
        cout << "\n--- Leaf Nodes (Leaves) ---\n";
        if (pParent == NULL) {
            cout << "Tree is empty.\n";
            return;
        }

        int count = countLeaves(pParent);
        if (count == 0) {
            cout << "No leaves found.\n";
        } else {
            cout << "Total number of leaves: " << count << "\n\n";
            printLeaves(pParent);
        }
    }
};


int safeIntInput(const string &msg) {
    int x;
    while (true) {
        cout << msg;
        if (cin >> x) return x;
        cout << "Invalid input. Please enter a number.\n";
        cin.clear();
        cin.ignore(1000, '\n');
    }
}


int main() {
    BinaryTree tree;

    while (true) {
        int choice;
        cout << "\n========== MENU ==========\n";
        cout << "1) Add Employee\n";
        cout << "2) Search For Employee\n";
        cout << "3) Delete Employee\n";
        cout << "4) Print InOrder Traversal\n";
        cout << "5) Print Tree Structure\n";
        cout << "6) Print Tree Height\n";
        cout << "7) Count and Display Leaves\n";
        cout << "8) Exit\n";
        cout << "Your choice: ";

        cin >> choice;

        if (!cin) {
            cin.clear();
            cin.ignore(1000, '\n');
            continue;
        }

        if (choice == 1) {
            Employee *emp = new Employee();

            int code = safeIntInput("Enter employee code: ");
            emp->setCode(code);

            cout << "Enter employee name: ";
            char name[20];
            cin >> name;
            emp->setName(name);

            tree.insertNode(emp);
            cout << "Employee added successfully!\n";
        }

        else if (choice == 2) {
            int c = safeIntInput("Enter code to search: ");
            Employee *e = tree.searchTree(c);
            if (e)
                cout << "Employee found: " << e->getName() << endl;
            else
                cout << "Employee not found.\n";
        }

        else if (choice == 3) {
            int c = safeIntInput("Enter code to delete: ");
            if (tree.searchTree(c)) {
                tree.deleteNode(c);
                cout << "Employee deleted successfully.\n";
            } else {
                cout << "Employee not found.\n";
            }
        }

        else if (choice == 4) {
            if (tree.isEmpty())
                cout << "There are no employees to display.\n";
            else
                tree.inOrderTraverse();
        }

        else if (choice == 5) {
            if (tree.isEmpty())
                cout << "There are no employees to display.\n";
            else
                tree.printTreeStructure();
        }

        else if (choice == 6) {
            cout << "Tree Height = " << tree.getHeight() << endl;
        }

        else if (choice == 7) {
            if (tree.isEmpty())
                cout << "There are no employees to display.\n";
            else
                tree.displayLeaves();
        }

        else if (choice == 8) {
            cout << "Exiting program...\n";
            break;
        }

        else {
            cout << "Invalid choice. Try again.\n";
        }
    }

    return 0;
}
