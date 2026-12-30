public class WatchList {
    static void main() {
        // store show watch list of anime series
        String topPick = "naruto";
        String ogTitle = new String("One piece");

        System.out.println(topPick);
        System.out.println(ogTitle);

        System.out.println(topPick.toUpperCase());
        System.out.println(formatAnimeTitle(ogTitle));

        // arrays
        String[] watchList = {
                "Jujutsu Kaisen", "3 Idiots", "Your Name", "Demon Slayer"
        };
        String[] recommendedList = new String[3];

        System.out.println("Watch list:");
        for (String anime : watchList) {
            System.out.print(anime + ", ");
        }

        System.out.println("Recommended list:");
        for (String anime : recommendedList) {
            System.out.println(anime);
        }
    }

    static String formatAnimeTitle(String animeTitle) {
        System.out.println("Before format:" + animeTitle);
        return animeTitle.toLowerCase();
    }
}








