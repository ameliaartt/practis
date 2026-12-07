package practice24.z3;

import javax.swing.*;
import java.awt.*;

// 5. Каркас приложения (Framework)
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

        // Создание меню
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");

        // Пункт New
        JMenuItem newItem = new JMenuItem("New");
        newItem.addActionListener(e -> {
            currentDocument = documentFactory.createNew();
            currentDocument.open();
            updateUI();
        });

        // Пункт Open
        JMenuItem openItem = new JMenuItem("Open");
        openItem.addActionListener(e -> {
            String fileName = JOptionPane.showInputDialog(frame, "Введите имя файла для открытия:");
            if (fileName != null && !fileName.trim().isEmpty()) {
                currentDocument = documentFactory.createOpen(fileName.trim());
                currentDocument.open();
                updateUI();
            }
        });

        // Пункт Save
        JMenuItem saveItem = new JMenuItem("Save");
        saveItem.addActionListener(e -> {
            if (currentDocument != null) {
                currentDocument.save();
                JOptionPane.showMessageDialog(frame, "Документ успешно сохранен!");
            } else {
                JOptionPane.showMessageDialog(frame, "Нет открытого документа для сохранения.", "Ошибка", JOptionPane.WARNING_MESSAGE);
            }
        });

        // Пункт Exit
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));

        // Сборка меню
        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);

        frame.setJMenuBar(menuBar);

        // Рабочая область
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

    // 6. Демонстрация работы каркаса
    public static void main(String[] args) {
        // Запуск в потоке диспетчеризации событий Swing
        SwingUtilities.invokeLater(() -> {
            // Во время запуска приложения определяется, какая конкретная фабрика будет использована
            ICreateDocument textFactory = new CreateTextDocument();

            // Каркас оперирует абстракциями, не зная о конкретном классе TextDocument
            new EditorFramework(textFactory);
        });
    }
}
