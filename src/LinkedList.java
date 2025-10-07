
/**
 * CS231 Project 3Lab — LinkedList
 * Name: Ismaila Ahmed
 * Purpose: A generic singly linked list that supports basic list operations and
 *          iteration via the Iterable interface (used by foreach loops).
 * Notes:
 *   - No packages imported other than Iterator (per project requirements).
 *   - Supports null elements; equals/contains handle null safely.
 *   - All index operations are 0-based; bounds are enforced with exceptions.
 */


import java.util.Iterator;    // defines the Iterator interface

public class LinkedList<T> implements Iterable<T> {

    //  Node container 
    private class Node {
        private T data;
        private Node next;

        public Node(T item) {
            this.data = item;
            this.next = null;
        }

        public T getData() { return data; }
        public void setNext(Node n) { this.next = n; }
        public Node getNext() { return next; }
    }

    //  LinkedList fields
    private Node head;
    private int size;

    //  Constructors
    public LinkedList() {
        this.head = null;
        this.size = 0;
    }

    //  Basic queries 
    public int size() {
        return this.size;
    }

    public void clear() {
        this.head = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node cur = head;
        while (cur != null) {
            sb.append(cur.getData());
            cur = cur.getNext();
            if (cur != null) sb.append(", ");
        }
        return sb.toString();
    }

    // Add / Get 
    // insert at beginning
    public void add(T item) {
        Node n = new Node(item);
        n.setNext(head);
        head = n;
        size++;
    }

    // get by index (0-based)
    public T get(int index) {
        checkIndexGetRemove(index);
        Node cur = head;
        for (int i = 0; i < index; i++) {
            cur = cur.getNext();
        }
        return cur.getData();
    }

    // insert at position (0..size)
    public void add(int index, T item) {
        checkIndexAdd(index);
        if (index == 0) {
            add(item); // add at head
            return;
        }
        Node prev = head;
        for (int i = 0; i < index - 1; i++) {
            prev = prev.getNext();
        }
        Node n = new Node(item);
        n.setNext(prev.getNext());
        prev.setNext(n);
        size++;
    }

    // Contains 
    public boolean contains(Object o) {
        Node cur = head;
        if (o == null) {
            while (cur != null) {
                if (cur.getData() == null) return true;
                cur = cur.getNext();
            }
        } else {
            while (cur != null) {
                if (o.equals(cur.getData())) return true;
                cur = cur.getNext();
            }
        }
        return false;
    }

    // Remove first 
    public T remove() {
        if (head == null) {
            throw new java.util.NoSuchElementException("remove() on empty list");
        }
        T val = head.getData();
        head = head.getNext();
        size--;
        return val;
    }

    // Remove at index
    public T remove(int index) {
        checkIndexGetRemove(index);
        if (index == 0) {
            return remove();
        }
        Node prev = head;
        for (int i = 0; i < index - 1; i++) {
            prev = prev.getNext();
        }
        Node target = prev.getNext();
        prev.setNext(target.getNext());
        size--;
        return target.getData();
    }

    // equals(Object) 
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LinkedList)) return false;

        LinkedList<?> other = (LinkedList<?>) o;
        if (this.size != other.size()) return false;

        Iterator<T> it1 = this.iterator();
        Iterator<?> it2 = other.iterator();

        while (it1.hasNext() && it2.hasNext()) {
            T a = it1.next();
            Object b = it2.next();
            if (a == null ? b != null : !a.equals(b)) return false;
        }
        return !it1.hasNext() && !it2.hasNext();
    }

    //Iterable support 
    private class LLIterator implements Iterator<T> {
        private Node current;

        public LLIterator(Node head) {
            this.current = head;
        }

        public boolean hasNext() {
            return current != null;
        }

        public T next() {
            if (current == null) {
                throw new java.util.NoSuchElementException("Iterator exhausted");
            }
            T val = current.getData();
            current = current.getNext();
            return val;
        }

        public void remove() {
            // no-op (optional)
        }
    }

    // Return a new LLIterator pointing to the head of the list
    public Iterator<T> iterator() {
        return new LLIterator(this.head);
    }

    // index checks
    private void checkIndexGetRemove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index: " + index + ", size: " + size);
        }
    }

    private void checkIndexAdd(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("index: " + index + ", size: " + size);
        }
    }
}
