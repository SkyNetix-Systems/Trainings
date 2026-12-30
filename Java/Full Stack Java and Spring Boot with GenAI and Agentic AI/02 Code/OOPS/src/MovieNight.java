interface Watchable {
    void watch();
}

abstract class Movie implements Watchable {
    String title;

    Movie(String title) {
        this.title = title;
    }
}

class ActionMovie extends Movie {
    ActionMovie(String title) {
        super(title);
    }

    @Override
    public void watch() {
        System.out.println("Watching action movie: " + title);
    }
}

class ComedyMovie extends Movie {
    ComedyMovie(String title) {
        super(title);
    }

    @Override
    public void watch() {
        System.out.println("Watching comedy movies: " + title);
    }
}

public class MovieNight {
    static void main() {
        Movie action = new ActionMovie("Inception");
        Movie comedy = new ComedyMovie("Superbad");

        action.watch();
        comedy.watch();
    }
}
