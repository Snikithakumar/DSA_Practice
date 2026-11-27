package HashMap;

/**
 * LeetCode 706: Design HashMap
 * https://leetcode.com/problems/design-hashmap/
 *
 * Time Complexity: O(1) average for put, get, remove
 * Space Complexity: O(N) where N is number of unique keys
 */
public class DesignHashMap {
    private static class Node {
        int key;
        int val;
        Node next;
        Node(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    private final Node[] buckets;
    private static final int CAPACITY = 10007; // prime bucket size

    public DesignHashMap() {
        buckets = new Node[CAPACITY];
        for (int i = 0; i < CAPACITY; i++) {
            buckets[i] = new Node(-1, -1); // sentinel dummy head
        }
    }

    private int hash(int key) {
        return Integer.hashCode(key) % CAPACITY;
    }

    public void put(int key, int value) {
        int index = hash(key);
        Node prev = find(buckets[index], key);
        if (prev.next == null) {
            prev.next = new Node(key, value);
        } else {
            prev.next.val = value;
        }
    }

    public int get(int key) {
        int index = hash(key);
        Node prev = find(buckets[index], key);
        if (prev.next == null) {
            return -1;
        }
        return prev.next.val;
    }

    public void remove(int key) {
        int index = hash(key);
        Node prev = find(buckets[index], key);
        if (prev.next != null) {
            prev.next = prev.next.next;
        }
    }

    private Node find(Node head, int key) {
        Node curr = head;
        Node prev = null;
        while (curr != null && curr.key != key) {
            prev = curr;
            curr = curr.next;
        }
        return prev;
    }
}
