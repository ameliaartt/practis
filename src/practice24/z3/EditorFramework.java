package practice24.z3;

import javax.swing.*;
import java.awt.*;

public class EditorFramework {
    private IDocument currentDocument;
    private ICreateDocument documentFactory;
    private JFrame frame;
    private JTextArea textArea;

    public EditorFramework(ICreateDocument factory) {
        this.documentFactory = factory;
        initUI();
    }

    private void initUI() {
        frame = new JFrame("Каркас приложения");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");

        JMenuItem newItem = new JMenuItem("New");
        newItem.addActionListener(e -> {
            currentDocument = documentFactory.createNew();
            currentDocument.open();
            updateUI();
        });

        JMenuItem openItem = new JMenuItem("Open");
        openItem.addActionListener(e -> {
            String fileName = JOptionPane.showInputDialog(frame, "Введите имя файла для открытия:");
            if (fileName != null && !fileName.trim().isEmpty()) {
                currentDocument = documentFactory.createOpen(fileName.trim());
                currentDocument.open();
                updateUI();
            }
        });

        JMenuItem saveItem = new JMenuItem("Save");
        saveItem.addActionListener(e -> {
            if (currentDocument != null) {
                currentDocument.save();
                JOptionPane.showMessageDialog(frame, "Документ успешно сохранен!");
            } else {
                JOptionPane.showMessageDialog(frame, "Нет открытого документа для сохранения.", "Ошибка", JOptionPane.WARNING_MESSAGE);
            }
        });


        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));

        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);

        frame.setJMenuBar(menuBar);

        textArea = new JTextArea("Используйте меню File для создания или открытия документа.\nЛоги операций выводятся в консоль.");
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        frame.add(new JScrollPane(textArea), BorderLayout.CENTER);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void updateUI() {
        if (currentDocument != null) {
            frame.setTitle("Каркас приложения - " + currentDocument.getType());
            textArea.setText("Рабочая область: " + currentDocument.getType() + "\nГотов к редактированию.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ICreateDocument textFactory = new CreateTextDocument();
            new EditorFramework(textFactory);
        });
    }
}
