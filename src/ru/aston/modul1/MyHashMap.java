package ru.aston.modul1;

public class MyHashMap<K, V> {
    private static final int INITIAL_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;
    private Node<K, V>[] buckets;
    private int size;

    public MyHashMap() {
        buckets = (Node<K, V>[]) new Node[INITIAL_CAPACITY];
        size = 0;
    }

    public void put(K key, V value) {
        if (size >= LOAD_FACTOR * buckets.length) {
            resize();
        }
        int bucketIndex = getBucketIndex(key);
        Node<K, V> head = buckets[bucketIndex];
        Node<K, V> currentNode = head;
        while (currentNode != null) {
            if (isKeysEqual(currentNode.key, key)) {
                currentNode.value = value;
                return;
            }
            currentNode = currentNode.next;
        }
        Node<K, V> newNode = new Node<>(key, value, head);
        buckets[bucketIndex] = newNode;
        size++;
    }

    public V get(K key) {
        int bucketIndex = getBucketIndex(key);
        Node<K, V> currentNode = buckets[bucketIndex];
        while (currentNode != null) {
            if (isKeysEqual(currentNode.key, key)) {
                return currentNode.value;
            }
            currentNode = currentNode.next;
        }
        return null;
    }

    public V remove(K key) {
        int bucketIndex = getBucketIndex(key);
        Node<K, V> currentNode = buckets[bucketIndex];
        Node<K, V> prevNode = null;
        while (currentNode != null) {
            if (isKeysEqual(currentNode.key, key)) {
                V oldValue = currentNode.value;
                if (prevNode == null) {
                    buckets[bucketIndex] = currentNode.next;
                } else {
                    prevNode.next = currentNode.next;
                }
                size--;
                return oldValue;
            }
            prevNode = currentNode;
            currentNode = currentNode.next;
        }
        return null;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("MyHashMap {size=").append(size).append(", capacity=").append(buckets.length).append("}\n");

        for (int i = 0; i < buckets.length; i++) {
            if (buckets[i] != null) {
                sb.append("[").append(i).append("]: ");
                Node<K, V> current = buckets[i];
                while (current != null) {
                    sb.append(current.key).append("=").append(current.value);
                    if (current.next != null) {
                        sb.append(" -> ");
                    }
                    current = current.next;
                }
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    private int getBucketIndex(K key) {
        if (key == null) {
            return 0;
        }
        int hash = key.hashCode();
        return (buckets.length - 1) & hash;
    }

    private void resize() {
        Node<K, V>[] oldBuckets = buckets;
        int newCapacity = oldBuckets.length * 2;
        buckets = (Node<K, V>[]) new Node[newCapacity];
        int tempSize = size;
        size = 0;
        for (Node<K, V> head : oldBuckets) {
            Node<K, V> currentNode = head;
            while (currentNode != null) {
                put(currentNode.key, currentNode.value);
                currentNode = currentNode.next;
            }
        }
        size = tempSize;
    }

    private boolean isKeysEqual(K key1, K key2) {
        if (key1 == key2) {
            return true;
        }
        if (key1 == null || key2 == null) {
            return false;
        }
        return key1.equals(key2);
    }

    private static class Node<K, V> {
        final K key;
        V value;
        Node<K, V> next;

        Node(K key, V value, Node<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }
}