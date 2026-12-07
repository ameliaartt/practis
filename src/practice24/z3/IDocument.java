package practice24.z3;


interface IDocument {
    void open();
    void save();
    String getType();
}

class TextDocument implements IDocument {
    private String fileName;

    public TextDocument(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void open() {
        System.out.println("[LOG] Открыт текстовый документ: " + fileName);
    }

    @Override
    public void save() {
        System.out.println("[LOG] Сохранен текстовый документ: " + fileName);
    }

    @Override
    public String getType() {
        return "Текстовый редактор";
    }
}

class ImageDocument implements IDocument {
    private String fileName;
    public ImageDocument(String fileName) { this.fileName = fileName; }
    @Override public void open() { System.out.println("[LOG] Открыто изображение: " + fileName); }
    @Override public void save() { System.out.println("[LOG] Сохранено изображение: " + fileName); }
    @Override public String getType() { return "Редактор изображений"; }
}

class MusicDocument implements IDocument {
    private String fileName;
    public MusicDocument(String fileName) { this.fileName = fileName; }
    @Override public void open() { System.out.println("[LOG] Открыт музыкальный документ: " + fileName); }
    @Override public void save() { System.out.println("[LOG] Сохранен музыкальный документ: " + fileName); }
    @Override public String getType() { return "Музыкальный редактор"; }
}

interface ICreateDocument {
    IDocument createNew();
    IDocument createOpen(String fileName);
}

class CreateTextDocument implements ICreateDocument {
    @Override
    public IDocument createNew() {
        return new TextDocument("Новый документ.txt");
    }

    @Override
    public IDocument createOpen(String fileName) {
        return new TextDocument(fileName);
    }
}

