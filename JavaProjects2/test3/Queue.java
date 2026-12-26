public class Queue<E> {
    private class Node<E> {
        E element;
        Node<E> next;

        public Node(E element) {
            this.element = element;
        }
    }

    private Node<E> head, tail;
    private int size; // Number of elements in the list

    public E getFirst() {
        if (size == 0)
            return null;
        else
            return head.element;
    }

    public void addLast(E e) {
        Node<E> newNode = new Node<>(e); // Create a new for element e

        if (tail == null)
            head = tail = newNode; // The new node is the only node in list
        else
            tail.next = newNode; // Link the new with the last node
        tail = newNode; // tail now points to the last node

        size++; // Increase size
    }

    public E removeFirst() {
        if (size == 0)
            return null;
        else {
            E temp = head.element;
            head = head.next;
            size--;
            if (head == null)
                tail = null;
            return temp;
        }
    }

    public String toString() {
        StringBuilder result = new StringBuilder("[");

        Node<E> current = head;
        for (int i = 0; i < size; i++) {
            result.append(current.element);
            current = current.next;
            if (current != null)
                result.append(", "); // Separate two elements with a comma
        }

        return result.append("]").toString();
    }

    public int size() {
        return size;
    }

}
