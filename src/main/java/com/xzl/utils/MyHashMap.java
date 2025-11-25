package com.xzl.utils;
// 基于“数组+链表”的哈希映射实现，处理哈希冲突
public class MyHashMap<K, V> implements MyMap<K, V> {
    private static final int DEFAULT_CAPACITY = 16; // 初始容量（2的幂）
    private Entry<K, V>[] table;                  // 哈希表数组
    private int size;                             // 实际存储的键值对数量

    // 哈希表节点（链表节点）
    static class Entry<K, V> {
        K key;
        V value;
        Entry<K, V> next;

        public Entry(K key, V value, Entry<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    // 构造方法：初始化哈希表
    public MyHashMap() {
        table = new Entry[DEFAULT_CAPACITY];
        size = 0;
    }

    // 计算键的哈希值
    private int hash(K key) {
        return key == null ? 0 : key.hashCode();
    }

    // 计算哈希表索引（与运算替代取模，效率更高）
    private int indexFor(int hash) {
        return hash & (table.length - 1);
    }

    @Override
    public void put(K key, V value) {
        int hash = hash(key);
        int index = indexFor(hash);

        // 遍历链表：键已存在则更新值
        Entry<K, V> current = table[index];
        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }

        // 键不存在：新增节点到链表头部
        table[index] = new Entry<>(key, value, table[index]);
        size++;
    }

    @Override
    public V get(K key) {
        int hash = hash(key);
        int index = indexFor(hash);

        // 遍历链表查找键
        Entry<K, V> current = table[index];
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    @Override
    public boolean containsKey(K key) {
        int hash = hash(key);
        int index = indexFor(hash);

        // 遍历链表检查键是否存在
        Entry<K, V> current = table[index];
        while (current != null) {
            if (current.key.equals(key)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    @Override
    public V remove(K key) {
        int hash = hash(key);
        int index = indexFor(hash);
        Entry<K, V> prev = null;
        Entry<K, V> current = table[index];

        // 遍历链表删除节点
        while (current != null) {
            if (current.key.equals(key)) {
                if (prev == null) {
                    table[index] = current.next; // 删除头节点
                } else {
                    prev.next = current.next;    // 删除中间节点
                }
                size--;
                return current.value;
            }
            prev = current;
            current = current.next;
        }
        return null;
    }

    @Override
    public int size() {
        return size;
    }
}
