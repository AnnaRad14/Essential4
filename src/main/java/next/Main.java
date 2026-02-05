package next;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть формат документа (xml, txt, doc): ");
        String format = scanner.nextLine();

        AbstractHandler handler = null;

        if (format.equalsIgnoreCase("xml")) {
            handler = new XMLHandler();
        } else if (format.equalsIgnoreCase("txt")) {
            handler = new TXTHandler();
        } else if (format.equalsIgnoreCase("doc")) {
            handler = new DOCHandler();
        } else {
            System.out.println("Невідомий формат");
            return;
        }

        handler.open();
        handler.create();
        handler.change();
        handler.save();
    }
}