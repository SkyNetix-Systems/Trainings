import java.util.Comparator;
import java.util.List;
import java.util.Set;

record NetflixTitle(
        String name,
        String genre,
        double rating,
        boolean alreadyWatched,
        int runTimeInMins
) {}

public class NetflixRecommendation {
    static void main() {
        List<NetflixTitle> catalog = List.of(
                new NetflixTitle("Inception", "Action", 4.9, false, 148),
                new NetflixTitle("Interstellar", "Sci-Fi", 4.8, false, 169),
                new NetflixTitle("Dark", "Sci-Fi", 4.7, true, 60),
                new NetflixTitle("Dune: Part Two", "Action", 4.8, false, 166),
                new NetflixTitle("The Office", "Comedy", 4.7, false, 22),
                new NetflixTitle("Spider-Man: Across the Spider-Verse", "Action", 4.9, false, 140),
                new NetflixTitle("Oppenheimer", "Drama", 4.9, false, 180),
                new NetflixTitle("Stranger Things", "Sci-Fi", 4.8, true, 50)
        );

        Set<String> movieNightGenres = Set.of("Action", "Sci-Fi");

        // Recommend movies based on user preference
        List<String> finalRecommendation = catalog
                .stream()
                // selection pipeline
                .filter(title -> movieNightGenres.contains(title.genre()))
                .filter(title -> !title.alreadyWatched())
                .filter(title -> title.rating() >= 4.5)
                .filter(title -> title.runTimeInMins() <= 150)
                .sorted(Comparator.comparingDouble(NetflixTitle::rating).reversed())
                .map(title -> title.name() + " | " + title.rating() + " | " + title.runTimeInMins() + " mins")
                .limit(3)
                .toList();

        System.out.println(finalRecommendation);

        // TODO: Find list of all unwatched sci-fi movies
        List<NetflixTitle> unwatchedScifiMovies = catalog
                .stream()
                .filter(title -> title.genre().equals("Sci-Fi"))
                .filter(title -> !title.alreadyWatched())
                .toList();

        System.out.println(unwatchedScifiMovies);
    }
}






