package task3;

public class Player implements Playable, Recodable {

    @Override
    public void play() {
        System.out.println("Програвання");
    }

    @Override
    public void record() {
        System.out.println("Запис");
    }

    @Override
    public void pause() {
        System.out.println("Пауза");
    }

    @Override
    public void stop() {
        System.out.println("Зупинка");
    }
}
