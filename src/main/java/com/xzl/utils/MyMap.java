package com.xzl.utils;
// 自定义Map接口，替代Java内置集合，贴合数据结构课程设计
public interface MyMap<K, V> {
    void put(K key, V value);       // 添加键值对（借阅者ID→归还期限）
    V get(K key);                   // 根据键获取值
    boolean containsKey(K key);      // 检查键是否存在
    V remove(K key);                 // 删除键值对
    int size();                     // 获取键值对数量（借阅次数）
}
