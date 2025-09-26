interface Player {
    void play();
    void stop();
    void pause();
    void reverse();
}

class CDPlayer implements Player {
    public void play() {
        System.out.println("CDPlayer is playing audio...");
    }
    public void stop() {
        System.out.println("CDPlayer has stopped.");
    }
    public void pause() {
        System.out.println("CDPlayer is paused.");
    }
    public void reverse() {
        System.out.println("CDPlayer is reversing audio.");
    }
    public void audio() {
        System.out.println("CDPlayer specific audio feature.");
    }
}

class DVDPlayer implements Player {
    public void play() {
        System.out.println("DVDPlayer is playing video...");
    }
    public void stop() {
        System.out.println("DVDPlayer has stopped.");
    }
    public void pause() {
        System.out.println("DVDPlayer is paused.");
    }
    public void reverse() {
        System.out.println("DVDPlayer is reversing video.");
    }
    public void video() {
        System.out.println("DVDPlayer specific video feature.");
    }
}

public class Main {
    public static void main(String[] args) {
        Player cd = new CDPlayer();
        Player dvd = new DVDPlayer();

        cd.play();
        cd.pause();
        ((CDPlayer) cd).audio();

        dvd.play();
        dvd.reverse();
        ((DVDPlayer) dvd).video();
    }
}

