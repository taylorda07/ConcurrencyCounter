/*
 * Project: ConcurrencyCounter
 * Course: CSC450
 * Assignment: Module 7 Portfolio Milestone
 * Description: Demonstrates concurrency using
 * two synchronized counting threads.
 */

#include <iostream>
#include <thread>

// Thread 1: Count upward from 0 to 20
void countUp() {
    std::cout << "\nThread 1: Counting Up\n";

    for (int counter = 0; counter <= 20; ++counter) {
        std::cout << counter << " ";
    }

    std::cout << "\nThread 1 completed.\n";
}

// Thread 2: Count downward from 20 to 0
void countDown() {
    std::cout << "\nThread 2: Counting Down\n";

    for (int counter = 20; counter >= 0; --counter) {
        std::cout << counter << " ";
    }

    std::cout << "\nThread 2 completed.\n";
}

int main() {
    std::cout << "C++ Concurrency Counter Application\n";
    std::cout << "===================================\n";

    // Create and execute the first thread
    std::thread thread1(countUp);

    // Wait for the first thread to finish
    thread1.join();

    // Create and execute the second thread
    std::thread thread2(countDown);

    // Wait for the second thread to finish
    thread2.join();

    std::cout << "\nBoth threads completed successfully.\n";

    return 0;
}
