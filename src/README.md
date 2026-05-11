# Thread-Safe Array in Java

This repository contains a simple, educational implementation of a **Thread-Safe Array** in Java. It demonstrates how to safely share a data structure across multiple concurrent threads, preventing race conditions and memory inconsistencies.

## 🧠 Core Concept: Read-Write Locks

The main challenge in concurrent programming is ensuring that multiple threads do not interfere with each other when accessing shared data.

Instead of using a standard `ReentrantLock` (which would block *all* threads from accessing the array even if they just want to read it), this project utilizes Java's `ReentrantReadWriteLock` from the `java.util.concurrent.locks` package.

### Why is this better?
* **Concurrent Reads:** Multiple threads can acquire the `readLock()` simultaneously. This means reading operations (`buscar`) are lightning-fast and do not block each other.
* **Exclusive Writes:** When a thread needs to modify the array (`adicionar` or `deletar`), it acquires the `writeLock()`. This guarantees that *no other thread can read or write* until the modification is complete, completely eliminating race conditions.

## ⚙️ Features

* `adicionar(index, valor)`: Safely inserts a value at a specific index using a Write Lock.
* `deletar(chave)`: Safely "deletes" (sets to 0) a value at a specific index using a Write Lock.
* `buscar(chave)`: Safely retrieves a value at a specific index using a Read Lock, guaranteeing memory visibility.
* Deadlock prevention: All `unlock()` calls are safely placed inside `finally` blocks.

## 🛠️ Technology Stack

* **Language:** Java (JDK 8+)
