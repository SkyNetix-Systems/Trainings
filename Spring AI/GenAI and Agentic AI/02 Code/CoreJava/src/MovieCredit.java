import java.util.List;
import java.util.function.Function;

class MovieDatabase {
    static String getDirector(String title) {
        return switch (title) {
            case "inception" -> "Christopher Nolan";
            case "parasite" -> "Bong Joon-ho";
            case "dune" -> "Denis Villeneuve";
            default -> "Unknown director";
        };
    }
}

public class MovieCredit {
    static void main() {
        Function<String, String> getDirector = MovieDatabase::getDirector;
        System.out.println("Director :: " + getDirector.apply("inception"));

        List<String> movieTitles = List.of("inception", "parasite", "dune");

        List<String> creditLine = movieTitles
                .stream()
                .map(String::toUpperCase)
                .map(title -> title + " directed by " + getDirector.apply(title.toLowerCase()))
                .toList();

        creditLine.forEach(System.out::println);
    }
}
