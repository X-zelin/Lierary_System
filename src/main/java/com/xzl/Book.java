package com.xzl;

import com.xzl.utils.MyHashMap;
import com.xzl.utils.MyMap;

// 图书实体类，包含任务书要求的所有字段和借阅功能
public class Book {
    private String bookId;      // 书号（唯一标识）
    private String title;       // 书名
    private String author;      // 作者
    private String publisher;   // 出版社
    private String publishDate; // 出版日期
    private int pages;          // 页码
    private double price;       // 价格
    private int quantity;       // 库存量
    private MyMap<String, String> borrowInfo; // 借阅信息（图书证号→归还期限）

    // 构造方法（任务书要求的所有字段）
    public Book(String bookId, String title, String author, String publisher,
                String publishDate, int pages, double price, int quantity) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.publishDate = publishDate;
        this.pages = pages;
        this.price = price;
        this.quantity = quantity;
        this.borrowInfo = new MyHashMap<>(); // 初始化借阅信息存储
    }

    // 添加借阅信息（任务书要求：登记借阅者和归还期限，更新库存）
    public void addBorrowInfo(String cardId, String returnDate) {
        if (quantity > 0) {
            borrowInfo.put(cardId, returnDate);
            quantity--;
        }
    }

    // 归还图书（任务书要求：删除借阅者信息，更新库存）
    public void returnBook(String cardId) {
        if (borrowInfo.containsKey(cardId)) {
            borrowInfo.remove(cardId);
            quantity++;
        }
    }

    // 检查是否可借阅（任务书要求：库存量>0）
    public boolean isAvailable() {
        return quantity > 0;
    }

    // 获取借阅次数（用于热门图书排序）
    public int getBorrowCount() {
        return borrowInfo.size();
    }

    // Getter和Setter（任务书要求的字段操作）
    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public String getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(String publishDate) {
        this.publishDate = publishDate;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public MyMap<String, String> getBorrowInfo() {
        return borrowInfo;
    }

    // 重写toString：友好展示图书信息
    @Override
    public String toString() {
        return "图书信息：" +
                "书号='" + bookId + '\'' +
                ", 书名='" + title + '\'' +
                ", 作者='" + author + '\'' +
                ", 出版社='" + publisher + '\'' +
                ", 出版日期='" + publishDate + '\'' +
                ", 页码=" + pages +
                ", 价格=" + price +
                ", 库存量=" + quantity +
                ", 已借阅次数=" + getBorrowCount();
    }
}