package com.linkedlist;

import java.util.HashMap;

public class LRUCache {
    static HashMap<Integer, Node3> map;
    static DoublyLinkedList doublyLinkedList;
    static int sizeRem;

    // New nodes are added at the end; the oldest node is kept at the front.
    LRUCache(int cap) {
        sizeRem = cap;
        map = new HashMap<Integer, Node3>();
        doublyLinkedList = new DoublyLinkedList();
    }

    public static int get(int key) {
        if (map.containsKey(key)) {
            Node3 node = map.get(key);
            int val = node.value;
            doublyLinkedList.deleteNode(node);
            Node3 temp = doublyLinkedList.addNodeAtEnd(key, val);
            map.put(key, temp);
            return val;
        } else {
            return -1;
        }

    }

    public static void put(int key, int value) {
        if (map.containsKey(key)) {
            Node3 node = map.get(key);
            int val = node.value;
            doublyLinkedList.deleteNode(node);
            map.remove(key);
            Node3 temp = doublyLinkedList.addNodeAtEnd(key, value);
            map.put(key, temp);
        } else if (sizeRem == 0) {
            Node3 oldest = doublyLinkedList.deleteNodeFromFront();
            map.remove(oldest.key);
            Node3 temp = doublyLinkedList.addNodeAtEnd(key, value);
            map.put(key, temp);
        } else if (sizeRem > 0) {
            Node3 temp = doublyLinkedList.addNodeAtEnd(key, value);
            map.put(key, temp);
            sizeRem--;
        }
    }
}


class DoublyLinkedList {

    static Node3 head;
    static Node3 tail;

    DoublyLinkedList() {
        head = new Node3(-1, -1);
        tail = new Node3(-1, -1);

        head.next = tail;
        tail.prev = head;
    }

    static Node3 addNodeAtEnd(int key, int val) {

        Node3 temp = new Node3(key, val);
        Node3 prevTailNode = tail.prev;
        prevTailNode.next = temp;
        temp.prev = prevTailNode;
        temp.next = tail;
        tail.prev = temp;
        return temp;
    }


    static void deleteNode(Node3 node) {
        Node3 prevOldNode = node.prev;
        Node3 nextOldNode = node.next;
        prevOldNode.next = nextOldNode;
        nextOldNode.prev = prevOldNode;
    }

    static Node3 deleteNodeFromFront() {
        Node3 oldest = head.next;
        deleteNode(oldest);
        return oldest;
    }

}

class Node3 {

    int key;
    int value;
    Node3 next;
    Node3 prev;

    Node3(int k, int v) {

        key = k;
        value = v;
        next = null;
        prev = null;
    }
}