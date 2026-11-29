/*
Problem: Circular Linked List Implementation

Approach:
- Use a last pointer to maintain the last node of the circular linked list
- Insert into an empty list by making the new node point to itself
- Insert at the beginning by connecting the new node to the current head
- Insert at the end by updating the last node and maintaining the circular connection
- Insert after a given node by searching for the specified value
- Delete a node by value while maintaining the circular links
- Update the last pointer if the last node is deleted
- Traverse the list using a do-while loop until the starting node is reached again

Complexity:
Time:
- addToEmpty(): O(1)
- addFront(): O(1)
- addEnd(): O(1)
- addAfter(): O(n)
- deleteNode(): O(n)
- traverse(): O(n)

Space: O(1) auxiliary space
Here, n is the number of nodes in the linked list.

Key Idea:
- The last node always points back to the head node
- The head node can be accessed using last.next
- Use a do-while loop to visit every node exactly once
- Update next pointers carefully to preserve the circular structure
*/
package LinkedList;

public class CircularLinkedList {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Insert into an empty circular linked list
    static Node addToEmpty(Node last, int data) {

        if (last != null) {
            return last;
        }

        Node newNode = new Node(data);
        newNode.next = newNode;

        return newNode;
    }

    // Insert at the beginning
    static Node addFront(Node last, int data) {

        if (last == null) {
            return addToEmpty(last, data);
        }

        Node newNode = new Node(data);

        newNode.next = last.next;
        last.next = newNode;

        return last;
    }

    // Insert at the end
    static Node addEnd(Node last, int data) {

        if (last == null) {
            return addToEmpty(last, data);
        }

        Node newNode = new Node(data);

        newNode.next = last.next;
        last.next = newNode;

        return newNode;
    }

    // Insert after a given node
    static Node addAfter(Node last, int data, int item) {

        if (last == null) {
            return null;
        }

        Node temp = last.next;

        do {
            if (temp.data == item) {

                Node newNode = new Node(data);

                newNode.next = temp.next;
                temp.next = newNode;

                if (temp == last) {
                    last = newNode;
                }

                return last;
            }

            temp = temp.next;

        } while (temp != last.next);

        System.out.println(item + " is not present in the list.");

        return last;
    }

    // Delete a node by value
    static Node deleteNode(Node last, int key) {

        if (last == null) {
            return null;
        }

        Node curr = last.next;
        Node prev = last;

        do {
            if (curr.data == key) {

                // Only one node in the list
                if (curr == last && curr.next == last) {
                    return null;
                }

                prev.next = curr.next;

                // Update last if the last node is deleted
                if (curr == last) {
                    last = prev;
                }

                return last;
            }

            prev = curr;
            curr = curr.next;

        } while (curr != last.next);

        System.out.println(key + " is not present in the list.");

        return last;
    }

    // Print the circular linked list
    static void traverse(Node last) {

        if (last == null) {
            System.out.println("List is empty.");
            return;
        }

        Node temp = last.next;

        do {
            System.out.print(temp.data + " -> ");
            temp = temp.next;

        } while (temp != last.next);

        System.out.println("(back to head)");
    }

    public static void main(String[] args) {

        Node last = null;

        last = addToEmpty(last, 6);
        last = addEnd(last, 8);
        last = addFront(last, 2);
        last = addAfter(last, 10, 2);

        System.out.println("Circular Linked List:");
        traverse(last);

        last = deleteNode(last, 8);

        System.out.println("After Deletion:");
        traverse(last);
    }
}
