package com.library.ui;

import com.library.model.LibraryItem;
import com.library.service.Library;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.*;

public final class MainFrame extends JFrame {
    private final Library library = new Library();
    private final ItemTableModel model = new ItemTableModel(library);
    private final JTable table = new JTable(model);
    private final TableRowSorter<ItemTableModel> sorter = new TableRowSorter<>(model);
    private final JTextField search = new JTextField(24);

    public MainFrame() {
        super("Personal Library Manager");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JPanel content = new JPanel(new BorderLayout(0, 12));
        content.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        setContentPane(content);
        JPanel filters = new JPanel(new BorderLayout(8, 0));
        JLabel label = new JLabel("Search title or author");
        label.setLabelFor(search);
        filters.add(label, BorderLayout.WEST);
        filters.add(search, BorderLayout.CENTER);
        filters.add(button("Clear", () -> search.setText("")), BorderLayout.EAST);
        add(filters, BorderLayout.NORTH);
        search.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { filter(); }
            public void removeUpdate(DocumentEvent e) { filter(); }
            public void changedUpdate(DocumentEvent e) { filter(); }
        });

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowSorter(sorter);
        sorter.setSortsOnUpdates(true);
        table.setFillsViewportHeight(true);
        table.setRowHeight(26);
        table.getColumnModel().getColumn(0).setPreferredWidth(200);
        table.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent event) {
                int row = table.rowAtPoint(event.getPoint());
                if (event.getClickCount() == 2 && SwingUtilities.isLeftMouseButton(event) && row >= 0) {
                    details(table.convertRowIndexToModel(row));
                }
            }
        });
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEADING, 6, 0));
        actions.add(button("Add item", () -> edit(-1)));
        actions.add(button("Edit", () -> edit(selected())));
        actions.add(button("Delete", () -> delete(selected())));
        actions.add(button("Borrow", () -> borrow(selected())));
        actions.add(button("Return", () -> returnItem(selected())));
        actions.add(button("Details", () -> details(selected())));
        add(actions, BorderLayout.SOUTH);
        setSize(840, 480);
        setMinimumSize(new Dimension(620, 300));
        setLocationRelativeTo(null);
    }

    private JButton button(String label, Runnable action) {
        JButton button = new JButton(label);
        button.addActionListener(e -> {
            try {
                action.run();
            } catch (IllegalArgumentException | IllegalStateException ex) {
                error(ex.getMessage());
            }
        });
        return button;
    }

    private void error(String message) {
        JOptionPane.showMessageDialog(this, message, "Library Manager", JOptionPane.ERROR_MESSAGE);
    }

    private int selected() {
        int row = table.getSelectedRow();
        if (row < 0) throw new IllegalStateException("Select an item first.");
        return table.convertRowIndexToModel(row);
    }

    private void filter() {
        String keyword = search.getText();
        sorter.setRowFilter(new RowFilter<>() {
            @Override public boolean include(Entry<? extends ItemTableModel, ? extends Integer> entry) {
                return library.matches(entry.getIdentifier(), keyword);
            }
        });
    }

    private void edit(int index) {
        boolean adding = index < 0;
        ItemForm form = new ItemForm(adding ? null : library.get(index));
        String heading = adding ? "Add item" : "Edit item";
        while (JOptionPane.showConfirmDialog(this, form, heading, JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE) == JOptionPane.OK_OPTION) {
            try {
                LibraryItem draft = form.readItem();
                if (adding) {
                    library.add(draft);
                    int last = library.size() - 1;
                    model.fireTableRowsInserted(last, last);
                } else {
                    library.update(index, draft);
                    model.fireTableRowsUpdated(index, index);
                }
                return;
            } catch (IllegalArgumentException ex) {
                error(ex.getMessage());
            }
        }
    }

    private void delete(int index) {
        String question = "Delete \"" + library.get(index).getTitle() + "\" from the collection?";
        if (JOptionPane.showConfirmDialog(this, question, "Delete item",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            library.remove(index);
            model.fireTableRowsDeleted(index, index);
        }
    }

    private void borrow(int index) {
        if (library.get(index).isBorrowed()) throw new IllegalStateException("This item is already borrowed.");
        String name = JOptionPane.showInputDialog(this,
                "Who is borrowing \"" + library.get(index).getTitle() + "\"?",
                "Borrow item", JOptionPane.QUESTION_MESSAGE);
        if (name == null) return;
        library.borrow(index, name);
        model.fireTableRowsUpdated(index, index);
    }

    private void returnItem(int index) {
        library.returnItem(index);
        model.fireTableRowsUpdated(index, index);
    }

    private void details(int index) {
        LibraryItem item = library.get(index);
        String loan = item.isBorrowed() ? "Borrowed by " + item.getBorrower() : item.getStatus();
        JOptionPane.showMessageDialog(this, item.getDetails() + "\nStatus: " + loan,
                "Item details", JOptionPane.PLAIN_MESSAGE);
    }
}
