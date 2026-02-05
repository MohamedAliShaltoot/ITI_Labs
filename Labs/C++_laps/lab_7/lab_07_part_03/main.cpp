#include <iostream>
using namespace std;

class ShiftedQueue {
private:
    int* arr;
    int front; // first
    int rear; // end
    int size;
    int capacity;

public:
    ShiftedQueue(int _capacity) {
        capacity = _capacity;
        front = 0;
        rear = -1;
        size = 0;
        arr = new int[_capacity];
    }

    ~ShiftedQueue() {
        delete[] arr;
    }

    int isEmpty() {
        return size == 0;
    }

    int isFull() {
        return size == capacity;
    }

    void enqueue(int data) {
        if (isFull()) {
            cout << "Sorry we can't add " << data << " Queue is full. Can't add more elements." << endl;
            return;
        }
        if (rear == capacity - 1) {

            for (int i = 0; i < size; i++) {
                arr[i] = arr[front + i];
            }
            front = 0;
            rear = size - 1;
        }
        arr[++rear] = data;
        size++;
        cout << "Enqueued " << data << ": front = " << front << ", rear = " << rear << ", size = " << size << endl;
    }

    int dequeue() {
        if (isEmpty()) {
            cout << "Queue is empty. Can't remove elements." << endl;
            return -1;
        }
        int data = arr[front];
        for (int i = 0; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }
        rear--;
        size--;
        cout << "Dequeued " << data << ": front = " << front << ", rear = " << rear << ", size = " << size << endl;
        return data;
    }

    void printQueue() {
        if (isEmpty()) {
            cout << "Queue is empty." << endl;
            return;
        }
        for (int i = 0; i <= rear; i++) {
            cout << arr[i] << " ";
        }
        cout << endl;
    }
};

int main() {
    ShiftedQueue q(5);
    q.enqueue(1); // front = 0      rear = 0         size = 1
    q.enqueue(2); // front = 0,         rear = 1,    size = 2
    q.enqueue(3); // front = 0,   rear = 2,   size = 3
    q.enqueue(4); // front = 0,   rear = 3,  size = 4
    q.enqueue(5); // front = 0,   rear = 4,  size = 5
    q.printQueue(); // Output: 1 2 3 4 5
    q.dequeue(); // front = 0,   rear = 3,   size = 4
    q.printQueue(); // Output: 2 3 4 5
    q.dequeue(); // front = 0,   rear = 2,   size = 3
    q.printQueue(); // Output: 3 4 5
    q.enqueue(6); // front = 0,   rear = 3,   size = 4
    q.printQueue(); // Output: 3 4 5 6
    return 0;
}

