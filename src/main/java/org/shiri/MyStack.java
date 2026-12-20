// ریحانه شیری / پروژه ماشین حساب در ساختمان داده و الگوریتم ها
package org.shiri;
// Custom Stack class implementation using an array (5 core methods)
// پیاده‌سازی کلاس پشته با آرایه (شامل ۵ متد اصلی)
public class MyStack<T> {
    private Object[] data; // Array to store elements / آرایه برای ذخیره عناصر
    private int top;       // Index of top element / اندیس عنصر بالای پشته
    private int capacity;  // Maximum capacity / حداکثر ظرفیت پشته

    // Constructor to initialize stack
    // سازنده برای مقداردهی اولیه پشته
    public MyStack(int capacity) {
        this.capacity = capacity;
        this.data = new Object[capacity];
        this.top = -1; // -1 means stack is empty / مقدار منفی یک یعنی پشته خالی است
    }

    // Method 1: Check if stack is full
    // متد ۱: بررسی پر بودن پشته
    public boolean isFull() {
        return top == capacity - 1;
    }

    // Method 2: Check if stack is empty
    // متد ۲: بررسی خالی بودن پشته
    public boolean isEmpty() {
        return top == -1;
    }

    // Method 3: Push operation - Add element to top of stack
    // متد ۳: افزودن عنصر به بالای پشته
    public void push(T element) {
        if (isFull()) {
            System.out.println("Error: Stack Overflow! (Stack is full)");
            return;
        }
        top++;
        data[top] = element;
    }

    // Method 4: Pop operation - Remove and return top element
    // متد ۴: حذف و بازگرداندن عنصر بالای پشته
    public T pop() {
        if (isEmpty()) {
            throw new RuntimeException("Error: Stack Underflow! (Stack is empty)");
        }
        T element = (T) data[top];
        top--;
        return element;
    }

    // Method 5: Peek operation - View top element without removing
    // متد ۵: مشاهده عنصر بالای پشته بدون حذف آن
    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return (T) data[top];
    }
}
