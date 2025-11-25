package com.xzl.utils;


import com.xzl.Book;

// 二叉排序树节点类，存储图书信息和左右子节点
public class BSTNode {
    private Book book;       // 存储图书对象
    private BSTNode left;    // 左子节点
    private BSTNode right;   // 右子节点

    // 构造方法
    public BSTNode(Book book) {
        this.book = book;
        this.left = null;
        this.right = null;
    }

    // Getter和Setter
    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public BSTNode getLeft() {
        return left;
    }

    public void setLeft(BSTNode left) {
        this.left = left;
    }

    public BSTNode getRight() {
        return right;
    }

    public void setRight(BSTNode right) {
        this.right = right;
    }
}
