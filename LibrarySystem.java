/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.librarysystem;
import javax.swing.JOptionPane;
public class LibrarySystem {
    public static void main (String[] args){
        int maxBooks = 20;
        String[] bookIds = new String[maxBooks];
        String[] bookTitles = new String[maxBooks];
        boolean[] isAvailable = new boolean[maxBooks];
        String[] borrowers = new String[maxBooks];
        int bookCount = 0;
        int availableBooks = 0;

        String[] initialIds = {
                "B001", "B002", "B003", "B004", "B005", "B006", "B007",
                "B008", "B009", "B010", "B011", "B012", "B013", "B014",
                "B015", "B016", "B017", "B018", "B019", "B020"
        };

        String[] initialTitles = {
                "Art of War", "Ikigai", "White Nights", "48 Laws of Power", "Silent Patient",
                "Project Hail Mary", "The Metamorphosis", "Surrounded by Liars", "Hamlet", "Romeo and Juliet",
                "Cloud Computing",  "Discrete Mathematics",  "Introduction to Programming", "Cybersecurity Principles",
                "Operating System Concepts", "The Notebook", "Paper Towns", "Dosage of Serotonin", "Hunger Games",
                "Before the Coffee Gets Cold"
        };
        boolean[] initialAvailability = {
                true, true, true, true, true, true, true, true, true, true,
                true, true, true, true, true, true, true, true, true, true,
        };
        String[] initialBorrowers = {
                "", "", "", "", "", "", "", "", "", "",
                "", "", "", "", "", "", "", "", "", ""

        };

        for (int i = 0; i < initialIds.length; i++) {
            bookIds[bookCount] = initialIds[i];
            bookTitles[bookCount] = initialTitles[i];
            isAvailable[bookCount] = initialAvailability[i];
            borrowers[bookCount] = initialBorrowers[i];
            if (initialAvailability[i]){
                availableBooks++;
            }
            bookCount++;
        }

        // Custom button labels for the main menu
        String[] menuButtons = {
                "Add Book",
                "List & Report",
                "Borrow Book",
                "Return Book",
                "Exit"
        };

        while (true) {
            int choice = JOptionPane.showOptionDialog(
                    null,
                    "Library Book Borrowing System\nBooks stored: " + availableBooks + " / " + maxBooks,
                    "Library Menu",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    menuButtons,
                    menuButtons[0]
            );

            // Exit if user clicks "Exit" or closes the dialog window
            if (choice == 4 || choice == JOptionPane.CLOSED_OPTION) {
                JOptionPane.showMessageDialog(null, "Goodbye! Thank you for using the library system.");
                break;
            }

            switch (choice) {
                case 0: // ADD BOOK
                    if (bookCount >= maxBooks) {
                        JOptionPane.showMessageDialog(null, "Library storage is full (" + maxBooks + " max)!");
                        break;
                    }

                    String id = JOptionPane.showInputDialog(null, "Enter unique Book ID (e.g., B116):");
                    if (id == null) break;
                    id = id.trim();

                    if (id.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Book ID cannot be empty.");
                        break;
                    }

                    // Prevent duplicate Book ID
                    boolean idExists = false;
                    for (int i = 0; i < bookCount; i++) {
                        if (bookIds[i].equalsIgnoreCase(id)) {
                            idExists = true;
                            break;
                        }
                    }

                    if (idExists) {
                        JOptionPane.showMessageDialog(null, "Book ID '" + id + "' already exists! Use a unique ID.");
                        break;
                    }

                    String title = JOptionPane.showInputDialog(null, "Enter Book Title:");
                    if (title == null) break;
                    title = title.trim();

                    if (title.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Book title cannot be empty.");
                        break;
                    }

                    bookIds[bookCount] = id;
                    bookTitles[bookCount] = title;
                    isAvailable[bookCount] = true;
                    borrowers[bookCount] = "";
                    bookCount++;

                    JOptionPane.showMessageDialog(null, "Book added successfully!\nID: " + id + "\nTitle: " + title);
                    break;

                case 1: // LIST BOOKS AND BORROWING STATUS REPORT
                    if (bookCount == 0) {
                        JOptionPane.showMessageDialog(null, "No books in the library yet.");
                        break;
                    }

                    int availableCount = 0;
                    int borrowedCount = 0;
                    StringBuilder report = new StringBuilder("=== LIBRARY BOOK & BORROWING REPORT ===\n\n");

                    for (int i = 0; i < bookCount; i++) {
                        report.append((i + 1) + ". [" + bookIds[i] + "] " + bookTitles[i]);
                        if (isAvailable[i]) {
                            report.append(" — Available\n");
                            availableCount++;
                        } else {
                            report.append(" — Borrowed by " + borrowers[i] + "\n");
                            borrowedCount++;
                        }
                    }

                    report.append("\n--------------------------------------\n");
                    report.append("Total Books: " + bookCount + " | Available: " + availableCount + " | Borrowed: " + borrowedCount);

                    JOptionPane.showMessageDialog(null, report.toString(), "Status Report", JOptionPane.INFORMATION_MESSAGE);
                    break;

                case 2: // BORROW AN AVAILABLE BOOK
                    if (bookCount == 0) {
                        JOptionPane.showMessageDialog(null, "No books available to borrow.");
                        break;
                    }

                    String borrowId = JOptionPane.showInputDialog(null, "Enter Book ID to borrow (e.g., B101):");
                    if (borrowId == null) break;
                    borrowId = borrowId.trim();

                    int foundBorrowIndex = -1;
                    for (int i = 0; i < bookCount; i++) {
                        if (bookIds[i].equalsIgnoreCase(borrowId)) {
                            foundBorrowIndex = i;
                            break;
                        }
                    }

                    if (foundBorrowIndex == -1) {
                        JOptionPane.showMessageDialog(null, "Book ID '" + borrowId + "' not found.");
                    } else if (!isAvailable[foundBorrowIndex]) {
                        // Prevent duplicate borrowing
                        JOptionPane.showMessageDialog(
                                null,
                                "Cannot borrow! '" + bookTitles[foundBorrowIndex] + "' is already borrowed by " + borrowers[foundBorrowIndex] + "."
                        );
                    } else {
                        String borrowerName = JOptionPane.showInputDialog(null, "Enter Borrower's Name:");
                        if (borrowerName == null) break;
                        borrowerName = borrowerName.trim();

                        if (borrowerName.isEmpty()) {
                            JOptionPane.showMessageDialog(null, "Borrower name cannot be empty.");
                            break;
                        }

                        isAvailable[foundBorrowIndex] = false;
                        borrowers[foundBorrowIndex] = borrowerName;
                        availableBooks--;

                        String[] confirmButtons = {"OK"};
                        JOptionPane.showOptionDialog(
                                null,
                                "Borrowed successfully!\nBook: " + bookTitles[foundBorrowIndex] + "\nBorrower: " + borrowerName,
                                "Borrow Confirmed",
                                JOptionPane.DEFAULT_OPTION,
                                JOptionPane.INFORMATION_MESSAGE,
                                null,
                                confirmButtons,
                                confirmButtons[0]
                        );
                    }
                    break;

                case 3: // RETURN A BORROWED BOOK
                    if (bookCount == 0) {
                        JOptionPane.showMessageDialog(null, "No books in the library.");
                        break;
                    }

                    String returnId = JOptionPane.showInputDialog(null, "Enter Book ID to return (e.g., B101):");
                    if (returnId == null) break;
                    returnId = returnId.trim();

                    int foundReturnIndex = -1;
                    for (int i = 0; i < bookCount; i++) {
                        if (bookIds[i].equalsIgnoreCase(returnId)) {
                            foundReturnIndex = i;
                            break;
                        }
                    }

                    if (foundReturnIndex == -1) {
                        JOptionPane.showMessageDialog(null, "Book ID '" + returnId + "' not found.");
                    } else if (isAvailable[foundReturnIndex]) {
                        JOptionPane.showMessageDialog(null, "'" + bookTitles[foundReturnIndex] + "' is already available (not currently borrowed).");
                    } else {
                        String[] returnButtons = {"Confirm Return", "Cancel"};
                        int confirmReturn = JOptionPane.showOptionDialog(
                                null,
                                "Return '" + bookTitles[foundReturnIndex] + "' borrowed by " + borrowers[foundReturnIndex] + "?",
                                "Return Book",
                                JOptionPane.DEFAULT_OPTION,
                                JOptionPane.QUESTION_MESSAGE,
                                null,
                                returnButtons,
                                returnButtons[0]
                        );

                        if (confirmReturn == 0) {
                            isAvailable[foundReturnIndex] = true;
                            borrowers[foundReturnIndex] = "";
                            availableBooks++;
                            JOptionPane.showMessageDialog(null, "Book returned! It is now available.");
                        }
                    }
                    break;
            }
        }
    }
}
