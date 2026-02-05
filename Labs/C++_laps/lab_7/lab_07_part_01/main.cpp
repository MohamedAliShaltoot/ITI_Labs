

#include <iostream>
using namespace std;

class CircularQueue {
private:
    int* arr;
    int front; // first
    int rear; // end
    int size;
    int capacity;

public:
    CircularQueue(int _capacity) {
        capacity = _capacity;
        front = 0;
        rear = -1;
        size = 0;
        arr = new int[_capacity];
    }

    ~CircularQueue() {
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
            cout << "Sorry we can't add " << data <<  " Queue is full. Can't add more elements." << endl;
            return;
        }
        rear = (rear + 1) % capacity;
        arr[rear] = data;
        size++;

    }

    void shift(int positions) {
        if (isEmpty()) {
            cout << "Queue is empty. Can't shift elements." << endl;
            return;
        }
        front = (front + positions) % capacity;
        size -= positions;
    }

    int dequeue() {
        if (isEmpty()) {
            cout << "Queue is empty. Can't remove elements." << endl;
            return -1;
        }
        int data = arr[front];
        front = (front + 1) % capacity;
        size--;
        return data;
    }

    void printQueue() {
        if (isEmpty()) {
            cout << "Queue is empty." << endl;
            return;
        }
        int i = front;
        for (int j = 0; j < size; j++) {
            cout << arr[i] << " ";
            i = (i + 1) % capacity;
        }
        cout << endl;
    }
};

int main() {
    CircularQueue q(5);
    q.enqueue(1);
    q.enqueue(2);
    q.enqueue(3);
    q.enqueue(4);
    q.enqueue(5);


    q.printQueue();  // Output: 1 2 3 4 5

    q.enqueue(5); // error message


    q.shift(2);
    q.printQueue();  // Output: 3 4 5


    q.dequeue();
    q.printQueue();  // Output: 4 5

    q.enqueue(6);
    q.printQueue();  // Output: 4 5 6

    return 0;
}



























