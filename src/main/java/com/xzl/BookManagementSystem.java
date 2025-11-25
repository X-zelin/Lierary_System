package com.xzl;
import com.xzl.utils.BSTNode;
import com.xzl.utils.BinarySearchTree;

import java.util.ArrayList;
import java.util.List;

// 图书管理系统业务逻辑核心，整合三个二叉排序树
public class BookManagementSystem {
    // 任务书要求：三个关键字建立二叉排序树
    private BinarySearchTree bookTreeByBookId; // 按书号排序
    private BinarySearchTree bookTreeByTitle;  // 按书名排序
    private BinarySearchTree bookTreeByAuthor; // 按作者排序

    // 构造方法：初始化三个二叉排序树
    public BookManagementSystem() {
        this.bookTreeByBookId = new BinarySearchTree(BinarySearchTree.SortKey.BOOK_ID);
        this.bookTreeByTitle = new BinarySearchTree(BinarySearchTree.SortKey.TITLE);
        this.bookTreeByAuthor = new BinarySearchTree(BinarySearchTree.SortKey.AUTHOR);
    }

    // 1. 添加图书（入库，任务书要求：书号重复更新库存）
    public void addBook(Book book) {
        bookTreeByBookId.insert(book);
        bookTreeByTitle.insert(book);
        bookTreeByAuthor.insert(book);
    }

    // 2. 删除图书（出库，任务书要求：同步三个二叉树）
    public boolean deleteBook(String bookId) {
        Book book = bookTreeByBookId.search(bookId);
        if (book != null) {
            bookTreeByBookId.delete(bookId);
            bookTreeByTitle.delete(book.getTitle());
            bookTreeByAuthor.delete(book.getAuthor());
            return true;
        }
        return false;
    }

    // 3. 按书号查询（精确匹配，任务书要求）
    public Book searchByBookId(String bookId) {
        return bookTreeByBookId.search(bookId);
    }

    // 4. 按书名查询（模糊匹配，任务书要求）
    public List<Book> searchByTitle(String title) {
        List<Book> books = new ArrayList<>();
        searchByTitle(bookTreeByTitle.getRoot(), title, books);
        return books;
    }

    private void searchByTitle(BSTNode node, String title, List<Book> books) {
        if (node != null) {
            searchByTitle(node.getLeft(), title, books);
            if (node.getBook().getTitle().contains(title)) {
                books.add(node.getBook());
            }
            searchByTitle(node.getRight(), title, books);
        }
    }

    // 5. 按作者查询（模糊匹配，任务书要求）
    public List<Book> searchByAuthor(String author) {
        List<Book> books = new ArrayList<>();
        searchByAuthor(bookTreeByAuthor.getRoot(), author, books);
        return books;
    }

    private void searchByAuthor(BSTNode node, String author, List<Book> books) {
        if (node != null) {
            searchByAuthor(node.getLeft(), author, books);
            if (node.getBook().getAuthor().contains(author)) {
                books.add(node.getBook());
            }
            searchByAuthor(node.getRight(), author, books);
        }
    }

    // 6. 借阅图书（任务书要求：登记信息，更新库存）
    public boolean borrowBook(String bookId, String cardId, String returnDate) {
        Book book = searchByBookId(bookId);
        if (book != null && book.isAvailable()) {
            book.addBorrowInfo(cardId, returnDate);
            return true;
        }
        return false;
    }

    // 7. 归还图书（任务书要求：删除信息，更新库存）
    public boolean returnBook(String bookId, String cardId) {
        Book book = searchByBookId(bookId);
        if (book != null && book.getBorrowInfo().containsKey(cardId)) {
            book.returnBook(cardId);
            return true;
        }
        return false;
    }

    // 8. 热门图书（按借阅频率，任务书要求）
    public List<Book> getPopularBooks(int topN) {
        List<Book> allBooks = bookTreeByBookId.getAllBooks();
        // 直接插入排序（任务书要求：按借阅次数降序）
        for (int i = 1; i < allBooks.size(); i++) {
            Book key = allBooks.get(i);
            int j = i - 1;
            while (j >= 0 && allBooks.get(j).getBorrowCount() < key.getBorrowCount()) {
                allBooks.set(j + 1, allBooks.get(j));
                j--;
            }
            allBooks.set(j + 1, key);
        }
        return allBooks.subList(0, Math.min(topN, allBooks.size()));
    }

    // 9. 按书名排序（直接插入排序，任务书要求）
    public List<Book> sortBooksByTitle() {
        List<Book> books = bookTreeByBookId.getAllBooks();
        // 直接插入排序实现
        for (int i = 1; i < books.size(); i++) {
            Book key = books.get(i);
            int j = i - 1;
            while (j >= 0 && books.get(j).getTitle().compareTo(key.getTitle()) > 0) {
                books.set(j + 1, books.get(j));
                j--;
            }
            books.set(j + 1, key);
        }
        return books;
    }

    // 10. 按书号排序（快速排序，任务书要求）
    public List<Book> sortBooksByBookId() {
        List<Book> books = bookTreeByBookId.getAllBooks();
        quickSort(books, 0, books.size() - 1);
        return books;
    }

    // 快速排序核心逻辑
    private void quickSort(List<Book> books, int low, int high) {
        if (low < high) {
            int pi = partition(books, low, high);
            quickSort(books, low, pi - 1);
            quickSort(books, pi + 1, high);
        }
    }

    private int partition(List<Book> books, int low, int high) {
        String pivot = books.get(high).getBookId(); // 基准值（最后一个元素）
        int i = low - 1; // 小于基准值的区域指针

        for (int j = low; j < high; j++) {
            if (books.get(j).getBookId().compareTo(pivot) <= 0) {
                i++;
                // 交换元素
                Book temp = books.get(i);
                books.set(i, books.get(j));
                books.set(j, temp);
            }
        }

        // 交换基准值到正确位置
        Book temp = books.get(i + 1);
        books.set(i + 1, books.get(high));
        books.set(high, temp);

        return i + 1;
    }

    // 11. 二叉排序树中序遍历（任务书要求：有序输出）
    public List<Book> inOrderTraversalByBookId() {
        return bookTreeByBookId.inOrderTraversal();
    }
}
