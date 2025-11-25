package com.xzl.utils;

import com.xzl.Book;

import java.util.ArrayList;
import java.util.List;

// 二叉排序树实现，支持多关键字排序（书号/书名/作者）
public class BinarySearchTree {
    private BSTNode root;          // 根节点
    private SortKey sortKey;       // 排序关键字（任务书要求三个关键字）

    // 排序关键字枚举（书号/书名/作者）
    public enum SortKey {
        BOOK_ID, TITLE, AUTHOR
    }

    // 构造方法：传入排序关键字
    public BinarySearchTree(SortKey sortKey) {
        this.root = null;
        this.sortKey = sortKey;
    }

    // 插入图书（任务书要求：书号重复则更新库存）
    public void insert(Book book) {
        root = insert(root, book);
    }

    private BSTNode insert(BSTNode node, Book book) {
        if (node == null) {
            return new BSTNode(book); // 空节点则创建新节点
        }

        // 根据排序关键字比较大小
        int compareResult = compare(book, node.getBook());
        if (compareResult < 0) {
            node.setLeft(insert(node.getLeft(), book)); // 插入左子树
        } else if (compareResult > 0) {
            node.setRight(insert(node.getRight(), book)); // 插入右子树
        } else {
            // 关键字重复（书号唯一），更新库存
            node.getBook().setQuantity(node.getBook().getQuantity() + book.getQuantity());
        }
        return node;
    }

    // 删除图书（任务书要求：删除后仍是二叉排序树）
    public void delete(String key) {
        root = delete(root, key);
    }

    private BSTNode delete(BSTNode node, String key) {
        if (node == null) {
            return null; // 未找到节点，直接返回
        }

        // 根据关键字查找节点
        int compareResult = compareKey(key, node.getBook());
        if (compareResult < 0) {
            node.setLeft(delete(node.getLeft(), key));
        } else if (compareResult > 0) {
            node.setRight(delete(node.getRight(), key));
        } else {
            // 找到待删除节点：处理三种情况
            if (node.getLeft() == null) {
                return node.getRight(); // 左子树为空，返回右子树
            } else if (node.getRight() == null) {
                return node.getLeft();  // 右子树为空，返回左子树
            }

            // 左右子树都不为空：找右子树最小值（后继节点）
            BSTNode successor = findMin(node.getRight());
            node.setBook(successor.getBook()); // 替换当前节点值
            node.setRight(delete(node.getRight(), getKey(successor.getBook()))); // 删除后继节点
        }
        return node;
    }

    // 查找图书（精确匹配）
    public Book search(String key) {
        return search(root, key);
    }

    private Book search(BSTNode node, String key) {
        if (node == null) {
            return null; // 未找到
        }

        int compareResult = compareKey(key, node.getBook());
        if (compareResult < 0) {
            return search(node.getLeft(), key);
        } else if (compareResult > 0) {
            return search(node.getRight(), key);
        } else {
            return node.getBook(); // 找到图书
        }
    }

    // 中序遍历（任务书要求：有序输出）
    public List<Book> inOrderTraversal() {
        List<Book> books = new ArrayList<>();
        inOrderTraversal(root, books);
        return books;
    }

    private void inOrderTraversal(BSTNode node, List<Book> books) {
        if (node != null) {
            inOrderTraversal(node.getLeft(), books);
            books.add(node.getBook());
            inOrderTraversal(node.getRight(), books);
        }
    }

    // 获取所有图书
    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        getAllBooks(root, books);
        return books;
    }

    private void getAllBooks(BSTNode node, List<Book> books) {
        if (node != null) {
            getAllBooks(node.getLeft(), books);
            books.add(node.getBook());
            getAllBooks(node.getRight(), books);
        }
    }

    // 查找右子树最小值节点（用于删除后继节点）
    private BSTNode findMin(BSTNode node) {
        while (node.getLeft() != null) {
            node = node.getLeft();
        }
        return node;
    }

    // 比较两本图书（根据排序关键字）
    private int compare(Book book1, Book book2) {
        return switch (sortKey) {
            case BOOK_ID -> book1.getBookId().compareTo(book2.getBookId());
            case TITLE -> book1.getTitle().compareTo(book2.getTitle());
            case AUTHOR -> book1.getAuthor().compareTo(book2.getAuthor());
        };
    }

    // 比较关键字与图书（用于查找/删除）
    private int compareKey(String key, Book book) {
        return switch (sortKey) {
            case BOOK_ID -> key.compareTo(book.getBookId());
            case TITLE -> key.compareTo(book.getTitle());
            case AUTHOR -> key.compareTo(book.getAuthor());
        };
    }

    // 获取图书的关键字值（用于删除后继节点）
    private String getKey(Book book) {
        return switch (sortKey) {
            case BOOK_ID -> book.getBookId();
            case TITLE -> book.getTitle();
            case AUTHOR -> book.getAuthor();
        };
    }

    // Getter：供外部访问根节点（用于模糊查询）
    public BSTNode getRoot() {
        return root;
    }
}