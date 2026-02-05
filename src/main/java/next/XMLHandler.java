package next;

public class XMLHandler extends AbstractHandler {

    @Override
    public void open() {
        System.out.println("Відкриття XML документа");
    }

    @Override
    public void create() {
        System.out.println("Створення XML документа");
    }

    @Override
    public void change() {
        System.out.println("Редагування XML документа");
    }

    @Override
    public void save() {
        System.out.println("Збереження XML документа");
    }
}
