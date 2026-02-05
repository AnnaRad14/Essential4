package next;

public class TXTHandler extends AbstractHandler {

    @Override
    public void open() {
        System.out.println("Відкриття TXT документа");
    }

    @Override
    public void create() {
        System.out.println("Створення TXT документа");
    }

    @Override
    public void change() {
        System.out.println("Редагування TXT документа");
    }

    @Override
    public void save() {
        System.out.println("Збереження TXT документа");
    }
}
