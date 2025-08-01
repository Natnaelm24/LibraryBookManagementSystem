package ui;

import dao.BookDAO;
import model.Book;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class LibraryGUI extends JFrame {
    private JTextField txtTitle, txtAuthor, txtBorrower;
    private JComboBox<String> comboGenre;
    private JCheckBox chkAvailable;
    private JTable table;
    private DefaultTableModel tableModel;
    private BookDAO bookDAO = new BookDAO();

    public LibraryGUI() {
        setTitle("Library Book Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        setJMenuBar(createMenuBar());
        add(createFormPanel(), BorderLayout.NORTH);
        add(new JScrollPane(createTable()), BorderLayout.CENTER);
        loadBooks();

        setVisible(true);
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        menu.add(exitItem);
        menuBar.add(menu);
        return menuBar;
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 4, 5, 5));

        txtTitle = new JTextField();
        txtAuthor = new JTextField();
        txtBorrower = new JTextField();
        comboGenre = new JComboBox<>(new String[]{"Fiction", "Non-Fiction", "Science", "History"});
        chkAvailable = new JCheckBox("Available");

        JButton btnAdd = new JButton("Add");
        btnAdd.addActionListener(e -> addBook());

        panel.add(new JLabel("Title:"));
        panel.add(txtTitle);
        panel.add(new JLabel("Author:"));
        panel.add(txtAuthor);
        panel.add(new JLabel("Genre:"));
        panel.add(comboGenre);
        panel.add(new JLabel("Borrower:"));
        panel.add(txtBorrower);
        panel.add(chkAvailable);
        panel.add(btnAdd);

        return panel;
    }

    private JTable createTable() {
        tableModel = new DefaultTableModel(new String[]{"ID", "Title", "Author", "Genre", "Available", "Borrower"}, 0);
        table = new JTable(tableModel);
        return table;
    }

    private void loadBooks() {
        try {
            List<Book> books = bookDAO.getAllBooks();
            tableModel.setRowCount(0);
            for (Book b : books) {
                tableModel.addRow(new Object[]{
                    b.getId(), b.getTitle(), b.getAuthor(), b.getGenre(),
                    b.isAvailability() ? "Yes" : "No", b.getBorrowerName()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading books: " + e.getMessage());
        }
    }

    private void addBook() {
        try {
            String title = txtTitle.getText();
            String author = txtAuthor.getText();
            String genre = comboGenre.getSelectedItem().toString();
            boolean available = chkAvailable.isSelected();
            String borrower = txtBorrower.getText();

            Book book = new Book(title, author, genre, available, borrower);
            bookDAO.addBook(book);
            loadBooks();
            JOptionPane.showMessageDialog(this, "Book added successfully");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error adding book: " + e.getMessage());
        }
    }
}
