package next;

public class DOCHandler extends AbstractHandler {

    @Override
    public void open() {
        System.out.println("Відкриття DOC документа");
    }

    @Override
    public void create() {
        System.out.println("Створення DOC документа");
    }

    @Override
    public void change() {
        System.out.println("Редагування DOC документа");
    }

    @Override
    public void save() {
        System.out.println("Збереження DOC документа");
    }
}
