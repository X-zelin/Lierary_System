package com.xzl;
import java.util.List;
import java.util.Scanner;

// 控制台交互界面，实现任务书要求的友好界面
public class BookManagementApp {
    private final BookManagementSystem system = new BookManagementSystem();
    private final Scanner scanner = new Scanner(System.in);

    // 程序入口方法
    public void start() {
        // 任务书要求：登录功能（三次错误退出）
        if (!login()) {
            System.out.println("登录失败，程序退出！");
            return;
        }
        // 添加初始化数据
        initBooks();
        // 主菜单循环
        while (true) {
            showMainMenu();
            int choice = getValidChoice();
            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    deleteBook();
                    break;
                case 3:
                    searchBook();
                    break;
                case 4:
                    borrowBook();
                    break;
                case 5:
                    returnBook();
                    break;
                case 6:
                    showPopularBooks();
                    break;
                case 7:
                    sortBooks();
                    break;
                case 8:
                    inOrderTraversal();
                    break;
                case 9:
                    System.out.println("感谢使用，退出系统！");
                    scanner.close();
                    return;
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }
    // 初始化50条图书数据
    private void initBooks() {
        // 模拟数据：使用数组存储一些常见的作者和出版社
        String[] authors = {"鲁迅", "老舍", "巴金", "钱钟书", "沈从文", "矛盾", "冰心", "金庸", "古龙", "琼瑶"};
        String[] publishers = {"人民文学出版社", "商务印书馆", "中华书局", "三联书店", "机械工业出版社", "清华大学出版社"};

        for (int i = 1; i <= 50; i++) {
            // 生成唯一书号（例如：BOOK001 - BOOK050）
            String bookId = String.format("BOOK%03d", i);
            // 生成书名
            String title = "图书标题" + i;
            // 随机选择作者和出版社
            String author = authors[i % authors.length];
            String publisher = publishers[i % publishers.length];
            // 生成出版日期（模拟最近5年）
            String publishDate = String.format("20%d-%02d-%02d", 18 + i % 5, (i % 12) + 1, (i % 28) + 1);
            // 随机页码（100-500页）
            int pages = 100 + (i % 401);
            // 随机价格（20-100元）
            double price = 20 + (i % 81) + 0.99;
            // 随机库存量（1-10本）
            int quantity = 1 + (i % 10);

            // 创建图书对象并添加到系统
            Book book = new Book(bookId, title, author, publisher, publishDate, pages, price, quantity);
            system.addBook(book);
        }
        System.out.println("已初始化50条图书数据～\n");
    }

    // 登录功能（任务书要求：三次错误退出）
    private boolean login() {
        int attempts = 0;
        final int MAX_ATTEMPTS = 3;

        System.out.println("===== 图书管理系统登录 =====");
        while (attempts < MAX_ATTEMPTS) {
            System.out.print("请输入用户名：");
            String username = scanner.nextLine().trim();
            System.out.print("请输入密码：");
            String password = scanner.nextLine().trim();

            // 简化验证（实际可扩展为用户列表）
            if ("admin".equals(username) && "admin".equals(password)) {
                System.out.println("登录成功！欢迎使用图书管理系统～\n");
                return true;
            } else {
                attempts++;
                System.out.println("用户名或密码错误！剩余尝试次数：" + (MAX_ATTEMPTS - attempts) + "\n");
            }
        }
        return false;
    }

    // 显示主菜单（任务书要求：功能选择界面）
    private void showMainMenu() {
        System.out.println("===== 基于二叉排序树的图书管理系统 =====");
        System.out.println("1. 新增图书（入库）");
        System.out.println("2. 删除图书（出库）");
        System.out.println("3. 查询图书（书号/书名/作者）");
        System.out.println("4. 借阅图书");
        System.out.println("5. 归还图书");
        System.out.println("6. 查看热门图书");
        System.out.println("7. 图书排序（书名/书号）");
        System.out.println("8. 二叉排序树中序遍历（有序输出）");
        System.out.println("9. 退出系统");
        System.out.print("请选择操作（1-9）：");
    }

    // 获取有效选择（处理非数字输入）
    private int getValidChoice() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= 9) {
                    return choice;
                } else {
                    System.out.print("选择超出范围，请输入1-9：");
                }
            } catch (NumberFormatException e) {
                System.out.print("输入无效，请输入数字：");
            }
        }
    }

    // 新增图书（任务书要求：录入所有字段）
    private void addBook() {
        System.out.println("\n===== 新增图书 =====");
        try {
            System.out.print("书号：");
            String bookId = scanner.nextLine().trim();
            System.out.print("书名：");
            String title = scanner.nextLine().trim();
            System.out.print("作者：");
            String author = scanner.nextLine().trim();
            System.out.print("出版社：");
            String publisher = scanner.nextLine().trim();
            System.out.print("出版日期：");
            String publishDate = scanner.nextLine().trim();
            System.out.print("页码：");
            int pages = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("价格：");
            double price = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("库存量：");
            int quantity = Integer.parseInt(scanner.nextLine().trim());

            // 验证必填项
            if (bookId.isEmpty() || title.isEmpty() || author.isEmpty()) {
                System.out.println("书号、书名、作者不能为空！新增失败～\n");
                return;
            }
            if (quantity < 0) {
                System.out.println("库存量不能为负数！新增失败～\n");
                return;
            }

            // 检查书号是否已存在
            if (system.searchByBookId(bookId) != null) {
                System.out.println("该书号已存在，将自动更新库存～");
            }

            Book book = new Book(bookId, title, author, publisher, publishDate, pages, price, quantity);
            system.addBook(book);
            System.out.println("新增图书成功！\n");
        } catch (NumberFormatException e) {
            System.out.println("页码/价格/库存量输入格式错误（需输入数字）！新增失败～\n");
        }
    }

    // 删除图书（任务书要求：出库功能）
    private void deleteBook() {
        System.out.println("\n===== 删除图书 =====");
        System.out.print("请输入要删除的书号：");
        String bookId = scanner.nextLine().trim();

        if (system.deleteBook(bookId)) {
            System.out.println("删除图书成功！\n");
        } else {
            System.out.println("未找到该书号的图书，删除失败～\n");
        }
    }

    // 查询图书（任务书要求：三种查询方式）
    private void searchBook() {
        System.out.println("\n===== 查询图书 =====");
        System.out.println("1. 按书号查询（精确匹配）");
        System.out.println("2. 按书名查询（模糊匹配）");
        System.out.println("3. 按作者查询（模糊匹配）");
        System.out.print("请选择查询方式（1-3）：");
        int choice = getValidChoice();
        System.out.print("请输入查询关键词：");
        String query = scanner.nextLine().trim();

        List<Book> books;
        switch (choice) {
            case 1:
                Book book = system.searchByBookId(query);
                if (book != null) {
                    System.out.println("查询结果：");
                    System.out.println(book + "\n");
                } else {
                    System.out.println("未找到该书号的图书～\n");
                }
                return;
            case 2:
                books = system.searchByTitle(query);
                break;
            case 3:
                books = system.searchByAuthor(query);
                break;
            default:
                System.out.println("无效查询方式～\n");
                return;
        }

        if (!books.isEmpty()) {
            System.out.println("共找到 " + books.size() + " 本相关图书：");
            for (int i = 0; i < books.size(); i++) {
                System.out.println((i + 1) + ". " + books.get(i));
            }
        } else {
            System.out.println("未找到相关图书～");
        }
        System.out.println();
    }

    // 借阅图书（任务书要求：登记借阅信息）
    private void borrowBook() {
        System.out.println("\n===== 借阅图书 =====");
        System.out.print("书号：");
        String bookId = scanner.nextLine().trim();
        System.out.print("借阅者图书证号：");
        String cardId = scanner.nextLine().trim();
        System.out.print("归还期限（如：2025-12-31）：");
        String returnDate = scanner.nextLine().trim();

        if (bookId.isEmpty() || cardId.isEmpty() || returnDate.isEmpty()) {
            System.out.println("书号、图书证号、归还期限不能为空！借阅失败～\n");
            return;
        }

        if (system.borrowBook(bookId, cardId, returnDate)) {
            System.out.println("借阅成功！请按时归还～\n");
        } else {
            System.out.println("借阅失败（图书不存在或库存不足）～\n");
        }
    }

    // 归还图书（任务书要求：删除借阅信息）
    private void returnBook() {
        System.out.println("\n===== 归还图书 =====");
        System.out.print("书号：");
        String bookId = scanner.nextLine().trim();
        System.out.print("借阅者图书证号：");
        String cardId = scanner.nextLine().trim();

        if (bookId.isEmpty() || cardId.isEmpty()) {
            System.out.println("书号、图书证号不能为空！归还失败～\n");
            return;
        }

        if (system.returnBook(bookId, cardId)) {
            System.out.println("归还成功！感谢使用～\n");
        } else {
            System.out.println("归还失败（图书不存在或无此借阅记录）～\n");
        }
    }

    // 查看热门图书（任务书要求：按借阅频率）
    private void showPopularBooks() {
        System.out.println("\n===== 热门图书 =====");
        try {
            System.out.print("请输入要显示的热门图书数量：");
            int topN = Integer.parseInt(scanner.nextLine().trim());
            if (topN <= 0) {
                System.out.println("数量必须为正整数！\n");
                return;
            }

            List<Book> popularBooks = system.getPopularBooks(topN);
            if (!popularBooks.isEmpty()) {
                System.out.println("热门图书 Top" + topN + "：");
                for (int i = 0; i < popularBooks.size(); i++) {
                    System.out.println((i + 1) + ". " + popularBooks.get(i));
                }
            } else {
                System.out.println("暂无热门图书～");
            }
            System.out.println();
        } catch (NumberFormatException e) {
            System.out.println("输入格式错误（需输入数字）～\n");
        }
    }

    // 图书排序（任务书要求：直接插入排序/快速排序）
    private void sortBooks() {
        System.out.println("\n===== 图书排序 =====");
        System.out.println("1. 按书名排序（直接插入排序）");
        System.out.println("2. 按书号排序（快速排序）");
        System.out.print("请选择排序方式（1-2）：");
        int choice = getValidChoice();

        List<Book> sortedBooks;
        String sortType = choice == 1 ? "书名" : "书号";
        sortedBooks = choice == 1 ? system.sortBooksByTitle() : system.sortBooksByBookId();

        if (!sortedBooks.isEmpty()) {
            System.out.println("按" + sortType + "排序后的图书列表：");
            for (Book book : sortedBooks) {
                System.out.println(book);
            }
        } else {
            System.out.println("暂无图书可排序～");
        }
        System.out.println();
    }

    // 二叉排序树中序遍历（任务书要求：有序输出）
    private void inOrderTraversal() {
        System.out.println("\n===== 二叉排序树中序遍历（按书号有序） =====");
        List<Book> books = system.inOrderTraversalByBookId();
        if (!books.isEmpty()) {
            for (Book book : books) {
                System.out.println(book);
            }
        } else {
            System.out.println("二叉排序树为空（暂无图书）～");
        }
        System.out.println();
    }
}