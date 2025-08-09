package library.management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class LibraryManagementSystem {
    private JFrame frame;
    private JTextField titleField, authorField, idField;
    private JTextArea displayArea;
    private Library library;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LibraryManagementSystem().createAndShowGUI());
    }

    public LibraryManagementSystem() {
        library = new Library();
    }

    private void createAndShowGUI() {
        frame = new JFrame("Library Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(7, 2, 5, 5));

        inputPanel.add(new JLabel("ID:"));
        idField = new JTextField();
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Title:"));
        titleField = new JTextField();
        inputPanel.add(titleField);

        inputPanel.add(new JLabel("Author:"));
        authorField = new JTextField();
        inputPanel.add(authorField);

        JButton addButton = new JButton("Add Book");
        JButton deleteButton = new JButton("Delete Book");
        JButton searchButton = new JButton("Search Book");
        JButton issueButton = new JButton("Issue Book");
        JButton returnButton = new JButton("Return Book");
        JButton listButton = new JButton("List All Books");
        JButton exitButton = new JButton("Exit");

        inputPanel.add(addButton);
        inputPanel.add(deleteButton);
        inputPanel.add(searchButton);
        inputPanel.add(issueButton);
        inputPanel.add(returnButton);
        inputPanel.add(listButton);
        inputPanel.add(exitButton);

        frame.add(inputPanel, BorderLayout.NORTH);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        addButton.addActionListener(new AddBookListener());
        deleteButton.addActionListener(new DeleteBookListener());
        searchButton.addActionListener(new SearchBookListener());
        issueButton.addActionListener(new IssueBookListener());
        returnButton.addActionListener(new ReturnBookListener());
        listButton.addActionListener(new ListBooksListener());
        exitButton.addActionListener(new ExitListener());

        frame.setVisible(true);
    }

    private class Book {
        private String title;
        private String author;
        private int id;
        private boolean isIssued;

        public Book(String title, String author, int id) {
            this.title = title;
            this.author = author;
            this.id = id;
            this.isIssued = false;
        }

        public String getTitle() {
            return title;
        }

        public String getAuthor() {
            return author;
        }

        public int getId() {
            return id;
        }

        public boolean isIssued() {
            return isIssued;
        }

        public void issueBook() {
            if (!isIssued) {
                isIssued = true;
                displayArea.append("Book issued successfully.\n");
            } else {
                displayArea.append("Book is already issued.\n");
            }
        }

        public void returnBook() {
            if (isIssued) {
                isIssued = false;
                displayArea.append("Book returned successfully.\n");
            } else {
                displayArea.append("Book was not issued.\n");
            }
        }

        @Override
        public String toString() {
            return "Book ID: " + id + ", Title: " + title + ", Author: " + author + ", Issued: " + isIssued;
        }
    }

    private class Library {
        private ArrayList<Book> books;

        public Library() {
            books = new ArrayList<>();
        }

        public void addBook(Book book) {
            for (Book b : books) {
                if (b.getId() == book.getId()) {
                    displayArea.append("A book with the same ID already exists. Please use a different ID.\n");
                    return;
                }
            }
            books.add(book);
            displayArea.append("Book added successfully.\n");
        }


        public void deleteBook(int id) {
            boolean removed = books.removeIf(book -> book.getId() == id);
            if (removed) {
                displayArea.append("Book deleted successfully.\n");
            } else {
                displayArea.append("Book not found.\n");
            }
        }

        public void searchBook(String title) {
            for (Book book : books) {
                if (book.getTitle().equalsIgnoreCase(title)) {
                    displayArea.append("Found Book: " + book + "\n");
                    return;
                }
            }
            displayArea.append("Book not found.\n");
        }

        public void issueBook(int id) {
            for (Book book : books) {
                if (book.getId() == id) {
                    book.issueBook();
                    return;
                }
            }
            displayArea.append("Book not found.\n");
        }

        public void returnBook(int id) {
            for (Book book : books) {
                if (book.getId() == id) {
                    book.returnBook();
                    return;
                }
            }
            displayArea.append("Book not found.\n");
        }

        public void listBooks() {
            if (books.isEmpty()) {
                displayArea.append("No books available.\n");
            } else {
                for (Book book : books) {
                    displayArea.append(book + "\n");
                }
            }
        }
    }

    private class AddBookListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String title = titleField.getText();
                String author = authorField.getText();
                int id = Integer.parseInt(idField.getText());

                if (!title.isEmpty() && !author.isEmpty()) {
                    library.addBook(new Book(title, author, id));
                    titleField.setText("");
                    authorField.setText("");
                    idField.setText("");
                } else {
                    JOptionPane.showMessageDialog(frame, "Please fill in all fields.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid ID format.");
            }
        }
    }

    private class DeleteBookListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                int id = Integer.parseInt(idField.getText());
                library.deleteBook(id);
                idField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid ID format.");
            }
        }
    }

    private class SearchBookListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String title = titleField.getText();
            library.searchBook(title);
        }
    }

    private class IssueBookListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                int id = Integer.parseInt(idField.getText());
                library.issueBook(id);
                idField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid ID format.");
            }
        }
    }

    private class ReturnBookListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                int id = Integer.parseInt(idField.getText());
                library.returnBook(id);
                idField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid ID format.");
            }
        }
    }

    private class ListBooksListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            library.listBooks();
        }
    }

    private class ExitListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            frame.dispose();
            System.exit(0);
        }
    }
}
