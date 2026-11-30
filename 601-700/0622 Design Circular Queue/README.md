---
comments: true
difficulty: Medium
edit_url: https://github.com/Yash08official/LeetCode-Historical-Solutions/tree/main/601-700/0622 Design Circular Queue/README.md
tags:
  - Array
  - Linked List
  - Design
  - Queue
---

<!-- problem:start -->

# [622. Design Circular Queue](https://leetcode.com/problems/design-circular-queue)

[![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-ffc01e?style=for-the-badge)](https://leetcode.com/problems/design-circular-queue)
[![Language: Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge)](./622design-circular-queue.java)

## Description

<!-- description:start -->

Design your implementation of the circular queue. The circular queue is a linear data structure in which the operations are performed based on FIFO (First In First Out) principle, and the last position is connected back to the first position to make a circle. It is also called "Ring Buffer".

One of the benefits of the circular queue is that we can make use of the spaces in front of the queue. In a normal queue, once the queue becomes full, we cannot insert the next element even if there is a space in front of the queue. But using the circular queue, we can use the space to store new values.

Implement the `MyCircularQueue` class:


	- `MyCircularQueue(k)` Initializes the object with the size of the queue to be `k`.
	- `int Front()` Gets the front item from the queue. If the queue is empty, return `-1`.
	- `int Rear()` Gets the last item from the queue. If the queue is empty, return `-1`.
	- `boolean enQueue(int value)` Inserts an element into the circular queue. Return `true` if the operation is successful.
	- `boolean deQueue()` Deletes an element from the circular queue. Return `true` if the operation is successful.
	- `boolean isEmpty()` Checks whether the circular queue is empty or not.
	- `boolean isFull()` Checks whether the circular queue is full or not.


You must solve the problem without using the built-in queue data structure in your programming language. 

 
Example 1:


Input
["MyCircularQueue", "enQueue", "enQueue", "enQueue", "enQueue", "Rear", "isFull", "deQueue", "enQueue", "Rear"]
[[3], [1], [2], [3], [4], [], [], [], [4], []]
Output
[null, true, true, true, false, 3, true, true, true, 4]

Explanation
MyCircularQueue myCircularQueue = new MyCircularQueue(3);
myCircularQueue.enQueue(1); // return True
myCircularQueue.enQueue(2); // return True
myCircularQueue.enQueue(3); // return True
myCircularQueue.enQueue(4); // return False
myCircularQueue.Rear();     // return 3
myCircularQueue.isFull();   // return True
myCircularQueue.deQueue();  // return True
myCircularQueue.enQueue(4); // return True
myCircularQueue.Rear();     // return 4


 
Constraints:


	- `1 <= k <= 1000`
	- `0 <= value <= 1000`
	- At most `3000` calls will be made to `enQueue`, `deQueue`, `Front`, `Rear`, `isEmpty`, and `isFull`.

<!-- description:end -->

## Solutions

### Java

```java
class MyCircularQueue {
    private int[] q;
    private int front;
    private int size;
    private int capacity;

    public MyCircularQueue(int k) {
        q = new int[k];
        capacity = k;
    }

    public boolean enQueue(int value) {
        if (isFull()) {
            return false;
        }
        int idx = (front + size) % capacity;
        q[idx] = value;
        ++size;
        return true;
    }

    public boolean deQueue() {
        if (isEmpty()) {
            return false;
        }
        front = (front + 1) % capacity;
        --size;
        return true;
    }

    public int Front() {
        if (isEmpty()) {
            return -1;
        }
        return q[front];
    }

    public int Rear() {
        if (isEmpty()) {
            return -1;
        }
        int idx = (front + size - 1) % capacity;
        return q[idx];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */
```

**Complexity Analysis:**

- **Time Complexity:** O(1) per operation
- **Space Complexity:** O(k) circular buffer

<!-- problem:end -->
